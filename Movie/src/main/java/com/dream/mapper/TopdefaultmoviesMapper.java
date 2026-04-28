package com.dream.mapper;

import com.dream.po.Movie;
import com.dream.po.Topdefaultmovies;
import com.dream.po.TopdefaultmoviesExample;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 默认热门电影数据访问接口
 * <p>提供默认热门电影表的 CRUD 操作、排名管理、刷新等功能</p>
 *
 * @author whk
 * @version 3.0
 */
public interface TopdefaultmoviesMapper {

    /**
     * 根据动态条件统计默认热门电影数量
     * @param example 查询条件对象
     * @return 符合条件的默认热门电影总数
     */
    int countByExample(TopdefaultmoviesExample example);

    /**
     * 根据动态条件删除默认热门电影记录
     * @param example 查询条件对象
     * @return 删除的记录数
     */
    int deleteByExample(TopdefaultmoviesExample example);

    /**
     * 根据主键ID删除默认热门电影
     * @param id 记录ID
     * @return 删除的记录数
     */
    int deleteByPrimaryKey(Integer id);

    /**
     * 批量删除默认热门电影记录
     * @param ids 记录ID列表
     * @return 删除的记录数
     */
    @SuppressWarnings("unused")
    int batchDelete(@Param("ids") List<Integer> ids);

    /**
     * 插入默认热门电影记录（全字段）
     * @param record 默认热门电影对象
     * @return 影响的行数
     */
    int insert(Topdefaultmovies record);

    /**
     * 插入默认热门电影记录（选择性字段）
     * @param record 默认热门电影对象，null字段不插入
     * @return 影响的行数
     */
    int insertSelective(Topdefaultmovies record);

    /**
     * 批量插入默认热门电影记录
     * @param movies 默认热门电影列表
     * @return 影响的行数
     */
    @SuppressWarnings("unused")
    int batchInsert(@Param("movies") List<Topdefaultmovies> movies);

    /**
     * 根据动态条件查询默认热门电影列表
     * @param example 查询条件对象
     * @return 默认热门电影列表
     */
    List<Topdefaultmovies> selectByExample(TopdefaultmoviesExample example);

    /**
     * 分页查询默认热门电影列表（基于 Example）
     * @param example 查询条件对象
     * @param pageNum 页码（从1开始）
     * @param pageSize 每页大小
     * @return 默认热门电影列表
     */
    @SuppressWarnings("unused")
    List<Topdefaultmovies> selectByExampleWithPagination(@Param("example") TopdefaultmoviesExample example,
                                                         @Param("pageNum") int pageNum,
                                                         @Param("pageSize") int pageSize);

    /**
     * 根据主键ID查询单个默认热门电影详情
     * @param id 记录ID
     * @return 默认热门电影对象
     */
    Topdefaultmovies selectByPrimaryKey(Integer id);

    /**
     * 根据条件选择性更新默认热门电影信息
     * @param record 包含新值的默认热门电影对象
     * @param example 查询条件对象
     * @return 更新的记录数
     */
    int updateByExampleSelective(@Param("record") Topdefaultmovies record, @Param("example") TopdefaultmoviesExample example);

    /**
     * 根据条件全量更新默认热门电影信息
     * @param record 包含新值的默认热门电影对象
     * @param example 查询条件对象
     * @return 更新的记录数
     */
    int updateByExample(@Param("record") Topdefaultmovies record, @Param("example") TopdefaultmoviesExample example);

    /**
     * 根据主键选择性更新默认热门电影信息
     * @param record 包含新值的默认热门电影对象
     * @return 更新的记录数
     */
    int updateByPrimaryKeySelective(Topdefaultmovies record);

    /**
     * 根据主键全量更新默认热门电影信息
     * @param record 包含新值的默认热门电影对象
     * @return 更新的记录数
     */
    int updateByPrimaryKey(Topdefaultmovies record);

    /**
     * 批量更新默认热门电影信息
     * @param movies 默认热门电影列表
     * @return 影响的行数
     */
    @SuppressWarnings("unused")
    int batchUpdate(@Param("movies") List<Topdefaultmovies> movies);

    /**
     * 查询注册时显示的默认热门电影
     * @return 默认热门电影列表（包含完整电影信息）
     */
    List<Movie> selectRegDefaultMovie();

    /**
     * 查询Top N默认热门电影
     * @param topN 返回前N条记录
     * @return 默认热门电影列表
     */
    @SuppressWarnings("unused")
    List<Topdefaultmovies> selectTopNDefaultMovies(@Param("topN") int topN);

