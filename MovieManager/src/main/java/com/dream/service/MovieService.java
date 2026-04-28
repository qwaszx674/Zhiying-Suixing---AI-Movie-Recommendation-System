package com.dream.service;

import com.dream.common.E3Result;
import com.dream.common.Page;
import com.dream.po.Category;
import com.dream.po.Movie;
import com.dream.po.NewMovie;
import com.dream.po.Query;
import com.dream.po.Selectquery;

import java.util.List;
import java.util.Map;

/**
 * 电影业务逻辑接口（MovieManager 专用）
 * <p>提供电影管理、分类关联、查询推荐等核心业务功能</p>
 *
 * @author whk
 * @version 3.0
 */
public interface MovieService {

    /**
     * 分页查询电影列表
     * @param searchQuery 查询条件对象
     * @return 分页结果对象
     */
    Page<NewMovie> getMoviePageList(Query searchQuery);

    /**
     * 删除电影及其分类关联
     * @param movieId 电影 ID
     */
    void removeMovieWithCategories(Integer movieId);

    /**
     * 查询所有电影分类
     * @return 分类列表
     */
    List<Category> getAllCategories();

    /**
     * 更新电影信息及分类关联
     * @param movieObject 电影对象
     * @param categoryIds 分类 ID 数组
     */
    void modifyMovieWithCategories(Movie movieObject, String[] categoryIds);

    /**
     * 新增电影及分类关联
     * @param movieObject 电影对象
     * @param categoryIds 分类 ID 数组
     */
    void createMovieWithCategories(Movie movieObject, String[] categoryIds);

    /**
     * 根据电影 ID 查询详细信息（含分类）
     * @param movieId 电影 ID
     * @return 增强版电影对象
     */
    NewMovie queryMovieDetailById(Integer movieId);

    /**
     * 查询默认热门电影（TOP N）
     * @param maxCount 返回的最大数量
     * @return 热门电影列表
     */
    E3Result SelectTopDefaultMovie(int maxCount);

    /**
     * 按分类和排序条件筛选电影
     * @param queryParam 查询参数对象
     * @return 符合条件的电影列表
     */
    E3Result SortMoiveBycategory(Selectquery queryParam);

    /**
     * 根据电影ID查询详情
     * @param movieId 电影唯一标识
     * @return 电影详情对象
     */
    E3Result SortMoiveByMovieid(int movieId);

    /**
     * 查询相似电影（最多5部）
     * @param baseMovieId 基准电影ID
     * @return 相似电影列表
     */
    E3Result Select5SimilarMoviesById(int baseMovieId);

    /**
     * 检查用户是否喜欢某部电影
     * @param userId 用户ID
     * @param movieIdStr 电影ID字符串
     * @return 喜好标志（1-喜欢，0-不喜欢）
     */
    int booluserunlikedmovie(int userId, String movieIdStr);

    /**
     * 插入或更新用户收藏的电影
     * @param queryParam 查询参数对象（包含用户ID和电影ID）
     */
    void InsertUserFavouriteMoive(Selectquery queryParam);

    /**
     * 根据ID获取电影对象
     * @param movieId 电影ID
     * @return 电影对象
     */
    Movie getMovieByMovieid(Integer movieId);

    /**
     * 按名称模糊搜索电影
     * @param movieNameKeyword 电影名称关键词
     * @return 匹配的电影列表
     */
    List<Movie> selectMoviesByName(String movieNameKeyword);

    /**
     * 获取相似电影ID字符串（用于写入推荐表）
     * @param baseMovieId 基准电影ID
     * @return 逗号分隔的相似电影ID串
     */
    String Select5SimilarMovies(int baseMovieId);

    /**
     * 分页查询电影列表
     * @param pageNum 页码（从1开始）
     * @param pageSize 每页大小
     * @param keyword 关键词（可选）
     * @param genre 类型（可选）
     * @param minRating 最小评分（可选）
     * @return 电影列表和总数
     */
    E3Result selectMoviesWithPagination(int pageNum, int pageSize, String keyword,
                                        String genre, Double minRating);

    /**
     * 分页查询高评分电影
     * @param minRating 最小评分
     * @param pageNum 页码（从1开始）
     * @param pageSize 每页大小
     * @return 高评分电影列表
     */
    E3Result selectHighRatingMoviesWithPagination(Double minRating, int pageNum, int pageSize);

    /**
     * 多条件组合搜索电影
     * @param keyword 关键词（可选）
     * @param genre 类型（可选）
     * @param director 导演（可选）
     * @param actor 演员（可选）
     * @param minRating 最小评分（可选）
     * @param startYear 起始年份（可选）
     * @param endYear 结束年份（可选）
     * @param pageNum 页码
     * @param pageSize 每页大小
     * @return 搜索结果
     */
    E3Result searchMoviesByMultipleCriteria(String keyword, String genre, String director,
                                            String actor, Double minRating,
                                            Integer startYear, Integer endYear,
                                            int pageNum, int pageSize);

