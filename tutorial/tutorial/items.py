# -*- coding: utf-8 -*-
"""
================================================
Scrapy 数据项定义
================================================
功能：定义电影数据的结构模型

字段说明：
- movieid: 电影 ID
- moviename: 电影名称
- showyear: 上映年份
- nation: 制片国家
- directors: 导演列表
- actors: 演员列表
- typelist: 类型列表
- image_urls: 图片 URL 列表
- images: 下载后的图片信息
- posterPath: 海报路径
- plotSummary: 剧情简介
- averageratings: 平均评分
- numRatings: 评分人数
- imdbnumber: IMDB 编号
- url: 详情页 URL
- description: 简要描述

@author whk
================================================
"""

import scrapy


class MovieItem(scrapy.Item):
    """电影数据项"""

    movieid = scrapy.Field()              # 电影 ID
    moviename = scrapy.Field()            # 电影名称
    showyear = scrapy.Field()             # 上映年份
    nation = scrapy.Field()               # 制片国家/地区
    directors = scrapy.Field()            # 导演列表
    actors = scrapy.Field()               # 主演列表
    typelist = scrapy.Field()             # 电影类型列表

    # 图片相关字段
    image_urls = scrapy.Field()           # 图片 URL 列表
    images = scrapy.Field()               # 下载后的图片信息
    posterPath = scrapy.Field()           # 海报本地路径

    # 内容相关字段
    plotSummary = scrapy.Field()          # 剧情简介
    description = scrapy.Field()          # 简要描述

    # 评分相关字段
    averageratings = scrapy.Field()       # 平均评分
    numRatings = scrapy.Field()           # 评分人数

    # 外部链接
    imdbnumber = scrapy.Field()           # IMDB 编号
    url = scrapy.Field()                  # 详情页 URL


