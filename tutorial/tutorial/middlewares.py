# -*- coding: utf-8 -*-

# Define here the models for your spider middleware
#
# See documentation in:
# https://doc.scrapy.org/en/latest/topics/spider-middleware.html

from scrapy import signals

import random
import base64
import hashlib

USER_AGENTS = [
    'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36',
    'Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:121.0) Gecko/20100101 Firefox/121.0',
    'Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36',
    'Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36',
    'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/119.0.0.0 Safari/537.36',
    'Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/17.0 Safari/605.1.15',
]

PROXY_LIST = [
    'http://127.0.0.1:7897',
]

class TutorialSpiderMiddleware(object):
    # Not all methods need to be defined. If a method is not defined,
    # scrapy acts as if the spider middleware does not modify the
    # passed objects.

    @classmethod
    def from_crawler(cls, crawler):
        # This method is used by Scrapy to create your spiders.
        s = cls()
        crawler.signals.connect(s.spider_opened, signal=signals.spider_opened)
        return s

    def process_spider_input(self, response, spider):
        return None

    def process_spider_output(self, response, result, spider):
        for i in result:
            yield i

    def process_spider_exception(self, response, exception, spider):
        pass

    def process_start_requests(self, start_requests, spider):
        for r in start_requests:
            yield r

    def spider_opened(self, spider):
        spider.logger.info('Spider opened: %s' % spider.name)


class TutorialDownloaderMiddleware(object):

    @classmethod
    def from_crawler(cls, crawler):
        s = cls()
        crawler.signals.connect(s.spider_opened, signal=signals.spider_opened)
        return s

    def process_request(self, request, spider):
        request.headers['User-Agent'] = random.choice(USER_AGENTS)

        if random.random() < 0.3 and PROXY_LIST:
            proxy = random.choice(PROXY_LIST)
            request.meta['proxy'] = proxy
            spider.logger.debug(f"使用代理：{proxy}")

        request.headers['Accept-Encoding'] = 'gzip, deflate, br'
        request.headers['Cache-Control'] = 'no-cache'

        return None

    def process_response(self, request, response, spider):
        if response.status in [403, 429, 503]:
            spider.logger.warning(f"⚠️  遇到反爬响应 {response.status}: {request.url}")

            if response.status == 429:
                spider.logger.warning("触发频率限制，等待 5 秒后重试...")
                time.sleep(5)
                return request.copy()

        if response.status == 200:
            spider.logger.debug(f"✓ 成功：{request.url}")

        return response

    def process_exception(self, request, exception, spider):
        error_msg = str(exception)

        if 'timeout' in error_msg.lower():
            spider.logger.error(f"⏱️  请求超时：{request.url}")
        elif 'connection' in error_msg.lower():
            spider.logger.error(f"🔌 连接错误：{request.url}")
        else:
            spider.logger.error(f"❌ 异常：{error_msg} - {request.url}")

        return None

    def spider_opened(self, spider):
        spider.logger.info('Downloader middleware opened')
