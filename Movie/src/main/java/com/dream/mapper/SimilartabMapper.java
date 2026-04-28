package com.dream.mapper;

import com.dream.po.Similartab;
import com.dream.po.SimilartabExample;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 相似度数据访问接口
 * <p>提供电影相似度记录的 CRUD 操作、推荐查询、统计分析等功能</p>
 *
 * @author whk
 * @version 4.0
 */
public interface SimilartabMapper {

    /**
     * 根据动态条件统计相似度记录数量
     * @param example 查询条件对象
     * @return 符合条件的相似度记录总数
     */
    int countByExample(SimilartabExample example);

    /**
     * 根据动态条件删除相似度记录
     * @param example 查询条件对象
     * @return 删除的记录数
     */
    int deleteByExample(SimilartabExample example);

    /**
     * 批量删除相似度记录
     * @param similarityIds 相似度记录ID列表
     * @return 删除的记录数
     */
    int batchDelete(@Param("similarityIds") List<Integer> similarityIds);

    /**
     * 插入相似度记录（全字段）
     * @param record 相似度记录对象
     * @return 影响的行数
     */
    int insert(Similartab record);

    /**
     * 插入相似度记录（选择性字段）
     * @param record 相似度记录对象，null字段不插入
     * @return 影响的行数
     */
    int insertSelective(Similartab record);

    /**
     * 批量插入相似度记录
     * @param similarities 相似度记录列表
     * @return 影响的行数
     */
    int batchInsert(@Param("similarities") List<Similartab> similarities);

    /**
     * 根据动态条件查询相似度记录列表
     * @param example 查询条件对象
     * @return 相似度记录列表
     */
    List<Similartab> selectByExample(SimilartabExample example);

    /**
     * 分页查询相似度记录列表（基于 Example）
     * @param example 查询条件对象
     * @param pageNum 页码（从1开始）
     * @param pageSize 每页大小
     * @return 相似度记录列表
     */
    List<Similartab> selectByExampleWithPagination(@Param("example") SimilartabExample example,
                                                   @Param("pageNum") int pageNum,
                                                   @Param("pageSize") int pageSize);

    /**
     * 查询前5个相似电影
     * @param example 查询条件对象
     * @return 相似电影列表（最多5个）
     */
    List<Similartab> select5ByExample(SimilartabExample example);

    /**
     * 查询前5个相似电影（字符串格式）
     * @param example 查询条件对象
     * @return 相似电影ID字符串列表
     */
    List<String> select5ByExampleStr(SimilartabExample example);

    /**
     * 根据条件选择性更新相似度记录信息
     * @param record 包含新值的相似度记录对象
     * @param example 查询条件对象
     * @return 更新的记录数
     */
    int updateByExampleSelective(@Param("record") Similartab record, @Param("example") SimilartabExample example);

    /**
     * 根据条件全量更新相似度记录信息
     * @param record 包含新值的相似度记录对象
     * @param example 查询条件对象
     * @return 更新的记录数
     */
    int updateByExample(@Param("record") Similartab record, @Param("example") SimilartabExample example);

    /**
     * 批量更新相似度记录信息
     * @param similarities 相似度记录列表
     * @return 影响的行数
     */
    int batchUpdate(@Param("similarities") List<Similartab> similarities);

    /**
     * 按电影ID查询相似电影（按相似度降序）
     * @param movieId 基准电影ID
     * @param limit 返回数量限制
     * @return 相似电影列表
     */
    List<Similartab> selectSimilarMoviesByMovieId(@Param("movieId") Integer movieId,
                                                  @Param("limit") int limit);

    /**
     * 查询高相似度电影（相似度 >= 阈值）
     * @param minSimilarity 最小相似度阈值
     * @param limit 返回数量限制
     * @return 高相似度电影列表
     */
    List<Similartab> selectHighSimilarityMovies(@Param("minSimilarity") Double minSimilarity,
                                                @Param("limit") int limit);

    /**
     * 按相似度类型查询记录
     * @param similarityType 相似度类型（如：content_based, collaborative_filtering等）
     * @param limit 返回数量限制
     * @return 相似度记录列表
     */
    List<Similartab> selectBySimilarityType(@Param("similarityType") String similarityType,
                                            @Param("limit") int limit);

    /**
     * 查询Top N相似电影（按相似度排序）
     * @param movieId 基准电影ID
     * @param topN 返回前N条记录
     * @return Top N相似电影列表
     */
    List<Similartab> selectTopNSimilarMovies(@Param("movieId") Integer movieId,
                                             @Param("topN") int topN);

