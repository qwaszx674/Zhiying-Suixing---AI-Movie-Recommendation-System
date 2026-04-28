#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
================================================
简易电影推荐服务（基于标准库）
================================================
功能：
- 基于用户相似度的电影推荐
- 无需外部依赖，使用 Python 标准库
- 提供 RESTful API 接口

端口：8000

API 端点：
- GET /health: 健康检查
- GET /recommend/{user_id}: 获取推荐


================================================
"""

import http.server
import json
import urllib.parse
from http.server import BaseHTTPRequestHandler

# ========== 模拟用户-电影评分数据 ==========
user_movie_ratings = {
    1: {1: 5.0, 2: 4.0, 3: 3.0, 4: 5.0, 5: 4.0},
    2: {1: 4.0, 2: 5.0, 3: 4.0, 6: 5.0, 7: 4.0},
    3: {2: 3.0, 3: 5.0, 4: 4.0, 8: 5.0, 9: 4.0},
    4: {1: 5.0, 3: 4.0, 5: 5.0, 10: 4.0, 11: 5.0},
    5: {2: 4.0, 4: 5.0, 6: 4.0, 12: 5.0, 13: 4.0},
    6: {1: 3.0, 5: 4.0, 7: 5.0, 14: 4.0, 15: 5.0},
    7: {3: 5.0, 4: 4.0, 8: 5.0, 16: 4.0, 17: 5.0},
    8: {2: 5.0, 6: 4.0, 9: 5.0, 18: 4.0, 19: 5.0},
    9: {1: 4.0, 4: 5.0, 7: 4.0, 20: 5.0, 21: 4.0},
    10: {3: 4.0, 5: 5.0, 8: 4.0, 22: 5.0, 23: 4.0}
}


class RecommendationHandler(BaseHTTPRequestHandler):
    """
    推荐服务请求处理器
    处理健康检查和推荐请求
    """

    def do_GET(self):
        """
        处理 GET 请求

        路由：
        - /health: 健康检查
        - /recommend/{user_id}: 获取推荐
        """
        parsed_path = urllib.parse.urlparse(self.path)
        
        # 健康检查接口
        if parsed_path.path == '/health':
            self.send_response(200)
            self.send_header('Content-Type', 'application/json')
            self.end_headers()
            response = {"status": "healthy", "service": "AI推荐服务"}
            self.wfile.write(json.dumps(response).encode('utf-8'))
            return
        
        # 推荐接口
        elif parsed_path.path.startswith('/recommend/'):
            try:
                # 提取用户 ID
                user_id_str = parsed_path.path.split('/')[-1]
                user_id = int(user_id_str)
                
                # 获取推荐结果
                recommendations = self.get_recommendations(user_id)
                
                # 返回推荐结果
                self.send_response(200)
                self.send_header('Content-Type', 'application/json')
                self.end_headers()
                response = {"recommended_movies": recommendations}
                self.wfile.write(json.dumps(response).encode('utf-8'))
                
            except ValueError:
                self.send_response(400)
                self.send_header('Content-Type', 'application/json')
                self.end_headers()
                error_response = {"error": "Invalid user ID"}
                self.wfile.write(json.dumps(error_response).encode('utf-8'))
                
        else:
            self.send_response(404)
            self.send_header('Content-Type', 'text/plain')
            self.end_headers()
            self.wfile.write(b'Not Found')
    
    def get_recommendations(self, user_id):
        """
        获取用户的电影推荐

        算法流程：
        1. 找出用户评分最高的电影
        2. 寻找相似用户（共同评分电影数量）
        3. 从相似用户那里获取高分电影推荐
        4. 不足部分用热门电影补充

        Args:
            user_id: 用户 ID

        Returns:
            list: 推荐的电影 ID 列表（最多 5 个）
        """
        try:
            # 获取用户已评分的电影
            user_ratings = user_movie_ratings.get(user_id, {})
            watched_movies = set(user_ratings.keys())
            
            # 获取所有电影 ID
            all_movies = set()
            for ratings in user_movie_ratings.values():
                all_movies.update(ratings.keys())
            all_movies = sorted(list(all_movies))
            
            # 初始化推荐列表
            recommendations = []
            
            # 如果用户有评分历史，基于评分偏好推荐
            if user_ratings:
                # 找出用户评分最高的前 3 部电影
                highest_rated_movies = sorted(user_ratings.items(), key=lambda x: x[1], reverse=True)[:3]
                
                # 计算与其他用户的相似度（基于共同评分电影数量）
                similar_users = []
                for other_user, other_ratings in user_movie_ratings.items():
                    if other_user != user_id:
                        # 计算共同评分的电影数量
                        common_movies = set(user_ratings.keys()) & set(other_ratings.keys())
                        if len(common_movies) > 0:
                            similar_users.append((other_user, len(common_movies)))
                
                # 按相似度排序（共同评分越多越相似）
                similar_users.sort(key=lambda x: x[1], reverse=True)
                
                # 从最相似的 3 个用户那里获取推荐
                recommended_set = set()
                for similar_user, _ in similar_users[:3]:
                    similar_user_ratings = user_movie_ratings[similar_user]
                    # 获取该用户评分 >= 4.0 且当前用户未观看的电影
                    high_rated_movies = [movie for movie, rating in similar_user_ratings.items() 
                                      if rating >= 4.0 and movie not in watched_movies]
                    recommended_set.update(high_rated_movies[:2])  # 每个相似用户推荐 2 部
                
                recommendations = list(recommended_set)
                
            # 如果推荐不足 5 个，用热门电影补充
            if len(recommendations) < 5:
                # 计算每部电影的平均评分
                movie_avg_ratings = {}
                for user_ratings in user_movie_ratings.values():
                    for movie, rating in user_ratings.items():
                        if movie not in movie_avg_ratings:
                            movie_avg_ratings[movie] = []
                        movie_avg_ratings[movie].append(rating)
                
                # 计算平均评分并排序
                popular_movies = []
                for movie, ratings in movie_avg_ratings.items():
                    if movie not in watched_movies and movie not in recommendations:
                        avg_rating = sum(ratings) / len(ratings)
                        popular_movies.append((movie, avg_rating))
                
                # 按平均评分降序排序
                popular_movies.sort(key=lambda x: x[1], reverse=True)
                
                # 添加热门电影直到达到 5 个
                for movie, _ in popular_movies[:5 - len(recommendations)]:
                    recommendations.append(movie)
            
            # 如果还是不足，用默认电影补充
            if len(recommendations) < 5:
                default_movies = [1, 2, 3, 4, 5]
                for movie in default_movies:
                    if movie not in watched_movies and movie not in recommendations:
                        recommendations.append(movie)
                        if len(recommendations) >= 5:
                            break
            
            return recommendations[:5]
            
        except Exception as e:
            print(f"推荐失败: {str(e)}")
            return [1, 2, 3, 4, 5]  # 默认推荐


def run_server(host='0.0.0.0', port=8000):
    """
    启动 HTTP 服务器

    Args:
        host: 监听地址（默认 0.0.0.0）
        port: 监听端口（默认 8000）
    """
    server_address = (host, port)
    httpd = http.server.HTTPServer(server_address, RecommendationHandler)
    print(f"推荐服务启动在 http://{host}:{port}")
    print("可用的API端点:")
    print("  GET /health - 健康检查")
    print("  GET /recommend/{user_id} - 获取推荐")
    print("按 Ctrl+C 停止服务")
    
    try:
        httpd.serve_forever()
    except KeyboardInterrupt:
        print("\n服务已停止")
        httpd.shutdown()


if __name__ == "__main__":
    run_server()