    /**
     * 按导演搜索电影
     * @param director 导演姓名
     * @param limit 返回数量限制
     * @return 电影列表
     */
    E3Result searchByDirector(String director, int limit);

    /**
     * 按演员搜索电影
     * @param actor 演员姓名
     * @param limit 返回数量限制
     * @return 电影列表
     */
    E3Result searchByActor(String actor, int limit);

    /**
     * 按年份范围搜索电影
     * @param startYear 起始年份
     * @param endYear 结束年份
     * @param limit 返回数量限制
     * @return 电影列表
     */
    E3Result searchByYearRange(Integer startYear, Integer endYear, int limit);

    /**
     * 获取电影统计信息
     * @return 统计信息（总电影数、类型分布、年份分布等）
     */
    E3Result getMovieStatistics();

    /**
     * 按类型统计电影数量
     * @param genre 电影类型
     * @return 该类型的电影数量
     */
    int countMoviesByGenre(String genre);

    /**
     * 获取热门类型（前N个）
     * @param topN 返回的类型数量
     * @return 类型列表（包含类型和数量）
     */
    E3Result getTopNGenres(int topN);

    /**
     * 获取个性化推荐（基于用户历史）
     * @param userId 用户ID
     * @param limit 返回数量限制
     * @return 推荐的电影列表
     */
    E3Result getPersonalizedRecommendations(Integer userId, int limit);

    /**
     * 查询最近上映的电影
     * @param days 天数范围
     * @param limit 返回数量限制
     * @return 最近上映的电影列表
     */
    E3Result getRecentMovies(int days, int limit);

    /**
     * 查询热门电影（按评分人数）
     * @param minVotes 最小投票数
     * @param limit 返回数量限制
     * @return 热门电影列表
     */
    E3Result getPopularMovies(Integer minVotes, int limit);

    /**
     * 批量添加电影
     * @param movies 电影列表
     * @return 成功添加的数量
     */
    E3Result batchAddMovies(List<Movie> movies);

    /**
     * 批量更新电影信息
     * @param movies 电影列表
     * @return 成功更新的数量
     */
    E3Result batchUpdateMovies(List<Movie> movies);

    /**
     * 清除电影缓存
     * @param movieId 电影ID（null表示清除所有）
     */
    void clearMovieCache(Integer movieId);

    /**
     * 刷新电影缓存
     * @param movieId 电影ID
     */
    void refreshMovieCache(Integer movieId);

    /**
     * 获取用户浏览历史推荐
     * @param userId 用户ID
     * @param limit 返回数量限制
     * @return 推荐的电影列表
     */
    E3Result getRecommendationsByBrowseHistory(Integer userId, int limit);

    /**
     * 按国家/地区查询电影
     * @param nation 国家/地区
     * @param limit 返回数量限制
     * @return 电影列表
     */
    E3Result searchByNation(String nation, int limit);

    /**
     * 获取同类型随机推荐
     * @param movieId 基准电影ID
     * @param limit 返回数量限制
     * @return 随机推荐的电影列表
     */
    E3Result getRandomRecommendationsByGenre(Integer movieId, int limit);

    /**
     * 获取新上映电影推荐
     * @param limit 返回数量限制
     * @return 新上映电影列表
     */
    E3Result getNewReleaseRecommendations(int limit);

    /**
     * 检查电影是否存在
     * @param movieId 电影ID
     * @return 存在返回true，不存在返回false
     */
    boolean existsByMovieId(Integer movieId);

    /**
     * 获取电影详细信息（包含分类和相似度）
     * @param movieId 电影ID
     * @return 电影详细信息
     */
    E3Result getMovieDetailWithCategories(Integer movieId);

    /**
     * 批量获取电影信息
     * @param movieIds 电影ID列表
     * @return 电影列表
     */
    E3Result batchGetMovies(List<Integer> movieIds);

    /**
     * 删除电影（包括关联数据）
     * @param movieId 电影ID
     * @return 操作结果
     */
    E3Result deleteMovieWithRelations(Integer movieId);

    /**
     * 更新电影评分
     * @param movieId 电影ID
     * @param newRating 新评分
     * @return 操作结果
     */
    E3Result updateMovieRating(Integer movieId, Double newRating);

    /**
     * 获取待审核电影列表
     * @param pageNum 页码
     * @param pageSize 每页大小
     * @return 待审核电影列表
     */
    E3Result getPendingReviewMovies(int pageNum, int pageSize);

    /**
     * 审核电影
     * @param movieId 电影ID
     * @param approved 是否通过
     * @param reviewComment 审核意见
     * @return 操作结果
     */
    E3Result reviewMovie(Integer movieId, boolean approved, String reviewComment);
}
