package com.dream.mapper;

import com.dream.po.Movie;
import com.dream.po.MovieExample;
import java.util.List;

import com.dream.po.Query;
import com.dream.po.Selectquery;
import org.apache.ibatis.annotations.Param;

/**
 * ================================================
 * 电影数据访问接口
 * ================================================
 * 功能：提供电影表的 CRUD 操作及复杂查询
 *
 * @author whk
 * ================================================
 */
public interface MovieMapper {

    /**
     * 根据动态条件统计电影数量
     * @param example 查询条件对象
     * @return 符合条件的记录总数
     */
    int countByExample(MovieExample example);

    /**
     * 根据动态条件删除电影
     * @param example 查询条件对象
     * @return 删除的记录数
     */
    int deleteByExample(MovieExample example);

    /**
     * 根据主键 ID 删除电影
     * @param movieId 电影 ID
     * @return 删除的记录数
     */
    int deleteByPrimaryKey(Integer movieId);

    /**
     * 插入电影记录（全字段）
     * @param record 电影对象
     * @return 影响的行数
     */
    int insert(Movie record);

    /**
     * 插入电影记录（选择性字段）
     * @param record 电影对象，null 字段不插入
     * @return 影响的行数
     */
    int insertSelective(Movie record);

    /**
     * 根据动态条件查询电影列表
     * @param example 查询条件对象
     * @return 电影列表
     */
    List<Movie> selectByExample(MovieExample example);

    /**
     * 根据主键 ID 查询单个电影
     * @param movieId 电影 ID
     * @return 电影对象
     */
    Movie selectByPrimaryKey(Integer movieId);

    /**
     * 根据条件选择性更新电影信息
     * @param record 包含新值的电影对象
     * @param example 查询条件对象
     * @return 更新的记录数
     */
    int updateByExampleSelective(@Param("record") Movie record, @Param("example") MovieExample example);

    /**
     * 根据条件全量更新电影信息
     * @param record 包含新值的电影对象
     * @param example 查询条件对象
     * @return 更新的记录数
     */
    int updateByExample(@Param("record") Movie record, @Param("example") MovieExample example);

    /**
     * 根据主键选择性更新电影信息
     * @param record 包含新值的电影对象
     * @return 更新的记录数
     */
    int updateByPrimaryKeySelective(Movie record);

    /**
     * 根据主键全量更新电影信息
     * @param updatedMovie 包含新值的电影对象
     * @return 更新的记录数
     */
    int updateByPrimaryKey(Movie updatedMovie);

    /**
     * 查询默认热门电影（TOP N）
     * @param maxCount 返回的最大数量
     * @return 热门电影列表
     */
    List<Movie> SelectTopDefaultMovie(int maxCount);

    /**
     * 按分类和排序条件查询电影
     * @param queryParam 查询参数对象
     * @return 电影列表
     */
    List<Movie> selectBycategory(Selectquery queryParam);

    /**
     * 模糊搜索电影名称
     * @param movieNameKeyword 电影名称关键词
     * @return 匹配的电影列表
     */
    List<Movie> selectByNameLike(String movieNameKeyword);

    /**
     * 自定义查询：获取电影列表（分页 + 条件）
     * @param movieQuery 查询条件对象
     * @return 电影列表
     */
    List<Movie> selectMovieList(Movie movieQuery);

    /**
     * 自定义查询：统计电影数量
     * @param movieQuery 查询条件对象
     * @return 电影总数
     */
    Integer selectMovieListCount(Movie movieQuery);

    /**
     * 更新电影信息（部分字段）
     * @param movieObject 电影对象
     */
    void updateMovie(Movie movieObject);

    /**
     * 分页查询：统计电影总数
     * @param searchQuery 查询条件对象
     * @return 总记录数
     */
    public Integer movieCount(Query searchQuery);

    /**
     * 分页查询：获取电影结果集
     * @param searchQuery 查询条件对象
     * @return 电影列表
     */
    public List<Movie> selectMovieListByQuery(Query searchQuery);

    // ==================== 批量操作优化 ====================

    /**
     * 批量插入电影记录
     * @param movies 电影列表
     * @return 插入的记录数
     */
    @SuppressWarnings("unused")
    int batchInsertMovies(@Param("movies") List<Movie> movies);

    /**
     * 批量更新电影信息
     * @param movies 电影列表
     * @return 更新的记录数
     */
    @SuppressWarnings("unused")
    int batchUpdateMovies(@Param("movies") List<Movie> movies);

    /**
     * 根据ID列表批量查询电影
     * @param movieIds 电影ID列表
     * @return 电影列表
     */
    @SuppressWarnings("unused")
    List<Movie> selectByMovieIds(@Param("movieIds") List<Integer> movieIds);

    /**
     * 根据ID列表批量删除电影
     * @param movieIds 电影ID列表
     * @return 删除的记录数
     */
    @SuppressWarnings("unused")
    int deleteByMovieIds(@Param("movieIds") List<Integer> movieIds);