    /**
     * 按排名排序查询默认热门电影
     * @param limit 返回数量限制
     * @return 按排名排序的默认热门电影列表
     */
    @SuppressWarnings("unused")
    List<Topdefaultmovies> selectOrderByRanking(@Param("limit") int limit);

    /**
     * 根据电影ID查询默认热门电影记录
     * @param movieId 电影ID
     * @return 默认热门电影对象
     */
    @SuppressWarnings("unused")
    Topdefaultmovies selectByMovieId(@Param("movieId") Integer movieId);

    /**
     * 统计默认热门电影总数
     * @return 总数
     */
    @SuppressWarnings("unused")
    int countAllDefaultMovies();

    /**
     * 刷新默认热门电影列表（基于评分和热度重新计算）
     * @param topN 保留的电影数量
     * @return 更新的记录数
     */
    @SuppressWarnings("unused")
    int refreshDefaultMovies(@Param("topN") int topN);

    /**
     * 根据电影ID删除默认热门电影
     * @param movieId 电影ID
     * @return 删除的记录数
     */
    @SuppressWarnings("unused")
    int deleteByMovieId(@Param("movieId") Integer movieId);

    /**
     * 清空所有默认热门电影记录
     * @return 删除的记录数
     */
    @SuppressWarnings("unused")
    int clearAllDefaultMovies();

    /**
     * 检查电影是否在默认热门列表中
     * @param movieId 电影ID
     * @return 存在返回1，不存在返回0
     */
    @SuppressWarnings("unused")
    int existsByMovieId(@Param("movieId") Integer movieId);

    /**
     * 按电影名称模糊搜索默认热门电影
     * @param keyword 关键词
     * @param limit 返回数量限制
     * @return 匹配的默认热门电影列表
     */
    @SuppressWarnings("unused")
    List<Topdefaultmovies> searchByName(@Param("keyword") String keyword, @Param("limit") int limit);

    // ==================== 增强查询方法 ====================

    /**
     * 分页查询热门电影（带总记录数）
     * @param example 查询条件对象
     * @param pageNum 页码（从1开始）
     * @param pageSize 每页大小
     * @return 包含数据和总数的Map {list: 数据列表, total: 总数}
     */
    @SuppressWarnings("unused")
    Map<String, Object> selectWithPageInfo(@Param("example") TopdefaultmoviesExample example,
                                           @Param("pageNum") int pageNum,
                                           @Param("pageSize") int pageSize);

    /**
     * 根据多个电影ID批量查询
     * @param movieIds 电影ID列表
     * @return 热门电影列表
     */
    @SuppressWarnings("unused")
    List<Topdefaultmovies> selectByMovieIds(@Param("movieIds") List<Integer> movieIds);

    /**
     * 查询指定排名范围内的热门电影
     * @param startRank 起始排名
     * @param endRank 结束排名
     * @return 热门电影列表
     */
    @SuppressWarnings("unused")
    List<Topdefaultmovies> selectByRankRange(@Param("startRank") Integer startRank,
                                              @Param("endRank") Integer endRank);

    /**
     * 查询最近添加到热门列表的电影
     * @param days 天数（查询最近N天）
     * @param limit 返回数量限制
     * @return 热门电影列表
     */
    @SuppressWarnings("unused")
    List<Topdefaultmovies> selectRecentlyAdded(@Param("days") Integer days,
                                                @Param("limit") Integer limit);

    /**
     * 按分类查询热门电影
     * @param categoryId 分类ID
     * @param limit 返回数量限制
     * @return 热门电影列表
     */
    @SuppressWarnings("unused")
    List<Topdefaultmovies> selectByCategory(@Param("categoryId") Integer categoryId,
                                             @Param("limit") Integer limit);

    /**
     * 查询评分高于指定值的热门电影
     * @param minRating 最低评分
     * @param limit 返回数量限制
     * @return 热门电影列表
     */
    @SuppressWarnings("unused")
    List<Topdefaultmovies> selectHighRatedMovies(@Param("minRating") Double minRating,
                                                  @Param("limit") Integer limit);

    /**
     * 查询特定年份的热门电影
     * @param year 年份
     * @param limit 返回数量限制
     * @return 热门电影列表
     */
    @SuppressWarnings("unused")
    List<Topdefaultmovies> selectByYear(@Param("year") Integer year,
                                         @Param("limit") Integer limit);

    // ==================== 统计分析方法 ====================

