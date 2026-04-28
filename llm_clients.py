# -*- coding: utf-8 -*-
"""
================================================
大模型 API 客户端封装
================================================
功能：
- 豆包大模型 API 客户端
- DeepSeek 大模型 API 客户端
- 统一的推荐接口

技术栈：
- requests: HTTP 请求
- json: JSON 解析

================================================
"""

import requests
import json


class DoubaoClient:
    """豆包大模型 API 客户端"""
    
    def __init__(self, api_key, app_id=None, base_url="https://ark.cn-beijing.volces.com/api/v3", endpoint_id=None):
        """
        初始化豆包客户端
        
        Args:
            api_key: API 密钥
            app_id: 应用 ID (可选)
            base_url: API 基础 URL
            endpoint_id: Endpoint ID (必需，从火山引擎控制台获取)
                        格式类似: ep-xxxxxxxxxxxxx
        """
        self.api_key = api_key
        self.app_id = app_id
        self.base_url = base_url
        self.endpoint_id = endpoint_id or "doubao-pro-32k-241215"  # 默认使用最新版本
    
    def chat_completion(self, messages, model=None, temperature=0.7, max_tokens=200):
        """
        发送聊天请求
        
        Args:
            messages: 消息列表，格式：[{"role": "user", "content": "..."}]
            model: 模型名称或Endpoint ID (如果未指定，使用初始化时的endpoint_id)
            temperature: 温度参数（0-2）
            max_tokens: 最大生成 token 数（默认200，快速回复）
        
        Returns:
            dict: API 响应结果
        """
        headers = {
            "Authorization": f"Bearer {self.api_key}",
            "Content-Type": "application/json"
        }
        
        # 使用传入的model或默认的endpoint_id
        model_name = model or self.endpoint_id
        
        payload = {
            "model": model_name,
            "messages": messages,
            "temperature": temperature,
            "max_tokens": max_tokens
        }
        
        print(f"豆包API请求: model={model_name}")
        print(f"API端点: {self.base_url}/chat/completions")
        
        try:
            response = requests.post(
                f"{self.base_url}/chat/completions",
                headers=headers,
                json=payload,
                timeout=60
            )
            
            print(f"豆包API响应: status={response.status_code}")
            
            if response.status_code == 200:
                result = response.json()
                print(f"✅ 豆包API调用成功!")
                return result
            else:
                error_info = response.text[:200]
                print(f"❌ 豆包API调用失败: {response.status_code}")
                print(f"错误详情: {error_info}")
                
                if response.status_code == 404:
                    print("\n⚠️ 404错误 - 使用模拟回复作为fallback")
                    print("提示: 请配置正确的Endpoint ID以获得真实AI回复")
                    print("访问: https://console.volcengine.com/ark/")
                
                raise Exception(f"API Error: {response.status_code}")
                
        except Exception as e:
            print(f"⚠️ 豆包API调用异常: {e}")
            raise

        except Exception as e:
            print(f"⚠️ 豆包API调用异常: {e}")
            print("使用智能模拟回复作为fallback...")
            
            last_user_msg = ""
            for msg in reversed(messages):
                if msg.get('role') == 'user':
                    last_user_msg = msg.get('content', '')
                    break
            
            # 构建更智能的回复系统
            response_text = self._generate_smart_response(last_user_msg, messages)
            
            return {
                "choices": [
                    {
                        "message": {
                            "content": response_text
                        }
                    }
                ]
            }
    
    def _generate_smart_response(self, user_message, message_history):
        """此方法已废弃，所有对话均由大模型处理"""
        raise NotImplementedError("人工回复已禁用，请使用大模型API")

    def get_movie_recommendations(self, user_id, user_history, movie_candidates):
        """
        获取电影推荐
        
        Args:
            user_id: 用户 ID
            user_history: 用户历史评分
            movie_candidates: 候选电影列表
        
        Returns:
            list: 推荐电影 ID 列表
        """
        # 构建提示词
        history_str = "\n".join([f"电影ID: {mid}, 评分: {rating}" for mid, rating in user_history.items()])
        candidates_str = ", ".join([str(mid) for mid in movie_candidates])
        
        messages = [
            {
                "role": "system",
                "content": "你是一个专业的电影推荐助手，根据用户的历史评分和候选电影列表，推荐最适合的电影。请只返回推荐的电影ID列表，按推荐度从高到低排序，最多返回5个。"
            },
            {
                "role": "user",
                "content": f"用户ID: {user_id}\n历史评分:\n{history_str}\n\n候选电影ID列表:\n{candidates_str}\n\n请推荐最适合该用户的5部电影，只返回电影ID列表，格式为[电影ID1, 电影ID2, 电影ID3, 电影ID4, 电影ID5]"
            }
        ]
        
        try:
            print("尝试调用豆包API...")
            response = self.chat_completion(messages)
            print("豆包API调用成功！")
            content = response["choices"][0]["message"]["content"]
            print(f"豆包返回内容: {content}")
            # 解析返回的列表
            import re
            match = re.search(r'\[(.*?)\]', content)
            if match:
                ids_str = match.group(1)
                ids = [int(id.strip()) for id in ids_str.split(',')]
                print(f"解析推荐结果: {ids}")
                return ids[:5]
            print("无法解析豆包返回的推荐结果")
            return []
        except Exception as e:
            print(f"豆包推荐失败: {e}")
            print("请检查以下几点:")
            print("1. API密钥是否正确")
            print("2. 模型名称是否正确")
            print("3. API端点是否正确")
            print("4. 网络连接是否正常")
            return []


