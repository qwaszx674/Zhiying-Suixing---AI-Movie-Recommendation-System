# -*- coding: utf-8 -*-
"""
================================================
AI 电影推荐服务 (FastAPI)
================================================
功能：
- 基于余弦相似度的电影推荐算法
- 集成豆包和DeepSeek大模型推荐
- 从 MySQL 实时加载用户评分数据
- 提供 RESTful API 接口
- 支持 CORS 跨域请求

技术栈：
- FastAPI: Web 框架
- NumPy: 数值计算
- Scikit-learn: 余弦相似度计算
- PyMySQL: MySQL 数据库连接
- 豆包大模型 API
- DeepSeek 大模型 API


================================================
"""

from fastapi import FastAPI, Query, Request
from fastapi.middleware.cors import CORSMiddleware
import numpy as np
from sklearn.metrics.pairwise import cosine_similarity
import pymysql
from llm_clients import LLMRecommendService

# ========== 创建 FastAPI 应用实例 ==========
app = FastAPI(title="AI电影推荐服务")

# ========== 配置 CORS 跨域中间件 ==========
app.add_middleware(
    CORSMiddleware,
    allow_origins=["*"],           # 允许所有来源
    allow_credentials=True,        # 允许携带凭证
    allow_methods=["*"],           # 允许所有 HTTP 方法
    allow_headers=["*"],           # 允许所有请求头
)

# ========== 全局缓存变量 ==========
movie_similarity_cache = None      # 电影相似度矩阵缓存
all_movies_list_cache = []         # 所有电影 ID 列表缓存
user_movie_ratings_cache = {}      # 用户评分字典缓存

# ========== 大模型配置 ==========
# 注意：需要从火山引擎控制台获取正确的Endpoint ID
# 访问: https://console.volcengine.com/ark/
# 在"在线推理"页面查看你的Endpoint ID (格式: ep-xxxxxxxxxxxxx)

DOUBAO_API_KEY = "#你的api#"
DOUBAO_ENDPOINT_ID = ""  # 替换为从控制台获取的Endpoint ID
DOUBAO_APP_ID = ""
DEEPSEEK_API_KEY = ""

# 初始化大模型推荐服务
llm_service = LLMRecommendService(
    doubao_api_key=DOUBAO_API_KEY,
    doubao_app_id=DOUBAO_APP_ID,
    deepseek_api_key=DEEPSEEK_API_KEY
)

# 设置豆包的Endpoint ID
if hasattr(llm_service, 'doubao_client') and llm_service.doubao_client:
    llm_service.doubao_client.endpoint_id = DOUBAO_ENDPOINT_ID


def load_data_and_compute():
    """
    从 MySQL 数据库加载最新数据并重新计算相似度矩阵

    工作流程：
    1. 连接数据库并查询 alstab 表
    2. 构建用户-电影评分字典
    3. 构建评分矩阵
    4. 计算电影间的余弦相似度
    """
    global user_movie_ratings_cache, movie_similarity_cache, all_movies_list_cache

    try:
        # 建立数据库连接
        connection = pymysql.connect(
            host='localhost',
            user='root',
            password='123456',
            database='movie'
        )
        cursor = connection.cursor()

        # 查询用户评分数据
        cursor.execute("SELECT userId, movieId, rating FROM alstab")
        rows = cursor.fetchall()

        # 构建评分数据结构
        temp_dict = {}               # 用户评分字典 {userId: {movieId: rating}}
        movies_set = set()           # 电影 ID 集合

        for row in rows:
            uid, mid, rating = int(row[0]), int(row[1]), float(row[2])
            if uid not in temp_dict:
                temp_dict[uid] = {}
            temp_dict[uid][mid] = rating
            movies_set.add(mid)

        # 更新全局缓存
        all_movies_list_cache = sorted(list(movies_set))
        user_movie_ratings_cache = temp_dict

        # 计算余弦相似度矩阵
        all_users = sorted(temp_dict.keys())
        if all_users and all_movies_list_cache:
            # 构建用户-电影评分矩阵
            rating_matrix = np.zeros((len(all_users), len(all_movies_list_cache)))
            for i, user in enumerate(all_users):
                for j, movie in enumerate(all_movies_list_cache):
                    rating_matrix[i, j] = temp_dict[user].get(movie, 0)

            # 转置得到电影-用户矩阵，并计算相似度
            movie_features = rating_matrix.T
            movie_similarity_cache = cosine_similarity(movie_features)
            
            print(f"✅ 数据库同步成功！用户数: {len(all_users)}, 电影数: {len(all_movies_list_cache)}")

    except Exception as e:
        print(f"❌ 数据库同步失败: {e}")
        print("⚠️ 使用默认数据作为 fallback")
        # 使用默认数据作为 fallback
        if not all_movies_list_cache:
            all_movies_list_cache = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]
        if not user_movie_ratings_cache:
            user_movie_ratings_cache = {1: {1: 5, 2: 4}, 2: {3: 5, 4: 4}}
        # 确保相似度矩阵不为 None
        if movie_similarity_cache is None:
            # 创建一个简单的相似度矩阵
            num_movies = len(all_movies_list_cache)
            movie_similarity_cache = np.eye(num_movies)