    /**
     * 统计各分类的热门电影数量
     * @return Map<分类ID, 数量>
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> countMoviesByCategory();

    /**
     * 统计热门电影的平均评分
     * @return 平均评分
     */
    @SuppressWarnings("unused")
    Double calculateAverageRating();

    /**
     * 统计热门电影的评分分布
     * @return Map<评分区间, 数量>，如 {"9-10": 50, "8-9": 30}
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> getRatingDistribution();

    /**
     * 统计热门电影的年度分布
     * @return Map<年份, 数量>
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> getYearDistribution();

    /**
     * 获取最热门的TOP N电影（综合评分和热度）
     * @param topN 返回前N条
     * @return 热门电影列表（含综合得分）
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> getHottestMovies(@Param("topN") Integer topN);

    /**
     * 统计指定时间范围内新增的热门电影数量
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 数量
     */
    @SuppressWarnings("unused")
    int countNewMoviesInPeriod(@Param("startDate") String startDate,
                                @Param("endDate") String endDate);

    // ==================== 批量操作方法 ====================

    /**
     * 批量更新热门电影排名
     * @param movieRanks Map<电影ID, 新排名>
     * @return 更新的记录数
     */
    @SuppressWarnings("unused")
    int batchUpdateRanks(@Param("movieRanks") Map<Integer, Integer> movieRanks);

    /**
     * 批量删除指定排名范围的电影
     * @param startRank 起始排名
     * @param endRank 结束排名
     * @return 删除的记录数
     */
    @SuppressWarnings("unused")
    int batchDeleteByRankRange(@Param("startRank") Integer startRank,
                                @Param("endRank") Integer endRank);

    /**
     * 同步热门电影列表（删除旧的，插入新的）
     * @param newMovies 新的热门电影列表
     * @return 影响的行数
     */
    @SuppressWarnings("unused")
    int syncHotMovies(@Param("newMovies") List<Topdefaultmovies> newMovies);

    // ==================== 缓存相关方法 ====================

    /**
     * 获取最后更新时间
     * @return 最后更新时间戳
     */
    @SuppressWarnings("unused")
    String getLastUpdateTime();

    /**
     * 标记热门电影列表为已过期
     * @return 更新的记录数
     */
    @SuppressWarnings("unused")
    int markAsExpired();

    // ==================== 推荐相关方法 ====================

    /**
     * 为用户推荐热门电影（排除用户已评分的电影）
     * @param userId 用户ID
     * @param limit 推荐数量
     * @return 推荐的热门电影列表
     */
    @SuppressWarnings("unused")
    List<Topdefaultmovies> recommendForUser(@Param("userId") Integer userId,
                                             @Param("limit") Integer limit);

    /**
     * 根据用户历史偏好推荐热门电影
     * @param userId 用户ID
     * @param limit 推荐数量
     * @return 个性化推荐的热门电影列表
     */
    @SuppressWarnings("unused")
    List<Topdefaultmovies> recommendBasedOnUserPreference(@Param("userId") Integer userId,
                                                           @Param("limit") Integer limit);

    /**
     * 查询与指定电影相似的热门电影
     * @param movieId 电影ID
     * @param limit 返回数量
     * @return 相似热门电影列表
     */
    @SuppressWarnings("unused")
    List<Topdefaultmovies> selectSimilarHotMovies(@Param("movieId") Integer movieId,
                                                   @Param("limit") Integer limit);

    // ==================== 导入导出方法 ====================

    /**
     * 导出热门电影数据（用于备份或分析）
     * @param format 导出格式（JSON/CSV）
     * @return 导出的数据字符串
     */
    @SuppressWarnings("unused")
    String exportHotMovies(@Param("format") String format);

    /**
     * 从外部数据源导入热门电影
     * @param moviesData 电影数据列表
     * @return 导入的记录数
     */
    @SuppressWarnings("unused")
    int importHotMovies(@Param("moviesData") List<Map<String, Object>> moviesData);

    // ==================== 性能优化方法 ====================

    /**
     * 预加载热门电影到缓存
     * @param cacheKey 缓存键
     * @param limit 加载数量
     * @return 加载的记录数
     */
    @SuppressWarnings("unused")
    int preloadToCache(@Param("cacheKey") String cacheKey,
                       @Param("limit") Integer limit);

    /**
     * 清理无效的热门电影记录（如电影已被删除）
     * @return 清理的记录数
     */
    @SuppressWarnings("unused")
    int cleanupInvalidRecords();

    /**
     * 重建热门电影索引
     * @return 是否成功
     */
    @SuppressWarnings("unused")
    boolean rebuildIndex();
}
