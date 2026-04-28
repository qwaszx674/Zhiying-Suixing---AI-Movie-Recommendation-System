package com.dream.mapper;

import com.dream.po.Browse;
import com.dream.po.BrowseExample;
import com.dream.po.Selectquery;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface BrowseMapper {
    int countByExample(BrowseExample example);

    int deleteByExample(BrowseExample example);

    int deleteByPrimaryKey(Integer browseid);

    int insert(Browse record);

    int insertSelective(Browse record);

    List<Browse> selectByExample(BrowseExample example);

    Browse selectByPrimaryKey(Integer browseid);

    int updateByExampleSelective(@Param("record") Browse record, @Param("example") BrowseExample example);

    int updateByExample(@Param("record") Browse record, @Param("example") BrowseExample example);

    int updateByPrimaryKeySelective(Browse record);

    int updateByPrimaryKey(Browse record);

    /**
     * 检查用户是否喜欢某电影
     * @param userid 用户ID
     * @param movieid 电影ID
     * @return 喜好标志
     */
    int booluserunlikedmovie(@Param("userid") int userid, @Param("movieid") String movieid);

    /**
     * 插入用户收藏电影
     * @param selectquery 查询参数
     */
    void insertuserfavourtemovie(Selectquery selectquery);

    /**
     * 获取用户浏览历史
     * @param userId 用户ID
     * @param limit 数量限制
     * @return 浏览历史列表
     */
    List<Map<String, Object>> selectUserBrowseHistory(@Param("userId") Integer userId, @Param("limit") int limit);

    // ==================== 批量操作方法 ====================

    /**
     * 批量插入浏览记录
     * @param browseList 浏览记录列表
     * @return 影响的行数
     */
    @SuppressWarnings("unused")
    int batchInsert(@Param("browseList") List<Browse> browseList);

    /**
     * 批量删除浏览记录
     * @param browseIds 浏览记录ID列表
     * @return 影响的行数
     */
    @SuppressWarnings("unused")
    int batchDelete(@Param("browseIds") List<Integer> browseIds);

    /**
     * 批量更新浏览记录
     * @param browseList 浏览记录列表
     * @return 影响的行数
     */
    @SuppressWarnings("unused")
    int batchUpdate(@Param("browseList") List<Browse> browseList);

    /**
     * 同步用户浏览记录（删除旧的，插入新的）
     * @param userId 用户ID
     * @param newBrowses 新浏览记录列表
     * @return 影响的行数
     */
    @SuppressWarnings("unused")
    int syncUserBrowses(@Param("userId") Integer userId, @Param("newBrowses") List<Browse> newBrowses);

    // ==================== 用户行为分析 ====================

    /**
     * 统计用户对某部电影的浏览次数
     * @param userId 用户ID
     * @param movieId 电影ID
     * @return 浏览次数
     */
    @SuppressWarnings("unused")
    int countUserMovieBrowses(@Param("userId") Integer userId, @Param("movieId") Integer movieId);

    /**
     * 获取用户的浏览统计信息
     * @param userId 用户ID
     * @return 统计信息（总次数、去重电影数等）
     */
    @SuppressWarnings("unused")
    Map<String, Object> getUserBrowseStatistics(@Param("userId") Integer userId);

    /**
     * 获取用户的热门浏览电影
     * @param userId 用户ID
     * @param limit 返回数量
     * @return 热门电影列表
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> getUserTopBrowsedMovies(@Param("userId") Integer userId, @Param("limit") int limit);

    /**
     * 统计每日浏览趋势
     * @param days 统计天数
     * @return 每日浏览数量
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> getDailyBrowseTrend(@Param("days") Integer days);

    /**
     * 统计每小时浏览分布
     * @return 每小时浏览数量
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> getHourlyBrowseDistribution();

    /**
     * 获取活跃用户列表（按浏览次数排序）
     * @param days 统计天数
     * @param limit 返回数量
     * @return 活跃用户列表
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> getActiveUsersByBrowses(@Param("days") Integer days, @Param("limit") int limit);

    // ==================== 时间维度查询 ====================

    /**
     * 查询指定时间段内的浏览记录
     * @param startDate 开始时间
     * @param endDate 结束时间
     * @return 浏览记录列表
     */
    @SuppressWarnings("unused")
    List<Browse> selectBrowsesInPeriod(@Param("startDate") String startDate, @Param("endDate") String endDate);

    /**
     * 查询最近N天的浏览记录
     * @param days 天数范围
     * @param limit 返回数量
     * @return 浏览记录列表
     */
    @SuppressWarnings("unused")
    List<Browse> selectRecentBrowses(@Param("days") Integer days, @Param("limit") int limit);

    /**
     * 查询工作日的浏览记录
     * @return 浏览记录列表
     */
    @SuppressWarnings("unused")
    List<Browse> selectWeekdayBrowses();

    /**
     * 查询周末的浏览记录
     * @return 浏览记录列表
     */
    @SuppressWarnings("unused")
    List<Browse> selectWeekendBrowses();

    /**
     * 查询特定时间段的浏览记录（小时维度）
     * @param startHour 开始小时
     * @param endHour 结束小时
     * @return 浏览记录列表
     */
    @SuppressWarnings("unused")
    List<Browse> selectBrowsesInTimeOfDay(@Param("startHour") int startHour, @Param("endHour") int endHour);

    // ==================== 电影相关统计 ====================

    /**
     * 获取电影的浏览统计
     * @param movieId 电影ID
     * @return 统计信息
     */
    @SuppressWarnings("unused")
    Map<String, Object> getMovieBrowseStatistics(@Param("movieId") Integer movieId);

    /**
     * 获取热门浏览电影排行
     * @param days 统计天数
     * @param limit 返回数量
     * @return 热门电影列表
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> getPopularMoviesByBrowses(@Param("days") Integer days, @Param("limit") int limit);

    /**
     * 获取新上映电影的浏览情况
     * @param days 电影上映天数阈值
     * @param limit 返回数量
     * @return 新电影浏览列表
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> getNewMovieBrowses(@Param("days") Integer days, @Param("limit") int limit);

    /**
     * 统计电影的浏览转化率
     * @param movieId 电影ID
     * @return 转化率信息
     */
    @SuppressWarnings("unused")
    Map<String, Object> getMovieBrowseConversionRate(@Param("movieId") Integer movieId);

    // ==================== 推荐系统支持 ====================

    /**
     * 获取用户未浏览的电影（用于推荐）
     * @param userId 用户ID
     * @param limit 推荐数量
     * @return 推荐电影列表
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> getUnbrowsedMoviesForUser(@Param("userId") Integer userId, @Param("limit") int limit);

    /**
     * 基于浏览历史的相似用户推荐
     * @param userId 用户ID
     * @param limit 推荐数量
     * @return 推荐电影列表
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> recommendMoviesBySimilarUsers(@Param("userId") Integer userId, @Param("limit") int limit);

    /**
     * 基于浏览时间的兴趣权重计算
     * @param userId 用户ID
     * @return 兴趣权重列表
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> calculateInterestWeights(@Param("userId") Integer userId);

    // ==================== 数据清理与维护 ====================

    /**
     * 清理过期的浏览记录
     * @param days 保留天数
     * @return 清理的记录数
     */
    @SuppressWarnings("unused")
    int cleanupExpiredBrowses(@Param("days") Integer days);

    /**
     * 清理重复的浏览记录
     * @return 清理的记录数
     */
    @SuppressWarnings("unused")
    int cleanupDuplicateBrowses();

    /**
     * 修复损坏的浏览记录（引用不存在的用户或电影）
     * @return 修复的记录数
     */
    @SuppressWarnings("unused")
    int repairBrokenBrowses();

    /**
     * 验证浏览记录的完整性
     * @return 验证结果
     */
    @SuppressWarnings("unused")
    Map<String, Object> validateBrowseIntegrity();

    // ==================== 缓存优化方法 ====================

    /**
     * 预加载热门浏览数据到缓存
     * @param cacheKey 缓存键
     * @param limit 加载数量
     * @return 加载的记录数
     */
    @SuppressWarnings("unused")
    int preloadPopularBrowses(@Param("cacheKey") String cacheKey, @Param("limit") Integer limit);

    /**
     * 刷新用户浏览缓存
     * @param userId 用户ID
     * @return 是否成功
     */
    @SuppressWarnings("unused")
    boolean refreshUserBrowseCache(@Param("userId") Integer userId);

    // ==================== 导入导出方法 ====================

    /**
     * 导出浏览记录数据
     * @param format 导出格式（JSON/CSV）
     * @return 导出的数据字符串
     */
    @SuppressWarnings("unused")
    String exportBrowses(@Param("format") String format);

    /**
     * 从外部数据导入浏览记录
     * @param browsesData 浏览记录数据列表
     * @return 导入的记录数
     */
    @SuppressWarnings("unused")
    int importBrowses(@Param("browsesData") List<Map<String, Object>> browsesData);

    // ==================== 高级查询方法 ====================

    /**
     * 多条件组合查询浏览记录
     * @param userId 用户ID（可为null）
     * @param movieId 电影ID（可为null）
     * @param startDate 开始日期（可为null）
     * @param endDate 结束日期（可为null）
     * @param pageNum 页码
     * @param pageSize 每页大小
     * @return 浏览记录列表
     */
    @SuppressWarnings("unused")
    List<Browse> advancedSearch(@Param("userId") Integer userId,
                                 @Param("movieId") Integer movieId,
                                 @Param("startDate") String startDate,
                                 @Param("endDate") String endDate,
                                 @Param("pageNum") int pageNum,
                                 @Param("pageSize") int pageSize);

    /**
     * 分页查询浏览记录列表
     * @param example 查询条件对象
     * @param pageNum 页码（从1开始）
     * @param pageSize 每页大小
     * @return 浏览记录列表
     */
    @SuppressWarnings("unused")
    List<Browse> selectByExampleWithPagination(@Param("example") BrowseExample example,
                                                @Param("pageNum") int pageNum,
                                                @Param("pageSize") int pageSize);

    /**
     * 查询浏览记录及其详细信息（关联查询）
     * @param browseId 浏览记录ID
     * @return 包含详细信息的Map
     */
    @SuppressWarnings("unused")
    Map<String, Object> selectBrowseWithDetails(@Param("browseId") Integer browseId);
}