import scrapy
import json
from tutorial.items import MovieItem
import requests


class DmozSpider(scrapy.spiders.Spider):
    name = "demo"
    movie_id = 1
    allowed_domains = ["movielens.org"]
    start_urls = ["https://movielens.org/api/movies/"]

    def start_requests(self):
        headers = {
            'Connection': 'keep-alive',
            'User-Agent': 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/91.0.4472.124 Safari/537.36',
            'Accept': 'application/json, text/plain, */*',
        }

        cookies = self.settings.get('COOKIE')

        yield scrapy.Request(
            url=self.start_urls[0]+str(self.movie_id),
            headers=headers,
            cookies=cookies,
            callback=self.parse
        )

    def parse(self, response):
        item = None
        try:
            entity = json.loads(response.body)

            if entity and 'data' in entity and 'movieDetails' in entity['data']:
                movie = entity['data']['movieDetails'].get('movie', {})

                if movie and movie.get('title'):
                    item = MovieItem()
                    item['movieid'] = entity['data']['movieDetails']['movieId']
                    item['moviename'] = movie.get('title', '')
                    item['directors'] = ",".join(movie.get('directors', [])) if movie.get('directors') else ""
                    item['actors'] = ",".join(movie.get('actors', [])) if movie.get('actors') else ""

                    # 构建完整的图片 URL
                    poster_path = movie.get('posterPath', '')

                    if poster_path:
                        # MovieLens 的图片 URL 通常是相对路径，需要拼接完整 URL
                        if not poster_path.startswith('http'):
                            full_url = 'https://movielens.org' + poster_path
                        else:
                            full_url = poster_path
                    else:
                        full_url = ''

                    # 重要：将图片 URL 赋值给 image_urls 字段（必须是列表！）
                    item['image_urls'] = [full_url] if full_url else []
                    item['posterPath'] = full_url

                    plot_summary_en = movie.get('plotSummary', '')
                    item['plotSummary'] = self.translate_plotsummary(plot_summary_en) if plot_summary_en else ''
                    item['averageratings'] = movie.get('avgRating', 0)
                    item['numRatings'] = movie.get('numRatings', 0)

        except Exception as e:
            self.logger.error(f"解析错误 movieId {self.movie_id}: {e}")

        # 继续爬取下一部
        if self.movie_id < 100:
            self.movie_id += 1
            url = self.start_urls[0] + str(self.movie_id)
            yield scrapy.Request(url, dont_filter=True, callback=self.parse)

        # 只有在成功解析时才返回 item
        if item:
            yield item

    def translate_plotsummary(self, text):
        """使用翻译 API 将英文剧情简介翻译成中文"""
        if not text:
            return text

        try:
            # 这里可以调用百度翻译、有道翻译等 API
            # 示例（需要申请 API key）：
            # api_key = 'YOUR_API_KEY'
            # result = requests.post(
            #     'https://fanyi-api.baidu.com/api/trans/vip/translate',
            #     data={'q': text, 'from': 'en', 'to': 'zh'}
            # )
            # return result.json().get('trans_result', [{}])[0].get('dst', text)

            # 临时方案：直接返回原文，后续接入翻译 API
            return text
        except Exception as e:
            self.logger.error(f"翻译失败：{e}")
            return text












