package com.dream.mapper;

import com.dream.po.Review;
import com.dream.po.ReviewExample;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * ================================================
 * 评论数据访问接口
 * ================================================
 * 功能：提供用户评论的 CRUD 操作及统计分析
 *
 * @author whk
 *
 * @since 2026-04-14
 * ================================================
 */
public interface ReviewMapper {

    /**
     * 根据动态条件统计评论数量
     * @param example 查询条件对象
     * @return 符合条件的记录总数
     */
    int countByExample(ReviewExample example);

    /**
     * 根据动态条件删除评论
     * @param example 查询条件对象
     * @return 删除的记录数
     */
    int deleteByExample(ReviewExample example);

    /**
     * 根据主键 ID 删除评论
     * @param reviewId 评论 ID
     * @return 删除的记录数
     */
    int deleteByPrimaryKey(Integer reviewId);

    /**
     * 插入评论记录（全字段）
     * @param record 评论对象
     * @return 影响的行数
     */
    int insert(Review record);

    /**
     * 插入评论记录（选择性字段）
     * @param record 评论对象，null 字段不插入
     * @return 影响的行数
     */
    int insertSelective(Review record);

    /**
     * 根据动态条件查询评论列表
     * @param example 查询条件对象
     * @return 评论列表
     */
    List<Review> selectByExample(ReviewExample example);

    /**
     * 根据主键 ID 查询单条评论
     * @param reviewId 评论 ID
     * @return 评论对象
     */
    Review selectByPrimaryKey(Integer reviewId);

    /**
     * 根据条件选择性更新评论信息
     * @param record 包含新值的评论对象
     * @param example 查询条件对象
     * @return 更新的记录数
     */
    int updateByExampleSelective(@Param("record") Review record, @Param("example") ReviewExample example);

    /**
     * 根据条件全量更新评论信息
     * @param record 包含新值的评论对象
     * @param example 查询条件对象
     * @return 更新的记录数
     */
    int updateByExample(@Param("record") Review record, @Param("example") ReviewExample example);

    /**
     * 根据主键选择性更新评论信息
     * @param record 包含新值的评论对象
     * @return 更新的记录数
     */
    int updateByPrimaryKeySelective(Review record);

    /**
     * 根据主键全量更新评论信息
     * @param record 包含新值的评论对象
     * @return 更新的记录数
     */
    int updateByPrimaryKey(Review record);

    // ==================== 增强查询方法 ====================

    /**
     * 查询指定用户对某部电影的评论
     * @param userId 用户ID
     * @param movieId 电影ID
     * @return 评论对象，不存在则返回null
     */
    @SuppressWarnings("unused")
    Review selectByUserAndMovie(@Param("userId") Integer userId, @Param("movieId") Integer movieId);

    /**
     * 查询某部电影的所有评论（按时间倒序）
     * @param movieId 电影ID
     * @return 评论列表
     */
    @SuppressWarnings("unused")
    List<Review> selectReviewsByMovieId(@Param("movieId") Integer movieId);

    /**
     * 查询某用户的所有评论
     * @param userId 用户ID
     * @return 评论列表
     */
    @SuppressWarnings("unused")
    List<Review> selectReviewsByUserId(@Param("userId") Integer userId);

    /**
     * 分页查询某部电影的评论
     * @param movieId 电影ID
     * @param offset 偏移量
     * @param limit 每页数量
     * @return 评论列表
     */
    @SuppressWarnings("unused")
    List<Review> selectReviewsByMovieWithPage(@Param("movieId") Integer movieId,
                                              @Param("offset") Integer offset,
                                              @Param("limit") Integer limit);

    /**
     * 统计某部电影的评论总数
     * @param movieId 电影ID
     * @return 评论数量
     */
    @SuppressWarnings("unused")
    int countReviewsByMovieId(@Param("movieId") Integer movieId);

    /**
     * 计算某部电影的平均评分
     * @param movieId 电影ID
     * @return 平均评分，无评论则返回null
     */
    @SuppressWarnings("unused")
    Double calculateAverageRating(@Param("movieId") Integer movieId);

    /**
     * 获取某用户的评分历史记录
     * @param userId 用户ID
     * @param limit 限制数量
     * @return 评论列表（按时间倒序）
     */
    @SuppressWarnings("unused")
    List<Review> selectUserRatingHistory(@Param("userId") Integer userId, @Param("limit") Integer limit);

    /**
     * 批量插入评论记录
     * @param reviewList 评论列表
     * @return 插入的行数
     */
    @SuppressWarnings("unused")
    int batchInsertReviews(@Param("reviewList") List<Review> reviewList);

    /**
     * 删除某用户的所有评论
     * @param userId 用户ID
     * @return 删除的行数
     */
    @SuppressWarnings("unused")
    int deleteReviewsByUserId(@Param("userId") Integer userId);

    /**
     * 删除某电影的所有评论
     * @param movieId 电影ID
     * @return 删除的行数
     */
    @SuppressWarnings("unused")
    int deleteReviewsByMovieId(@Param("movieId") Integer movieId);

    /**
     * 查询最近提交的评论
     * @param limit 限制数量
     * @return 最新评论列表
     */
    @SuppressWarnings("unused")
    List<Review> selectRecentReviews(@Param("limit") Integer limit);

    /**
     * 查询高评分评论（>=指定分数）
     * @param minRating 最低评分
     * @param limit 限制数量
     * @return 高评分评论列表
     */
    @SuppressWarnings("unused")
    List<Review> selectHighRatingReviews(@Param("minRating") Double minRating, @Param("limit") Integer limit);