    // ==================== 高级搜索功能 ====================

    /**
     * 多关键词搜索电影（支持标题和描述）
     * @param keywords 关键词列表
     * @return 匹配的电影列表
     */
    @SuppressWarnings("unused")
    List<Movie> searchByKeywords(@Param("keywords") List<String> keywords);

    /**
     * 按导演和演员联合搜索
     * @param director 导演名
     * @param actor 演员名
     * @return 电影列表
     */
    @SuppressWarnings("unused")
    List<Movie> searchByDirectorAndActor(
            @Param("director") String director,
            @Param("actor") String actor
    );

    /**
     * 按评分范围查询高质量电影
     * @param minRating 最低评分
     * @param maxRating 最高评分
     * @param minVotes 最少投票数
     * @return 高质量电影列表
     */
    @SuppressWarnings("unused")
    List<Movie> selectHighQualityMovies(
            @Param("minRating") Double minRating,
            @Param("maxRating") Double maxRating,
            @Param("minVotes") Integer minVotes
    );

    /**
     * 按年份范围查询电影
     * @param startYear 起始年份
     * @param endYear 结束年份
     * @return 电影列表
     */
    @SuppressWarnings("unused")
    List<Movie> selectMoviesByYearRange(
            @Param("startYear") Integer startYear,
            @Param("endYear") Integer endYear
    );

    // ==================== 推荐系统支持 ====================

    /**
     * 查询相似类型的电影
     * @param categoryId 分类ID
     * @param excludeMovieId 排除的电影ID（当前观看的电影）
     * @param limit 返回数量限制
     * @return 相似电影列表
     */
    @SuppressWarnings("unused")
    List<Movie> selectSimilarMovies(
            @Param("categoryId") Integer categoryId,
            @Param("excludeMovieId") Integer excludeMovieId,
            @Param("limit") Integer limit
    );

    /**
     * 同导演的其他电影
     * @param director 导演名
     * @param excludeMovieId 排除的电影ID
     * @return 同导演电影列表
     */
    @SuppressWarnings("unused")
    List<Movie> selectMoviesBySameDirector(
            @Param("director") String director,
            @Param("excludeMovieId") Integer excludeMovieId
    );

    /**
     * 热门推荐（高评分 + 高热度）
     * @param limit 返回数量
     * @return 热门推荐列表
     */
    @SuppressWarnings("unused")
    List<Movie> selectHotRecommendations(@Param("limit") Integer limit);

    // ==================== 统计分析功能 ====================

    /**
     * 按分类统计电影数量
     * @return 分类统计结果（需要对应的 ResultMap）
     */
    @SuppressWarnings("unused")
    List<java.util.Map<String, Object>> countMoviesByCategory();

    /**
     * 按年份统计电影数量
     * @return 年份统计结果
     */
    @SuppressWarnings("unused")
    List<java.util.Map<String, Object>> countMoviesByYear();

    /**
     * 获取平均评分最高的电影TOP N
     * @param limit 返回数量
     * @return 高分电影列表
     */
    @SuppressWarnings("unused")
    List<Movie> selectTopRatedMovies(@Param("limit") Integer limit);

    /**
     * 查询某演员出演的电影数量
     * @param actorName 演员名
     * @return 电影数量
     */
    @SuppressWarnings("unused")
    Integer countMoviesByActor(@Param("actorName") String actorName);

    // ==================== 时间维度查询 ====================

    /**
     * 查询最近N年内的电影
     * @param years 年份范围（如5表示最近5年）
     * @return 电影列表
     */
    @SuppressWarnings("unused")
    List<Movie> selectRecentMovies(@Param("years") Integer years);

    /**
     * 按发布时间倒序查询最新电影
     * @param limit 返回数量
     * @return 最新电影列表
     */
    @SuppressWarnings("unused")
    List<Movie> selectNewestMovies(@Param("limit") Integer limit);

    // ==================== 复合条件查询 ====================

    /**
     * 综合筛选：分类 + 评分 + 年份 + 分页
     * @param categoryId 分类ID（可选）
     * @param minRating 最低评分（可选）
     * @param startYear 起始年份（可选）
     * @param endYear 结束年份（可选）
     * @param offset 偏移量
     * @param limit 每页数量
     * @return 筛选后的电影列表
     */
    @SuppressWarnings("unused")
    List<Movie> selectByMultipleCriteria(
            @Param("categoryId") Integer categoryId,
            @Param("minRating") Double minRating,
            @Param("startYear") Integer startYear,
            @Param("endYear") Integer endYear,
            @Param("offset") Integer offset,
            @Param("limit") Integer limit
    );

    /**
     * 排除已浏览电影后推荐
     * @param browsedMovieIds 已浏览的电影ID列表
     * @param limit 推荐数量
     * @return 推荐电影列表
     */
    @SuppressWarnings("unused")
    List<Movie> selectExcludingBrowsed(
            @Param("browsedMovieIds") List<Integer> browsedMovieIds,
            @Param("limit") Integer limit
    );


}