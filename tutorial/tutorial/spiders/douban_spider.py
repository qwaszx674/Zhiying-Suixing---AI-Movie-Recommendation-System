import scrapy
import json
import re
from tutorial.items import MovieItem

class DoubanSpider(scrapy.spiders.Spider):
    name = "douban"
    allowed_domains = ["douban.com"]

    # 使用豆瓣电影热榜 API
    base_url = "https://m.douban.com/rexxar/api/v2/subject_collection/"

    collections = [
        'movie_real_time_hotest',  # 实时热门
        'movie_top250',            # Top250
        'movie_showing',           # 正在热映
    ]

    def start_requests(self):
        for collection in self.collections:
            url = f"{self.base_url}{collection}/items?start=0&count=50"
            yield scrapy.Request(
                url=url,
                callback=self.parse_api,
                meta={'collection': collection},
                headers={
                    'User-Agent': 'Mozilla/5.0 (iPhone; CPU iPhone OS 14_0 like Mac OS X)',
                    'Referer': 'https://m.douban.com/'
                }
            )

    def parse_api(self, response):
        """解析 API 返回的 JSON 数据"""
        try:
            data = json.loads(response.body)
            items = data.get('items', [])

            self.logger.info(f"[{response.meta['collection']}] 获取到 {len(items)} 部电影")

            for item in items:
                subject = item.get('subject', {})
                movie_id = subject.get('id')
                title = subject.get('title', '')

                if movie_id and title:
                    # 直接访问详情页获取完整信息
                    detail_url = f"https://movie.douban.com/subject/{movie_id}/"

                    yield scrapy.Request(
                        url=detail_url,
                        callback=self.parse_detail,
                        meta={'movieid': movie_id},
                        headers={
                            'User-Agent': 'Mozilla/5.0 (iPhone; CPU iPhone OS 14_0 like Mac OS X)'
                        }
                    )

        except Exception as e:
            self.logger.error(f"解析 API 失败：{e}")

    def parse_detail(self, response):
        """解析电影详情页"""
        try:
            item = MovieItem()
            item['movieid'] = response.meta.get('movieid', 0)

            # 电影名称 - 尝试多种选择器
            title_elem = response.css('h1 span:nth-child(1)::text').get()
            if not title_elem:
                title_elem = response.css('h1::text').get()
                if title_elem:
                    title_elem = title_elem.strip().split('(')[0]
            item['moviename'] = title_elem.strip() if title_elem else ''

            # 导演
            directors = response.css('span[rel="v:directedBy"]::text').getall()
            item['directors'] = ','.join([d.strip() for d in directors if d.strip()])

            # 主演
            actors = response.css('span[rel="v:starring"]::text').getall()
            item['actors'] = ','.join([a.strip() for a in actors if a.strip()])

            # 年份
            year_text = response.css('span.year::text').get(default='')
            year_match = re.search(r'(\d{4})', year_text)
            if year_match:
                item['showyear'] = f"{year_match.group(1)}-01-01"
            else:
                item['showyear'] = '1995-01-01'

            # 国家
            info_text = response.css('#info').xpath('string(.)').get(default='')
            nation_match = re.search(r'制片国家/地区[:：]\s*([^\n]+)', info_text)
            if nation_match:
                nation = nation_match.group(1).strip()
                nation = re.sub(r'\s*/\s*.*$', '', nation)
                item['nation'] = nation[:50] if nation else ''
            else:
                item['nation'] = ''

            # 类型
            genres = response.css('span[property="v:genre"]::text').getall()
            item['typelist'] = ','.join([g.strip() for g in genres if g.strip()])

            # 评分
            rating = response.css('strong.rating_num::text').get()
            try:
                item['averageratings'] = float(rating) if rating else 0.0
            except:
                item['averageratings'] = 0.0

            # 评分人数
            rating_count = response.css('span[property="v:votes"]::text').get()
            try:
                item['numRatings'] = int(rating_count.replace(',', '')) if rating_count else 0
            except:
                item['numRatings'] = 0

            # 剧情简介 - 多种方式获取
            summary_elem = response.css('span.all.hidden::text').get()
            if not summary_elem:
                summary_elem = response.css('span[property="v:summary"]::text').get()
            if not summary_elem:
                summary_elem = response.css('#link-report-intra span::text').get()
            if not summary_elem:
                # 最后尝试：查找包含"剧情简介"的 div
                summary_elem = response.xpath('//span[contains(text(), "剧情简介")]/following-sibling::span/text()').get()

            item['plotSummary'] = summary_elem.strip() if summary_elem else ''

            # 海报
            poster_url = response.css('#mainpic img::attr(src)').get(default='')
            if poster_url:
                item['image_urls'] = [poster_url]
                item['posterPath'] = poster_url
            else:
                item['image_urls'] = []
                item['posterPath'] = ''

            # IMDB
            imdb_link = response.css('a[href*="imdb.com/title"]::attr(href)').get(default='')
            imdb_match = re.search(r'tt\d+', imdb_link)
            item['imdbnumber'] = imdb_match.group(0) if imdb_match else ''

            item['url'] = f"https://movie.douban.com/subject/{item['movieid']}/"
            item['description'] = item['plotSummary'][:100] + '...' if len(item['plotSummary']) > 100 else item['plotSummary']

            if item['moviename']:
                self.logger.info(f"✓ {item['moviename']} (ID: {item['movieid']}) - 简介长度：{len(item['plotSummary'])}")

            yield item

        except Exception as e:
            self.logger.error(f"✗ 解析失败：{e}")