@app.on_event("startup")
async def startup_event():
    """
    应用启动时初始化推荐系统
    首次加载数据到缓存
    """
    print("正在初始化 AI 推荐系统...")
    load_data_and_compute()
    print(f"AI 推荐系统启动完成！当前电影数: {len(all_movies_list_cache)}")


@app.get("/recommend/{user_id}")
async def get_recommendations(user_id: int, model: str = Query("cosine", description="推荐模型: cosine, doubao, deepseek")):
    """
    获取用户的个性化电影推荐

    Args:
        user_id: 用户 ID
        model: 推荐模型，可选值: cosine (余弦相似度), doubao (豆包大模型), deepseek (DeepSeek大模型)

    Returns:
        dict: 包含推荐电影 ID 列表的字典
              {"recommended_movies": [movieId1, movieId2, ...]}
    """
    # 每次请求都刷新数据，确保推荐是实时的
    load_data_and_compute()

    try:
        # 获取用户历史评分
        user_ratings = user_movie_ratings_cache.get(user_id, {})
        watched_movies = set(user_ratings.keys())

        # 根据选择的模型获取推荐
        rec_ids = []
        if model in ["doubao", "deepseek"]:
            try:
                # 构建候选电影列表（未观看的电影）
                candidate_movies = [mid for mid in all_movies_list_cache if mid not in watched_movies]
                if not candidate_movies:
                    candidate_movies = all_movies_list_cache[:10]  # 如果都看过了，就用前10个作为候选
                
                # 使用大模型获取推荐
                rec_ids = llm_service.get_recommendations(user_id, user_ratings, candidate_movies, model)
                
                # 确保返回的电影ID都是有效的
                rec_ids = [mid for mid in rec_ids if mid in all_movies_list_cache]
                
                # 如果大模型推荐为空，使用余弦相似度作为 fallback
                if not rec_ids:
                    model = "cosine"
            except Exception as e:
                print(f"Error: {model} model failed: {e}")
                # 大模型调用失败，使用余弦相似度作为 fallback
                model = "cosine"
        
        # 使用余弦相似度推荐
        if model == "cosine":
            # 计算未观看电影的推荐分数
            recommendations = []
            for movie_id in all_movies_list_cache:
                if movie_id not in watched_movies:
                    score = calculate_score(user_id, movie_id, watched_movies)
                    recommendations.append((movie_id, score))

            # 按分数降序排序，取前 5 个
            recommendations.sort(key=lambda x: x[1], reverse=True)
            rec_ids = [x[0] for x in recommendations[:5]]

        # 如果推荐不足 5 个，用未观看电影补齐
        while len(rec_ids) < 5 and len(all_movies_list_cache) > len(rec_ids):
            for mid in all_movies_list_cache:
                if mid not in rec_ids and mid not in watched_movies:
                    rec_ids.append(mid)
                    break

        return {"recommended_movies": rec_ids, "model_used": model}

    except Exception as e:
        print(f"Error: Recommendation calculation failed: {e}")
        # 返回默认推荐
        return {"recommended_movies": [1, 2, 3, 4, 5], "model_used": "default"}