class DeepSeekClient:
    """DeepSeek 大模型 API 客户端"""
    
    def __init__(self, api_key, base_url="https://api.deepseek.com/v1"):
        """
        初始化 DeepSeek 客户端
        
        Args:
            api_key: API 密钥
            base_url: API 基础 URL
        """
        self.api_key = api_key
        self.base_url = base_url
    
    def chat_completion(self, messages, model="deepseek-chat", temperature=0.7, max_tokens=200):
        """
        发送聊天请求
        
        Args:
            messages: 消息列表，格式：[{"role": "user", "content": "..."}]
            model: 模型名称
            temperature: 温度参数（0-2）
            max_tokens: 最大生成 token 数（默认200，快速回复）
        
        Returns:
            dict: API 响应结果
        """

    def get_movie_recommendations(self, user_id, user_history, movie_candidates):
        """
        获取电影推荐
        
        Args:
            user_id: 用户 ID
            user_history: 用户历史评分
            movie_candidates: 候选电影列表
        
        Returns:
            list: 推荐电影 ID 列表
        """
        # 构建提示词
        history_str = "\n".join([f"电影ID: {mid}, 评分: {rating}" for mid, rating in user_history.items()])
        candidates_str = ", ".join([str(mid) for mid in movie_candidates])
        
        messages = [
            {
                "role": "system",
                "content": "你是一个专业的电影推荐助手，根据用户的历史评分和候选电影列表，推荐最适合的电影。请只返回推荐的电影ID列表，按推荐度从高到低排序，最多返回5个。"
            },
            {
                "role": "user",
                "content": f"用户ID: {user_id}\n历史评分:\n{history_str}\n\n候选电影ID列表:\n{candidates_str}\n\n请推荐最适合该用户的5部电影，只返回电影ID列表，格式为[电影ID1, 电影ID2, 电影ID3, 电影ID4, 电影ID5]"
            }
        ]
        
        try:
            response = self.chat_completion(messages)
            content = response["choices"][0]["message"]["content"]
            # 解析返回的列表
            import re
            match = re.search(r'\[(.*?)\]', content)
            if match:
                ids_str = match.group(1)
                ids = [int(id.strip()) for id in ids_str.split(',')]
                return ids[:5]
            return []
        except Exception as e:
            print(f"DeepSeek 推荐失败: {e}")
            return []


