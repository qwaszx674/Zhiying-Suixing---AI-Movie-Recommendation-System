#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
================================================
简易 HTTP 测试服务器
================================================
功能：
- 提供健康检查接口
- 提供模拟推荐接口
- 用于快速测试和调试

端口：8000

@author whk
================================================
"""

import http.server
import json
import urllib.parse


class SimpleHTTPRequestHandler(http.server.BaseHTTPRequestHandler):
    """
    简单的 HTTP 请求处理器
    提供基础的 API 端点响应
    """

    def do_GET(self):
        """
        处理 GET 请求

        支持的路径：
        - /health: 健康检查
        - /recommend/{user_id}: 获取推荐（返回固定数据）
        """
        parsed_path = urllib.parse.urlparse(self.path)
        
        # 健康检查接口
        if parsed_path.path == '/health':
            self.send_response(200)
            self.send_header('Content-Type', 'application/json')
            self.end_headers()
            response = {"status": "healthy"}
            self.wfile.write(json.dumps(response).encode('utf-8'))
            return
        
        # 推荐接口（返回固定数据）
        elif parsed_path.path.startswith('/recommend/'):
            user_id = parsed_path.path.split('/')[-1]
            self.send_response(200)
            self.send_header('Content-Type', 'application/json')
            self.end_headers()
            response = {"recommended_movies": [1, 2, 3, 4, 5]}
            self.wfile.write(json.dumps(response).encode('utf-8'))
            return
        
        # 未找到路径
        else:
            self.send_response(404)
            self.send_header('Content-Type', 'text/plain')
            self.end_headers()
            self.wfile.write(b'Not Found')


def run(server_class=http.server.HTTPServer, handler_class=SimpleHTTPRequestHandler, port=8000):
    """
    启动 HTTP 服务器

    Args:
        server_class: HTTP 服务器类
        handler_class: 请求处理器类
        port: 监听端口（默认 8000）
    """
    server_address = ('', port)
    httpd = server_class(server_address, handler_class)
    print(f'Server running on port {port}')
    httpd.serve_forever()


if __name__ == '__main__':
    run()