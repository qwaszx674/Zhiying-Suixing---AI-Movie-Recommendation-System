# -*- coding: utf-8 -*-
"""
================================================
Scrapy 爬虫项目配置文件
================================================
功能：
- 配置爬虫行为参数
- 设置下载中间件和管道
- 配置图片下载和存储
- 设置请求头和代理

@author whk
================================================
"""

import os

# ========== 项目基本信息 ==========
BOT_NAME = 'tutorial'                    # 爬虫项目名称

SPIDER_MODULES = ['tutorial.spiders']    # 爬虫模块列表
NEWSPIDER_MODULE = 'tutorial.spiders'    # 新爬虫生成模块


# ========== 爬虫行为规范 ==========
# 用户代理设置（建议自定义）
# USER_AGENT = 'tutorial (+http://www.yourdomain.com)'

# 遵守 robots.txt 规则（设置为 False 以爬取所有页面）
ROBOTSTXT_OBEY = False

# ========== 并发控制配置 ==========
# 最大并发请求数（降低以避免被封）
CONCURRENT_REQUESTS = 1
CONCURRENT_REQUESTS_PER_DOMAIN = 1
CONCURRENT_REQUESTS_PER_IP = 1

# 下载延迟设置（秒）
DOWNLOAD_DELAY = 2
RANDOMIZE_DOWNLOAD_DELAY = True          # 随机化延迟时间


# ========== Cookie 配置 ==========
# 禁用 Cookie 中间件（手动设置 Cookie）
COOKIES_ENABLED = False
COOKIES_DEBUG = False

# 手动设置的 Cookie（用于登录状态）
COOKIE = {
    'uvts': '7DOzMIslkEqjsWyR',
    'ml4_session': '02f615a4084361ee56e2306b737bc2c1497153d2_c2d68bc7-775f-446c-af33-92404ae080c6'
}


# ========== 默认请求头 ==========
DEFAULT_REQUEST_HEADERS = {
    'Accept': 'text/html,application/xhtml+xml,application/xml;q=0.9,image/webp,*/*;q=0.8',
    'Accept-Language': 'zh-CN,zh;q=0.9,en;q=0.8',
    'Connection': 'keep-alive',
    'Upgrade-Insecure-Requests': '1',
}


# ========== 中间件配置 ==========
# 下载器中间件
DOWNLOADER_MIDDLEWARES = {
    'scrapy.downloadermiddlewares.httpproxy.HttpProxyMiddleware': 1,
    'tutorial.middlewares.TutorialDownloaderMiddleware': 543,
}

# 爬虫中间件（已注释）
# SPIDER_MIDDLEWARES = {
#     'tutorial.middlewares.TutorialSpiderMiddleware': 543,
# }


# ========== 数据管道配置 ==========
ITEM_PIPELINES = {
    'tutorial.pipelines.CustomImagePipeline': 1,    # 图片下载管道
    'tutorial.pipelines.TutorialPipeline': 2,       # 数据存储管道
}


# ========== 图片下载配置 ==========
IMAGES_URLS_FIELD = 'image_urls'         # 图片 URL 字段名
IMAGES_RESULT_FIELD = 'images'           # 图片结果字段名
IMAGES_STORE = 'C:/Users/whk/Downloads/Movie_Recommend-master/Movie/src/main/webapp/assets/posters'

# 创建图片存储目录
if not os.path.exists(IMAGES_STORE):
    os.makedirs(IMAGES_STORE)

IMAGES_EXPIRES = 90                      # 图片过期时间（天）
IMAGES_THUMBS = {                        # 缩略图尺寸
    'small': (150, 220),
}


# ========== 重试机制配置 ==========
RETRY_ENABLED = True                     # 启用重试
RETRY_TIMES = 3                          # 重试次数
RETRY_HTTP_CODES = [403, 429, 500, 502, 503, 504]  # 触发重试的状态码


# ========== 日志配置 ==========
LOG_LEVEL = 'INFO'                       # 日志级别
LOG_FILE = 'C:/Users/whk/Downloads/Movie_Recommend-master/tutorial/spider.log'  # 日志文件路径


# ========== 其他配置 ==========
TELNETCONSOLE_ENABLED = False            # 禁用 Telnet 控制台

MEMUSAGE_ENABLED = False                 # 禁用内存使用限制


# ========== 自动限速扩展（已注释） ==========
# AUTOTHROTTLE_ENABLED = True
# AUTOTHROTTLE_START_DELAY = 5
# AUTOTHROTTLE_MAX_DELAY = 60
# AUTOTHROTTLE_TARGET_CONCURRENCY = 1.0
# AUTOTHROTTLE_DEBUG = False


# ========== HTTP 缓存配置（已注释） ==========
# HTTPCACHE_ENABLED = True
# HTTPCACHE_EXPIRATION_SECS = 0
# HTTPCACHE_DIR = 'httpcache'
# HTTPCACHE_IGNORE_HTTP_CODES = []
# HTTPCACHE_STORAGE = 'scrapy.extensions.httpcache.FilesystemCacheStorage'


# ========== 代理配置（已注释） ==========
# HTTP_PROXY = 'http://127.0.0.1:7897'
# HTTPS_PROXY = 'http://127.0.0.1:7897'

