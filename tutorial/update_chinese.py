#!/usr/bin/env python
# -*- coding: utf-8 -*-
"""
批量更新电影剧情简介为中文
使用豆瓣 API 搜索并获取中文数据
"""

import mysql.connector
import requests
import re
import time
from html import unescape

class MovieUpdater:
    def __init__(self):
        # 连接数据库
        try:
            self.conn = mysql.connector.connect(
                user='root',
                password='123456',
                database='movie',
                host='localhost',
                charset='utf8mb4'
            )
            self.cursor = self.conn.cursor()
            print("✓ 数据库连接成功")
        except Exception as e:
            print(f"✗ 数据库连接失败：{e}")
            raise

    def search_douban(self, movie_name):
        """在豆瓣搜索电影"""
        try:
            search_url = f"https://movie.douban.com/j/subject_suggest?q={movie_name}"
            response = requests.get(search_url, headers={
                'User-Agent': 'Mozilla/5.0 (iPhone; CPU iPhone OS 14_0 like Mac OS X)',
                'Accept': 'application/json'
            }, timeout=10)

            if response.status_code == 200:
                results = response.json()
                return results
        except Exception as e:
            print(f"  搜索失败 {movie_name}: {e}")

        return []

    def get_movie_detail(self, subject_id):
        """获取电影详情页面"""
        try:
            detail_url = f"https://movie.douban.com/subject/{subject_id}/"
            response = requests.get(detail_url, headers={
                'User-Agent': 'Mozilla/5.0 (iPhone; CPU iPhone OS 14_0 like Mac OS X)',
                'Accept': 'text/html'
            }, timeout=10)

            if response.status_code == 200:
                return response.text
        except Exception as e:
            print(f"  获取详情页失败：{e}")

        return None

    def parse_detail(self, html_content):
        """解析电影详情页 HTML"""
        if not html_content:
            return None

        data = {}

        # 解析剧情简介
        summary_patterns = [
            r'<span property="v:summary"[^>]*>(.*?)</span>',
            r'<span class="all hidden"[^>]*>(.*?)</span>',
            r'#link-report[^>]*>\s*<span[^>]*>(.*?)</span>'
        ]

        for pattern in summary_patterns:
            summary_match = re.search(pattern, html_content, re.DOTALL)
            if summary_match:
                summary = summary_match.group(1)
                # 清理 HTML 标签和空白字符
                summary = re.sub(r'<[^>]+>', '', summary)
                summary = unescape(summary).strip()
                summary = re.sub(r'\s+', ' ', summary)

                if len(summary) > 50:  # 确保简介有足够长度
                    data['plotsummary'] = summary
                    break

        # 解析导演
        directors_match = re.search(r'导演[:：]\s*</span>\s*<a[^>]*>(.*?)</a>', html_content)
        if directors_match:
            directors = re.sub(r'<[^>]+>', '', directors_match.group(1)).strip()
            data['directors'] = directors

        # 解析主演
        actors_pattern = r'主演[:：]\s*</span>\s*<a[^>]*>(.*?)</a>'
        actors_matches = re.findall(actors_pattern, html_content)
        if actors_matches:
            actors = [re.sub(r'<[^>]+>', '', a).strip() for a in actors_matches]
            data['actors'] = ','.join(actors[:5])  # 只取前 5 个主演

        # 解析类型
        genres_pattern = r'<span property="v:genre"[^>]*>(.*?)</span>'
        genres_matches = re.findall(genres_pattern, html_content)
        if genres_matches:
            genres = [re.sub(r'<[^>]+>', '', g).strip() for g in genres_matches]
            data['typelist'] = ','.join(genres)

        # 解析上映年份
        year_match = re.search(r'<span class="year">\((\d{4})\)</span>', html_content)
        if year_match:
            data['showyear'] = f"{year_match.group(1)}-01-01"

        # 解析国家
        nation_match = re.search(r'制片国家/地区[:：]\s*</span>([^<]+)', html_content)
        if nation_match:
            nation = nation_match.group(1).strip().split('/')[0].strip()
            data['nation'] = nation[:50]

        return data if data else None

    def update_movie(self, movieid, data):
        """更新电影数据"""
        if not data:
            return False

        update_sql = """
            UPDATE movie
            SET plotsummary = %s,
                directors = %s,
                actors = %s,
                typelist = %s,
                nation = %s,
                releasedate = %s
            WHERE movieid = %s
        """

        try:
            self.cursor.execute(update_sql, (
                data.get('plotsummary', ''),
                data.get('directors', ''),
                data.get('actors', ''),
                data.get('typelist', ''),
                data.get('nation', ''),
                data.get('showyear'),
                movieid
            ))
            self.conn.commit()
            return True
        except Exception as e:
            print(f"  更新数据库失败：{e}")
            self.conn.rollback()
            return False

    def run(self, limit=100):
        """执行批量更新"""
        print(f"\n开始更新最多 {limit} 部电影的剧情简介...\n")

        # 查询所有电影（只更新前 limit 部）
        query_sql = """
            SELECT movieid, moviename
            FROM movie
            WHERE movieid <= 20
            ORDER BY movieid
            LIMIT %s
        """

        self.cursor.execute(query_sql, (limit,))
        movies = self.cursor.fetchall()

        total = len(movies)
        print(f"找到 {total} 部需要更新的电影\n")

        success_count = 0
        fail_count = 0

        for idx, (movieid, moviename) in enumerate(movies, 1):
            print(f"[{idx}/{total}] 处理：{moviename} (ID: {movieid})")

            # 搜索豆瓣
            search_results = self.search_douban(moviename)

            if not search_results:
                print(f"  ✗ 未找到匹配结果")
                fail_count += 1
                time.sleep(1)
                continue

            # 尝试每个搜索结果
            found = False
            for result in search_results[:3]:  # 最多尝试前 3 个结果
                if result.get('type') != 'movie':
                    continue

                subject_id = result.get('id', '').replace('db:', '')

                if not subject_id:
                    continue

                # 获取详情页
                html_content = self.get_movie_detail(subject_id)

                if not html_content:
                    continue

                # 解析详情
                data = self.parse_detail(html_content)

                if data and 'plotsummary' in data:
                    # 更新数据库
                    if self.update_movie(movieid, data):
                        print(f"  ✓ 更新成功 - 简介长度：{len(data['plotsummary'])}")
                        success_count += 1
                        found = True
                        time.sleep(2)  # 避免请求过快
                        break

            if not found:
                print(f"  ✗ 未能获取中文数据")
                fail_count += 1

            time.sleep(1)

        print(f"\n{'='*60}")
        print(f"更新完成！")
        print(f"成功：{success_count} 部")
        print(f"失败：{fail_count} 部")
        print(f"{'='*60}\n")

        # 显示更新后的示例
        print("更新后的电影示例：")
        self.cursor.execute("""
            SELECT movieid, moviename, LEFT(plotsummary, 50)
            FROM movie
            WHERE plotsummary IS NOT NULL AND LENGTH(plotsummary) > 50
            ORDER BY movieid DESC
            LIMIT 5
        """)

        examples = self.cursor.fetchall()
        for movieid, name, summary in examples:
            print(f"  • {name} (ID:{movieid}): {summary}...")

    def close(self):
        """关闭连接"""
        if self.cursor:
            self.cursor.close()
        if self.conn:
            self.conn.close()
        print("\n数据库连接已关闭")

if __name__ == '__main__':
    updater = MovieUpdater()
    try:
        # 更新最多 100 部电影
        updater.run(limit=100)
    finally:
        updater.close()
