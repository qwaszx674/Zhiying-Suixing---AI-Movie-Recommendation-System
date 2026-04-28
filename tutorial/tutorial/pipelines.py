# -*- coding: utf-8 -*-
"""
================================================
Scrapy 数据管道
================================================
功能：
- CustomImagePipeline: 图片下载和重命名
- TutorialPipeline: 数据存储到 MySQL 数据库

@author whk
================================================
"""

import mysql.connector
import logging
from tutorial.items import MovieItem
from scrapy.pipelines.images import ImagesPipeline
from scrapy import Request
import os

logger = logging.getLogger(__name__)


class TutorialPipeline(object):
    """
    电影数据存储管道
    将爬取的 MovieItem 数据存储到 MySQL 数据库
    """

    def __init__(self):
        """初始化数据库连接"""
        db_config = {
            'user': 'root',                # 数据库用户名
            'password': '123456',          # 数据库密码
            'database': 'movie',           # 数据库名称
            'host': 'localhost',           # 数据库主机
            'charset': 'utf8mb4',          # 字符集
            'use_unicode': True
        }

        try:
            self.conn = mysql.connector.connect(**db_config)
            self.cursor = self.conn.cursor()
            logger.info("数据库连接成功")
        except Exception as e:
            logger.error(f"数据库连接失败：{e}")
            raise

    def process_item(self, item, spider):
        """
        处理每个数据项，插入或更新到数据库

        Args:
            item: 爬取的数据项（MovieItem）
            spider: 爬虫实例

        Returns:
            item: 处理后的数据项
        """
        if not isinstance(item, MovieItem):
            return item

        try:
            # 获取本地图片路径
            local_image_path = ''
            if 'images' in item and item['images']:
                image_info = item['images'][0]
                if isinstance(image_info, dict):
                    local_image_path = '/assets/posters/' + image_info.get('path', '')
                else:
                    local_image_path = '/assets/posters/' + str(image_info)
            else:
                local_image_path = item.get('posterPath', '')

            # 构建 INSERT ... ON DUPLICATE KEY UPDATE SQL
            insert_sql = """
                INSERT INTO movie(
                    movieid, moviename, releasedate, videodisplay, imdbnumber,
                    category, numrating, averagerating, url, description,
                    imageurl, directors, actors, posterpath, plotsummary
                )
                VALUES (%s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s)
                ON DUPLICATE KEY UPDATE
                moviename = VALUES(moviename),
                releasedate = VALUES(releasedate),
                videodisplay = VALUES(videodisplay),
                imdbnumber = VALUES(imdbnumber),
                category = VALUES(category),
                numrating = VALUES(numrating),
                averagerating = VALUES(averagerating),
                url = VALUES(url),
                description = VALUES(description),
                imageurl = VALUES(imageurl),
                directors = VALUES(directors),
                actors = VALUES(actors),
                posterpath = VALUES(posterpath),
                plotsummary = VALUES(plotsummary)
            """

            # 转换日期格式
            showyear_str = item.get('showyear', '1995-01-01')
            if hasattr(showyear_str, 'strftime'):
                showyear_str = showyear_str.strftime('%Y-%m-%d')

            # 执行 SQL 插入
            self.cursor.execute(insert_sql, (
                item.get("movieid", 0),
                item.get("moviename", ""),
                showyear_str,
                item.get('nation', ''),
                item.get('imdbnumber', ''),
                item.get('typelist', ''),
                item.get("numRatings", 0),
                item.get("averageratings", 0.0),
                item.get('url', ''),
                item.get('description', ''),
                local_image_path,
                item.get("directors", ""),
                item.get("actors", ""),
                local_image_path,
                item.get("plotSummary", "")
            ))
            self.conn.commit()

            logger.info(f"✓ 保存成功：{item.get('moviename', 'Unknown')} (ID: {item.get('movieid', 0)})")

        except mysql.connector.errors.IntegrityError as e:
            logger.warning(f"数据完整性错误 (可能重复): {e}")
            self.conn.rollback()
        except Exception as e:
            logger.error(f"✗ 插入失败：{e}")
            self.conn.rollback()

        return item

    def close_spider(self, spider):
        """关闭数据库连接"""
        try:
            if self.cursor:
                self.cursor.close()
            if self.conn:
                self.conn.close()
            logger.info("数据库连接已关闭")
        except:
            pass


class CustomImagePipeline(ImagesPipeline):
    """
    自定义图片下载管道
    功能：下载电影海报并重命名为规范格式
    """

    def get_media_requests(self, item, info):
        """
        生成图片下载请求

        Args:
            item: 数据项
            info: 爬虫信息

        Yields:
            Request: 图片下载请求
        """
        if item.get('image_urls'):
            for image_url in item['image_urls']:
                if image_url:
                    yield Request(
                        image_url,
                        meta={
                            'movieid': item.get('movieid', 0),
                            'moviename': item.get('moviename', '')
                        }
                    )

    def file_path(self, request, response=None, info=None):
        """
        生成图片文件保存路径

        Args:
            request: 下载请求
            response: 响应对象
            info: 爬虫信息

        Returns:
            str: 文件路径
        """
        movieid = request.meta.get('movieid', 0)
        moviename = request.meta.get('moviename', '')

        # 清理文件名（只保留字母、数字、空格、横线、下划线）
        safe_name = "".join(c for c in moviename if c.isalnum() or c in (' ', '-', '_')).strip()
        safe_name = safe_name.replace(' ', '_')[:50]

        return f'movie_{movieid}_{safe_name}.jpg'

    def item_completed(self, results, item, info):
        """
        图片下载完成后的处理

        Args:
            results: 下载结果列表
            item: 数据项
            info: 爬虫信息

        Returns:
            item: 处理后的数据项
        """
        image_paths = [x['path'] for ok, x in results if ok]

        if not image_paths:
            item['images'] = []
            logger.warning(f"图片下载失败：{item.get('moviename')}")

        return item