    /**
     * 统计各评分等级的评论数量
     * @return Map<评分, 数量>
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> countReviewsByRatingLevel();

    /**
     * 查询某用户在某时间段内的评论
     * @param userId 用户ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 评论列表
     */
    @SuppressWarnings("unused")
    List<Review> selectReviewsByUserAndDateRange(@Param("userId") Integer userId,
                                                 @Param("startDate") String startDate,
                                                 @Param("endDate") String endDate);

    /**
     * 更新评论评分
     * @param reviewId 评论ID
     * @param newRating 新评分
     * @return 更新的行数
     */
    @SuppressWarnings("unused")
    int updateReviewRating(@Param("reviewId") Integer reviewId, @Param("newRating") Double newRating);

    /**
     * 检查用户是否已评论过某电影
     * @param userId 用户ID
     * @param movieId 电影ID
     * @return true表示已评论
     */
    @SuppressWarnings("unused")
    boolean hasUserReviewedMovie(@Param("userId") Integer userId, @Param("movieId") Integer movieId);

    /**
     * 获取活跃评论用户列表（评论数最多的用户）
     * @param limit 限制数量
     * @return 用户ID列表
     */
    @SuppressWarnings("unused")
    List<Integer> selectActiveReviewers(@Param("limit") Integer limit);

    // ==================== StarService 所需方法 ====================

    /**
     * 获取电影的平均评分
     * @param movieId 电影ID
     * @return 平均评分
     */
    @SuppressWarnings("unused")
    Double getAverageRatingByMovieId(@Param("movieId") Integer movieId);

    /**
     * 统计电影的评分总数
     * @param movieId 电影ID
     * @return 评分数量
     */
    @SuppressWarnings("unused")
    int countByMovieId(@Param("movieId") Integer movieId);

    /**
     * 获取评分分布统计
     * @param movieId 电影ID
     * @return 评分分布列表
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> getRatingDistribution(@Param("movieId") Integer movieId);

    /**
     * 查询用户的评分历史
     * @param userId 用户ID
     * @return 评分列表
     */
    @SuppressWarnings("unused")
    List<Review> selectByUserId(@Param("userId") Integer userId);

    /**
     * 统计用户的评分数量
     * @param userId 用户ID
     * @return 评分数量
     */
    @SuppressWarnings("unused")
    int countByUserId(@Param("userId") Integer userId);

    /**
     * 删除用户评分
     * @param userId 用户ID
     * @param movieId 电影ID
     * @return 删除数量
     */
    @SuppressWarnings("unused")
    int deleteByUseridAndMovieid(@Param("userId") Integer userId, @Param("movieId") Integer movieId);

    /**
     * 查询高分评论
     * @param movieId 电影ID
     * @param limit 限制数量
     * @return 高分评论列表
     */
    @SuppressWarnings("unused")
    List<Review> selectHighRatings(@Param("movieId") Integer movieId, @Param("limit") int limit);

    /**
     * 查询低分评论
     * @param movieId 电影ID
     * @param limit 限制数量
     * @return 低分评论列表
     */
    @SuppressWarnings("unused")
    List<Review> selectLowRatings(@Param("movieId") Integer movieId, @Param("limit") int limit);

    /**
     * 查询最新评论
     * @param movieId 电影ID
     * @param limit 限制数量
     * @return 最新评论列表
     */
    @SuppressWarnings("unused")
    List<Review> selectLatestReviews(@Param("movieId") Integer movieId, @Param("limit") int limit);

    /**
     * 查询热门评论
     * @param movieId 电影ID
     * @param limit 限制数量
     * @return 热门评论列表
     */
    @SuppressWarnings("unused")
    List<Review> selectPopularReviews(@Param("movieId") Integer movieId, @Param("limit") int limit);

    /**
     * 增加点赞数
     * @param reviewId 评论ID
     * @return 更新数量
     */
    @SuppressWarnings("unused")
    int incrementLikeCount(@Param("reviewId") Integer reviewId);

    /**
     * 减少点赞数
     * @param reviewId 评论ID
     * @return 更新数量
     */
    @SuppressWarnings("unused")
    int decrementLikeCount(@Param("reviewId") Integer reviewId);

    /**
     * 获取点赞数
     * @param reviewId 评论ID
     * @return 点赞数
     */
    @SuppressWarnings("unused")
    int getLikeCount(@Param("reviewId") Integer reviewId);

    /**
     * 分页查询评论
     * @param movieId 电影ID
     * @param page 页码
     * @param pageSize 每页大小
     * @return 评论列表
     */
    @SuppressWarnings("unused")
    List<Review> selectReviewsWithPagination(@Param("movieId") Integer movieId, 
                                             @Param("page") int page, 
                                             @Param("pageSize") int pageSize);

    /**
     * 搜索评论内容
     * @param movieId 电影ID
     * @param keyword 关键词
     * @return 匹配的评论列表
     */
    @SuppressWarnings("unused")
    List<Review> searchReviews(@Param("movieId") Integer movieId, @Param("keyword") String keyword);

    /**
     * 查询优质评论
     * @param movieId 电影ID
     * @param limit 限制数量
     * @return 优质评论列表
     */
    @SuppressWarnings("unused")
    List<Review> selectQualityReviews(@Param("movieId") Integer movieId, @Param("limit") int limit);

    // ==================== 兼容旧版本方法名（StarService调用） ====================

    /**
     * 查询指定用户对某部电影的评论（兼容旧方法名）
     * @param userId 用户ID
     * @param movieId 电影ID
     * @return 评论对象
     */
    Review selectByUseridandMovieid(@Param("userId") Integer userId, @Param("movieId") Integer movieId);

    /**
     * 根据用户ID和电影ID更新评论（兼容旧方法名）
     * @param record 评论对象
     * @return 更新的行数
     */
    int updateByUseridAndMovieid(@Param("record") Review record);
}