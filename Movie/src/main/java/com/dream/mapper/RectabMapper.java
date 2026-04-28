package com.dream.mapper;

import com.dream.po.Rectab;
import com.dream.po.RectabExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

/**
 * ================================================
 * 推荐表数据访问接口
 * ================================================
 * 功能：提供推荐数据的 CRUD 操作
 * 
 * @author whk
 * ================================================
 */
public interface RectabMapper {
    
    /**
     * 根据动态条件统计推荐记录数量
     * @param example 查询条件对象
     * @return 符合条件的记录总数
     */
    int countByExample(RectabExample example);

    /**
     * 根据动态条件删除推荐记录
     * @param example 查询条件对象
     * @return 删除的记录数
     */
    int deleteByExample(RectabExample example);

    /**
     * 插入推荐记录（全字段）
     * @param record 推荐记录对象
     * @return 影响的行数
     */
    int insert(Rectab record);

    /**
     * 插入推荐记录（选择性字段）
     * @param record 推荐记录对象，null 字段不插入
     * @return 影响的行数
     */
    int insertSelective(Rectab record);

    /**
     * 根据动态条件查询推荐记录列表
     * @param example 查询条件对象
     * @return 推荐记录列表
     */
    List<Rectab> selectByExample(RectabExample example);

    /**
     * 根据条件选择性更新推荐记录
     * @param record 包含新值的推荐记录对象
     * @param example 查询条件对象
     * @return 更新的记录数
     */
    int updateByExampleSelective(@Param("record") Rectab record, @Param("example") RectabExample example);

    /**
     * 根据条件全量更新推荐记录
     * @param record 包含新值的推荐记录对象
     * @param example 查询条件对象
     * @return 更新的记录数
     */
    int updateByExample(@Param("record") Rectab record, @Param("example") RectabExample example);

    /**
     * 自定义更新推荐记录
     * @param rectab 推荐记录对象
     */
    void update(Rectab rectab);

    // ==================== 用户推荐查询 ====================

    /**
     * 根据用户ID查询推荐电影列表
     * @param userId 用户ID
     * @return 推荐电影ID列表
     */
    @SuppressWarnings("unused")
    List<Rectab> selectByUserId(@Param("userId") Integer userId);

    /**
     * 查询用户的最新推荐记录
     * @param userId 用户ID
     * @param limit 返回数量限制
     * @return 推荐记录列表
     */
    @SuppressWarnings("unused")
    List<Rectab> selectLatestRecommendations(
        @Param("userId") Integer userId,
        @Param("limit") Integer limit
    );

    /**
     * 统计用户的推荐记录总数
     * @param userId 用户ID
     * @return 推荐记录数
     */
    @SuppressWarnings("unused")
    int countByUserId(@Param("userId") Integer userId);

    // ==================== 批量操作优化 ====================

    /**
     * 批量插入推荐记录
     * @param rectabs 推荐记录列表
     * @return 插入的记录数
     */
    @SuppressWarnings("unused")
    int batchInsertRecommendations(@Param("rectabs") List<Rectab> rectabs);

    /**
     * 批量删除用户的旧推荐记录
     * @param userId 用户ID
     * @return 删除的记录数
     */
    @SuppressWarnings("unused")
    int deleteOldRecommendationsByUserId(@Param("userId") Integer userId);

    /**
     * 根据用户ID和电影ID查询推荐记录
     * @param userId 用户ID
     * @param movieId 电影ID
     * @return 推荐记录
     */
    @SuppressWarnings("unused")
    Rectab selectByUserAndMovie(
        @Param("userId") Integer userId,
        @Param("movieId") Integer movieId
    );

    // ==================== 时间维度查询 ====================

    /**
     * 查询指定日期范围内的推荐记录
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 推荐记录列表
     */
    @SuppressWarnings("unused")
    List<Rectab> selectByDateRange(
        @Param("startDate") String startDate,
        @Param("endDate") String endDate
    );

    /**
     * 查询最近N天的推荐记录
     * @param days 天数
     * @return 推荐记录列表
     */
    @SuppressWarnings("unused")
    List<Rectab> selectRecentRecommendations(@Param("days") Integer days);

    /**
     * 按日期分组统计推荐数量
     * @return 日期统计结果
     */
    @SuppressWarnings("unused")
    List<java.util.Map<String, Object>> countRecommendationsByDate();

    // ==================== 相似度过滤 ====================

    /**
     * 查询高相似度推荐记录
     * @param minSimilarity 最低相似度阈值
     * @return 高相似度推荐列表
     */
    @SuppressWarnings("unused")
    List<Rectab> selectHighSimilarityRecommendations(
        @Param("minSimilarity") Double minSimilarity
    );

    /**
     * 查询指定相似度范围的推荐记录
     * @param minSimilarity 最低相似度
     * @param maxSimilarity 最高相似度
     * @return 推荐记录列表
     */
    @SuppressWarnings("unused")
    List<Rectab> selectBySimilarityRange(
        @Param("minSimilarity") Double minSimilarity,
        @Param("maxSimilarity") Double maxSimilarity
    );

    // ==================== 分页查询 ====================

    /**
     * 分页查询用户的推荐记录
     * @param userId 用户ID
     * @param offset 偏移量
     * @param limit 每页数量
     * @return 推荐记录列表
     */
    @SuppressWarnings("unused")
    List<Rectab> selectPagedUserRecommendations(
        @Param("userId") Integer userId,
        @Param("offset") Integer offset,
        @Param("limit") Integer limit
    );

    /**
     * 分页查询所有推荐记录（按相似度排序）
     * @param offset 偏移量
     * @param limit 每页数量
     * @return 推荐记录列表
     */
    @SuppressWarnings("unused")
    List<Rectab> selectPagedAllRecommendations(
        @Param("offset") Integer offset,
        @Param("limit") Integer limit
    );

    // ==================== 统计分析功能 ====================

    /**
     * 统计每个用户的推荐记录数
     * @return 用户推荐统计结果
     */
    @SuppressWarnings("unused")
    List<java.util.Map<String, Object>> countRecommendationsPerUser();

    /**
     * 获取平均相似度最高的用户TOP N
     * @param limit 返回数量
     * @return 用户相似度排行
     */
    @SuppressWarnings("unused")
    List<java.util.Map<String, Object>> selectTopUsersByAvgSimilarity(
        @Param("limit") Integer limit
    );

    /**
     * 统计推荐记录的相似度分布
     * @return 相似度分布统计
     */
    @SuppressWarnings("unused")
    List<java.util.Map<String, Object>> getSimilarityDistribution();

    // ==================== 清理和维护 ====================

    /**
     * 清理过期的推荐记录（超过指定天数）
     * @param days 保留天数
     * @return 删除的记录数
     */
    @SuppressWarnings("unused")
    int cleanExpiredRecommendations(@Param("days") Integer days);

    /**
     * 清理低相似度的推荐记录
     * @param threshold 相似度阈值
     * @return 删除的记录数
     */
    @SuppressWarnings("unused")
    int cleanLowSimilarityRecommendations(
        @Param("threshold") Double threshold
    );

    /**
     * 清空指定用户的推荐记录
     * @param userId 用户ID
     * @return 删除的记录数
     */
    @SuppressWarnings("unused")
    int clearUserRecommendations(@Param("userId") Integer userId);
}