    /**
     * 统计电影的相似度记录数量
     * @param movieId 电影ID
     * @return 相似度记录数量
     */
    int countByMovieId(@Param("movieId") Integer movieId);

    /**
     * 计算电影的平均相似度
     * @param movieId 电影ID
     * @return 平均相似度值
     */
    Double getAverageSimilarityByMovieId(@Param("movieId") Integer movieId);

    /**
     * 获取指定相似度范围内的记录数
     * @param minSimilarity 最小相似度
     * @param maxSimilarity 最大相似度
     * @return 记录数量
     */
    int countBySimilarityRange(@Param("minSimilarity") Double minSimilarity,
                               @Param("maxSimilarity") Double maxSimilarity);

    /**
     * 基于相似度为用户推荐电影
     * @param userId 用户ID
     * @param limit 返回数量限制
     * @return 推荐的电影列表（包含电影信息和相似度）
     */
    List<Map<String, Object>> selectRecommendationsForUser(@Param("userId") Integer userId,
                                                           @Param("limit") int limit);

    /**
     * 基于多种相似度类型的加权推荐
     * @param userId 用户ID
     * @param similarityTypes 相似度类型列表
     * @param limit 返回数量限制
     * @return 推荐的电影列表
     */
    List<Map<String, Object>> selectWeightedRecommendations(@Param("userId") Integer userId,
                                                            @Param("similarityTypes") List<String> similarityTypes,
                                                            @Param("limit") int limit);

    /**
     * 查询最近计算的相似度记录
     * @param days 天数范围
     * @param limit 返回数量限制
     * @return 相似度记录列表
     */
    List<Similartab> selectRecentCalculations(@Param("days") int days,
                                              @Param("limit") int limit);

    /**
     * 按权重排序查询相似度记录
     * @param limit 返回数量限制
     * @return 按权重排序的相似度记录列表
     */
    List<Similartab> selectOrderByWeight(@Param("limit") int limit);

    /**
     * 查询包含特定相似度维度的记录
     * @param dimension 相似度维度（plot_similarity, actor_similarity, director_similarity, genre_similarity）
     * @param minValue 最小值
     * @param limit 返回数量限制
     * @return 相似度记录列表
     */
    List<Similartab> selectBySimilarityDimension(@Param("dimension") String dimension,
                                                 @Param("minValue") Double minValue,
                                                 @Param("limit") int limit);

    /**
     * 获取用户未观看但可能喜欢的电影推荐
     * @param userId 用户ID
     * @param limit 返回数量限制
     * @return 推荐电影列表
     */
    List<Map<String, Object>> selectUnwatchedRecommendations(@Param("userId") Integer userId,
                                                             @Param("limit") int limit);

    /**
     * 删除指定电影的相似度记录
     * @param movieId 电影ID
     * @return 删除的记录数
     */
    int deleteByMovieId(@Param("movieId") Integer movieId);

    /**
     * 删除低相似度记录（低于阈值）
     * @param threshold 相似度阈值
     * @return 删除的记录数
     */
    int deleteLowSimilarityRecords(@Param("threshold") Double threshold);

    /**
     * 删除过期的相似度记录
     * @param days 保留天数
     * @return 删除的记录数
     */
    int deleteExpiredRecords(@Param("days") int days);

    /**
     * 统计不同相似度类型的记录数
     * @return 类型统计列表
     */
    List<Map<String, Object>> countBySimilarityType();

    /**
     * 获取需要重新计算相似度的电影列表
     * @param days 天数阈值
     * @param limit 返回数量限制
     * @return 电影ID列表
     */
    List<Integer> selectMoviesNeedRecalculation(@Param("days") int days,
                                                @Param("limit") int limit);

    /**
     * 批量更新或插入相似度记录（upsert）
     * @param similarities 相似度记录列表
     * @return 影响的行数
     */
    int batchUpsert(@Param("similarities") List<Similartab> similarities);

    // ==================== 新增增强功能 ====================

    /**
     * 根据ID列表批量查询相似度记录
     * @param ids ID列表
     * @return 相似度记录列表
     */
    @SuppressWarnings("unused")
    List<Similartab> selectByIds(@Param("ids") List<Integer> ids);

    /**
     * 查询双向相似记录（itemid1=X OR itemid2=X）
     * @param movieId 电影ID
     * @param limit 返回数量限制
     * @return 相似度记录列表
     */
    @SuppressWarnings("unused")
    List<Similartab> selectBidirectionalSimilar(@Param("movieId") Integer movieId,
                                                @Param("limit") int limit);

