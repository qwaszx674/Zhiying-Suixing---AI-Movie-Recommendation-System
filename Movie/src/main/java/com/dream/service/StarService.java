package com.dream.service;

import com.dream.common.E3Result;
import com.dream.po.Review;

import java.util.List;
import java.util.Map;

/**
 * 电影评分服务接口
 * <p>处理用户对电影的评分和评价功能</p>
 * 
 * @author whk
 * @version 3.0
 */
public interface StarService {
    
    /**
     * 提交电影评分
     * <p>保存或更新用户的电影评分记录</p>
     * 
     * @param userReview 用户评分对象
     */
    void setStar(Review userReview);
    
    /**
     * 查询用户对特定电影的评分
     * <p>用于用户查看自己的历史评分</p>
     * 
     * @param userId 用户ID
     * @param targetMovieId 电影ID
     * @return 评分详情
     */
    E3Result SortReviewByUseridandMovieid(Integer userId, Integer targetMovieId);

    // ==================== 新增增强功能 ====================

    /**
     * 获取电影的平均评分
     * @param movieId 电影ID
     * @return 平均评分值
     */
    @SuppressWarnings("unused")
    Double getAverageRating(Integer movieId);

    /**
     * 获取电影的评分总数
     * @param movieId 电影ID
     * @return 评分数量
     */
    @SuppressWarnings("unused")
    int getRatingCount(Integer movieId);

    /**
     * 获取电影的评分分布统计
     * @param movieId 电影ID
     * @return 评分分布（1-5星各有多少）
     */
    @SuppressWarnings("unused")
    Map<String, Object> getRatingDistribution(Integer movieId);

    /**
     * 获取用户的评分历史记录
     * @param userId 用户ID
     * @return 评分历史列表
     */
    @SuppressWarnings("unused")
    List<Review> getUserRatingHistory(Integer userId);

    /**
     * 获取用户评分过的电影数量
     * @param userId 用户ID
     * @return 评分电影数量
     */
    @SuppressWarnings("unused")
    int getUserRatedMovieCount(Integer userId);

    /**
     * 删除用户的评分记录
     * @param userId 用户ID
     * @param movieId 电影ID
     * @return 操作结果
     */
    @SuppressWarnings("unused")
    E3Result deleteRating(Integer userId, Integer movieId);

    /**
     * 更新评分内容
     * @param userId 用户ID
     * @param movieId 电影ID
     * @param newContent 新评论内容
     * @return 操作结果
     */
    @SuppressWarnings("unused")
    E3Result updateRatingContent(Integer userId, Integer movieId, String newContent);

    /**
     * 更新评分星级
     * @param userId 用户ID
     * @param movieId 电影ID
     * @param newStar 新评分
     * @return 操作结果
     */
    @SuppressWarnings("unused")
    E3Result updateRatingStar(Integer userId, Integer movieId, Double newStar);

    /**
     * 检查用户是否已评分
     * @param userId 用户ID
     * @param movieId 电影ID
     * @return true表示已评分
     */
    @SuppressWarnings("unused")
    boolean hasUserRated(Integer userId, Integer movieId);

    /**
     * 获取电影的高分评论列表（>= 4星）
     * @param movieId 电影ID
     * @param limit 返回数量限制
     * @return 高分评论列表
     */
    @SuppressWarnings("unused")
    List<Review> getHighRatings(Integer movieId, int limit);

    /**
     * 获取电影的低分评论列表（<= 2星）
     * @param movieId 电影ID
     * @param limit 返回数量限制
     * @return 低分评论列表
     */
    @SuppressWarnings("unused")
    List<Review> getLowRatings(Integer movieId, int limit);

    /**
     * 获取最新评论列表
     * @param movieId 电影ID
     * @param limit 返回数量限制
     * @return 最新评论列表
     */
    @SuppressWarnings("unused")
    List<Review> getLatestReviews(Integer movieId, int limit);

    /**
     * 获取热门评论列表（按点赞数或长度排序）
     * @param movieId 电影ID
     * @param limit 返回数量限制
     * @return 热门评论列表
     */
    @SuppressWarnings("unused")
    List<Review> getPopularReviews(Integer movieId, int limit);

    /**
     * 批量获取多个电影的平均评分
     * @param movieIds 电影ID列表
     * @return 电影ID和平均评分的映射
     */
    @SuppressWarnings("unused")
    Map<Integer, Double> batchGetAverageRatings(List<Integer> movieIds);

    /**
     * 获取用户的评分统计信息
     * @param userId 用户ID
     * @return 统计信息（总评分数、平均分等）
     */
    @SuppressWarnings("unused")
    Map<String, Object> getUserRatingStatistics(Integer userId);

    /**
     * 获取电影的详细评分报告
     * @param movieId 电影ID
     * @return 评分报告（平均分、总数、分布等）
     */
    @SuppressWarnings("unused")
    Map<String, Object> getMovieRatingReport(Integer movieId);

    /**
     * 点赞评论
     * @param reviewId 评论ID
     * @return 操作结果
     */
    @SuppressWarnings("unused")
    E3Result likeReview(Integer reviewId);

    /**
     * 取消点赞评论
     * @param reviewId 评论ID
     * @return 操作结果
     */
    @SuppressWarnings("unused")
    E3Result unlikeReview(Integer reviewId);

    /**
     * 获取评论的点赞数
     * @param reviewId 评论ID
     * @return 点赞数
     */
    @SuppressWarnings("unused")
    int getReviewLikeCount(Integer reviewId);

    /**
     * 分页查询电影的评论列表
     * @param movieId 电影ID
     * @param page 页码
     * @param pageSize 每页大小
     * @return 评论列表
     */
    @SuppressWarnings("unused")
    List<Review> getReviewsWithPagination(Integer movieId, int page, int pageSize);

    /**
     * 搜索评论内容（关键词匹配）
     * @param movieId 电影ID
     * @param keyword 关键词
     * @return 匹配的评论列表
     */
    @SuppressWarnings("unused")
    List<Review> searchReviews(Integer movieId, String keyword);

    /**
     * 获取优质评论（长评且高评分）
     * @param movieId 电影ID
     * @param limit 返回数量限制
     * @return 优质评论列表
     */
    @SuppressWarnings("unused")
    List<Review> getQualityReviews(Integer movieId, int limit);

    /**
     * 批量删除用户的评分记录
     * @param userId 用户ID
     * @param movieIds 电影ID列表
     * @return 操作结果
     */
    @SuppressWarnings("unused")
    E3Result batchDeleteRatings(Integer userId, List<Integer> movieIds);
}