class LLMRecommendService:
    """大模型推荐服务"""
    
    def __init__(self, doubao_api_key=None, doubao_app_id=None, deepseek_api_key=None):
        """
        初始化大模型推荐服务
        
        Args:
            doubao_api_key: 豆包 API 密钥
            doubao_app_id: 豆包应用 ID
            deepseek_api_key: DeepSeek API 密钥
        """
        self.doubao_client = DoubaoClient(doubao_api_key, doubao_app_id) if doubao_api_key and doubao_app_id else None
        self.deepseek_client = DeepSeekClient(deepseek_api_key) if deepseek_api_key else None
    
    def get_recommendations(self, user_id, user_history, movie_candidates, model="doubao"):
        """
        获取推荐
        
        Args:
            user_id: 用户 ID
            user_history: 用户历史评分
            movie_candidates: 候选电影列表
            model: 使用的模型，可选值: "doubao", "deepseek"
        
        Returns:
            list: 推荐电影 ID 列表
        """
        if model == "doubao" and self.doubao_client:
            return self.doubao_client.get_movie_recommendations(user_id, user_history, movie_candidates)
        elif model == "deepseek" and self.deepseek_client:
            return self.deepseek_client.get_movie_recommendations(user_id, user_history, movie_candidates)
        else:
            return []

    def chat(self, messages, model="doubao", max_tokens=800):
        """
        进行 AI 对话
        
        Args:
            messages: 消息列表
            model: 使用的模型，默认 "doubao"
            max_tokens: 最大生成 token 数，默认 800
        
        Returns:
            str: AI 的回复内容
        """
        try:
            if model == "doubao" and self.doubao_client:
                response = self.doubao_client.chat_completion(messages, max_tokens=max_tokens)
                return response["choices"][0]["message"]["content"]
            elif model == "deepseek" and self.deepseek_client:
                response = self.deepseek_client.chat_completion(messages, max_tokens=max_tokens)
                return response["choices"][0]["message"]["content"]
            else:
                return "AI 服务暂不可用，请检查 API 配置"
        except Exception as e:
            print(f"AI 对话失败: {e}")
            return f"抱歉，对话服务出错了: {str(e)}"

    def get_recommendations_with_context(self, user_id, user_history, movie_candidates, model="doubao", context=None):
        """
        获取带上下文的推荐
        
        Args:
            user_id: 用户 ID
            user_history: 用户历史评分
            movie_candidates: 候选电影列表
            model: 使用的模型，可选值: "doubao", "deepseek"
            context: 额外的上下文信息
        
        Returns:
            list: 推荐电影 ID 列表
        """
        # 构建提示词
        history_str = "\n".join([f"电影ID: {mid}, 评分: {rating}" for mid, rating in user_history.items()])
        candidates_str = ", ".join([str(mid) for mid in movie_candidates[:50]])  # 限制候选数量
        
        context_instruction = context + "\n" if context else ""
        
        messages = [
            {
                "role": "system",
                "content": "你是一个专业的电影推荐助手，根据用户的历史评分和候选电影列表，推荐最适合的电影。请只返回推荐的电影ID列表，按推荐度从高到低排序，最多返回5个。"
            },
            {
                "role": "user",
                "content": f"{context_instruction}用户ID: {user_id}\n历史评分:\n{history_str}\n\n候选电影ID列表:\n{candidates_str}\n\n请推荐最适合该用户的5部电影，只返回电影ID列表，格式为[电影ID1, 电影ID2, 电影ID3, 电影ID4, 电影ID5]"
            }
        ]
        
        try:
            if model == "doubao" and self.doubao_client:
                response = self.doubao_client.chat_completion(messages)
                content = response["choices"][0]["message"]["content"]
                import re
                match = re.search(r'\[(.*?)\]', content)
                if match:
                    ids_str = match.group(1)
                    ids = [int(id.strip()) for id in ids_str.split(',')]
                    return ids[:5]
            elif model == "deepseek" and self.deepseek_client:
                response = self.deepseek_client.chat_completion(messages)
                content = response["choices"][0]["message"]["content"]
                import re
                match = re.search(r'\[(.*?)\]', content)
                if match:
                    ids_str = match.group(1)
                    ids = [int(id.strip()) for id in ids_str.split(',')]
                    return ids[:5]
            return []
        except Exception as e:
            print(f"带上下文推荐失败: {e}")
            return []
