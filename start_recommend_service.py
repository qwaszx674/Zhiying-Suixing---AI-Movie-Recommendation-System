#!/usr/bin/env python3
import http.server
import json
import urllib.parse
import threading
import time

class RecommendationHandler(http.server.BaseHTTPRequestHandler):
    def do_GET(self):
        parsed_path = urllib.parse.urlparse(self.path)
        
        if parsed_path.path == '/health':
            self.send_response(200)
            self.send_header('Content-Type', 'application/json')
            self.end_headers()
            response = {"status": "healthy", "service": "AI推荐服务"}
            self.wfile.write(json.dumps(response).encode('utf-8'))
            return
        
        elif parsed_path.path.startswith('/recommend/'):
            try:
                user_id = int(parsed_path.path.split('/')[-1])
                self.send_response(200)
                self.send_header('Content-Type', 'application/json')
                self.end_headers()
                # 返回一些示例推荐结果
                recommendations = [1, 2, 3, 4, 5]
                response = {"recommended_movies": recommendations}
                self.wfile.write(json.dumps(response).encode('utf-8'))
                return
            except ValueError:
                self.send_response(400)
                self.send_header('Content-Type', 'application/json')
                self.end_headers()
                error_response = {"error": "Invalid user ID"}
                self.wfile.write(json.dumps(error_response).encode('utf-8'))
                return
        
        else:
            self.send_response(404)
            self.send_header('Content-Type', 'text/plain')
            self.end_headers()
            self.wfile.write(b'Not Found')

def run_server():
    server = http.server.HTTPServer(('', 8000), RecommendationHandler)
    print("推荐服务启动在 http://localhost:8000")
    print("可用的API端点:")
    print("  GET /health - 健康检查")
    print("  GET /recommend/{user_id} - 获取推荐")
    server.serve_forever()

if __name__ == '__main__':
    # 在后台线程中启动服务器
    server_thread = threading.Thread(target=run_server)
    server_thread.daemon = False
    server_thread.start()
    
    print("推荐服务已启动并在后台运行...")
    print("按 Ctrl+C 停止服务")
    
    # 保持主线程运行
    try:
        while True:
            time.sleep(1)
    except KeyboardInterrupt:
        print("\n服务已停止")