    /**
     * 多维度综合评分查询
     * @param minPlot 最小剧情相似度
     * @param minActor 最小演员相似度
     * @param minDirector 最小导演相似度
     * @param minGenre 最小类型相似度
     * @param limit 返回数量限制
     * @return 相似度记录列表
     */
    @SuppressWarnings("unused")
    List<Similartab> selectByMultiDimensionalSimilarity(
        @Param("minPlot") Double minPlot,
        @Param("minActor") Double minActor,
        @Param("minDirector") Double minDirector,
        @Param("minGenre") Double minGenre,
        @Param("limit") int limit);

    /**
     * 按综合得分排序查询（加权综合相似度）
     * @param limit 返回数量限制
     * @return 按综合得分排序的列表
     */
    @SuppressWarnings("unused")
    List<Similartab> selectOrderByComprehensiveScore(@Param("limit") int limit);

    /**
     * 查询极高相似度记录（>= 0.9）
     * @param limit 返回数量限制
     * @return 极高相似度记录列表
     */
    @SuppressWarnings("unused")
    List<Similartab> selectVeryHighSimilarity(@Param("limit") int limit);

    /**
     * 查询中等相似度记录（0.5-0.8）
     * @param limit 返回数量限制
     * @return 中等相似度记录列表
     */
    @SuppressWarnings("unused")
    List<Similartab> selectMediumSimilarity(@Param("limit") int limit);

    /**
     * 统计今日新增相似度记录数
     * @return 今日新增记录数
     */
    @SuppressWarnings("unused")
    int countTodayNewRecords();

    /**
     * 统计本周新增相似度记录数
     * @return 本周新增记录数
     */
    @SuppressWarnings("unused")
    int countWeekNewRecords();

    /**
     * 统计本月新增相似度记录数
     * @return 本月新增记录数
     */
    @SuppressWarnings("unused")
    int countMonthNewRecords();

    /**
     * 获取相似度分布统计
     * @return 分布统计（高、中、低相似度数量）
     */
    @SuppressWarnings("unused")
    Map<String, Object> getSimilarityDistribution();

    /**
     * 查询用户的个性化推荐（基于历史偏好）
     * @param userId 用户ID
     * @param limit 返回数量限制
     * @return 个性化推荐列表
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> selectPersonalizedRecommendations(@Param("userId") Integer userId,
                                                                @Param("limit") int limit);

    /**
     * 批量清理无效相似度记录
     * @param threshold 相似度阈值
     * @param days 过期天数
     * @return 删除的记录数
     */
    @SuppressWarnings("unused")
    int cleanInvalidRecords(@Param("threshold") Double threshold, @Param("days") int days);

    /**
     * 导出相似度数据（用于离线分析）
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 导出数据列表
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> exportSimilarityData(@Param("startDate") java.util.Date startDate,
                                                    @Param("endDate") java.util.Date endDate);

    /**
     * 检查两个电影之间是否存在相似度记录
     * @param movieId1 电影ID1
     * @param movieId2 电影ID2
     * @return 记录数（0表示不存在）
     */
    @SuppressWarnings("unused")
    int existsSimilarity(@Param("movieId1") Integer movieId1, @Param("movieId2") Integer movieId2);

    /**
     * 获取两个电影的相似度值
     * @param movieId1 电影ID1
     * @param movieId2 电影ID2
     * @return 相似度值（null表示不存在）
     */
    @SuppressWarnings("unused")
    Double getSimilarityValue(@Param("movieId1") Integer movieId1, @Param("movieId2") Integer movieId2);

    /**
     * 更新单个字段的值
     * @param id 记录ID
     * @param fieldName 字段名
     * @param fieldValue 字段值
     * @return 更新的记录数
     */
    @SuppressWarnings("unused")
    int updateSingleField(@Param("id") Integer id,
                          @Param("fieldName") String fieldName,
                          @Param("fieldValue") Object fieldValue);

    /**
     * 按相似度类型统计平均相似度
     * @return 类型和平均相似度映射
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> getAverageSimilarityByType();

    /**
     * 查询需要优化的记录（相似度异常）
     * @param limit 返回数量限制
     * @return 需要优化的记录列表
     */
    @SuppressWarnings("unused")
    List<Similartab> selectRecordsNeedOptimization(@Param("limit") int limit);
}