@app.post("/chat")
async def chat_with_ai(request: Request):
    """AI 聊天对话接口"""
    try:
        data = await request.json()
        messages = data.get("messages", [])
        user_id = data.get("user_id", 1)
        print(f"=" * 50)
        print(f"收到 AI 对话请求")
        print(f"用户ID: {user_id}")
        print(f"消息历史: {len(messages)} 条")
        if messages:
            print(f"最后一条消息: {messages[-1].get('content')[:100]}")
        print(f"=" * 50)
        
        last_message = messages[-1].get('content', '') if messages else ''
        
        genre_keywords = {
            '剧情': ['Drama', '剧情'],
            '爱情': ['Romance', '爱情'],
            '动作': ['Action', '动作'],
            '喜剧': ['Comedy', '喜剧'],
            '悬疑': ['Mystery', 'Thriller', '悬疑', '惊悚'],
            '犯罪': ['Crime', '犯罪'],
            '动画': ['Animation', '动画'],
            '冒险': ['Adventure', '冒险'],
            '奇幻': ['Fantasy', '奇幻'],
            '灾难': ['Disaster', '灾难'],
        }
        
        detected_genre = None
        for genre_cn, keywords in genre_keywords.items():
            if any(keyword in last_message for keyword in keywords):
                detected_genre = genre_cn
                break
        
        if detected_genre and '推荐' in last_message:
            print(f"🎯 检测到类型偏好: {detected_genre}")
            
            # 直接使用大模型自由推荐，不查询数据库
            print(f"🤖 使用大模型自由推荐{detected_genre}电影...")
            
            messages_with_context = [
                {
                    "role": "system",
                    "content": f"你是一个专业的电影推荐助手。请推荐5部高分{detected_genre}电影，每部电影包含：片名、评分、简短推荐理由（50字以内）。格式简洁明了。"
                },
                {
                    "role": "user",
                    "content": f"请推荐5部经典的{detected_genre}电影"
                }
            ]
            
            try:
                ai_response = llm_service.chat(messages_with_context, model="doubao", max_tokens=1000)
                print(f"✅ 大模型推荐成功，回复长度: {len(ai_response)}")
                return {"status": "success", "content": ai_response}
            except Exception as e:
                print(f"❌ 大模型推荐失败: {e}")
                return {"status": "success", "content": f"抱歉，暂时无法为您推荐{detected_genre}电影。"}

        print("调用普通对话模式...")
        try:
            ai_response = llm_service.chat(messages, model="doubao", max_tokens=800)
            print(f"AI 回复长度: {len(ai_response)} 字符")
            print(f"AI 回复预览: {ai_response[:200]}...")
            return {"status": "success", "content": ai_response}
        except Exception as chat_error:
            print(f"❌ 豆包API调用失败: {chat_error}")
            import traceback
            traceback.print_exc()
            return {"status": "error", "message": f"AI服务暂时不可用: {str(chat_error)}"}

    except Exception as e:
        print(f"❌ AI 对话接口错误: {e}")
        import traceback
        traceback.print_exc()
        return {"status": "error", "message": str(e)}


def calculate_score(user_id, target_movie, watched):
    """
    基于余弦相似度计算目标电影的推荐分数

    算法：加权平均法
    score = Σ(similarity * rating) / Σ|similarity|

    Args:
        user_id: 用户 ID
        target_movie: 目标电影 ID
        watched: 用户已观看电影集合

    Returns:
        float: 推荐分数（0-5 分）
    """
    score = 0.0
    sim_sum = 0.0
    user_rats = user_movie_ratings_cache.get(user_id, {})

    # 检查目标电影是否在缓存中
    if target_movie not in all_movies_list_cache:
        return 0

    # 检查相似度矩阵是否存在
    if movie_similarity_cache is None:
        return 0

    target_idx = all_movies_list_cache.index(target_movie)

    # 遍历用户已观看的电影，累加相似度加权评分
    for wm in watched:
        if wm in all_movies_list_cache:
            wm_idx = all_movies_list_cache.index(wm)
            try:
                sim = movie_similarity_cache[target_idx][wm_idx]
                score += sim * user_rats[wm]
                sim_sum += abs(sim)
            except (IndexError, TypeError):
                # 处理索引错误或类型错误
                continue

    # 返回加权平均分
    return score / sim_sum if sim_sum > 0 else 0


# ========== 主程序入口 ==========
if __name__ == "__main__":
    import uvicorn
    import asyncio
    
    # 兼容 Python 3.6
    if hasattr(asyncio, 'run'):
        # 启动 Uvicorn 服务器，监听 0.0.0.0:8000
        print("🚀 正在启动 AI 推荐服务...")
        print("📡 服务地址: http://localhost:8000")
        print("💬 聊天接口: http://localhost:8000/chat")
        print("🎬 推荐接口: http://localhost:8000/recommend/{user_id}")
        print("=" * 50)
        uvicorn.run(app, host="0.0.0.0", port=8000)
    else:
        loop = asyncio.get_event_loop()
        config = uvicorn.Config(app, host="0.0.0.0", port=8000)
        server = uvicorn.Server(config)
        print("🚀 正在启动 AI 推荐服务...")
        print("📡 服务地址: http://localhost:8000")
        print("=" * 50)
        loop.run_until_complete(server.serve())
