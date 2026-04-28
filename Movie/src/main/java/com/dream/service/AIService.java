package com.dream.service;

import com.dream.po.Movie;

import java.util.List;

/**
 * AI智能推荐服务接口
 * <p>调用外部AI推荐引擎获取个性化电影推荐</p>
 *
 * @author whk
 * @version 4.0
 */
public interface AIService {

    /**
     * 基于用户ID获取AI推荐电影
     * <p>调用Python AI服务获取协同过滤推荐结果</p>
     *
     * @param userId 用户唯一标识
     * @return AI推荐的电影列表
     */
    List<Movie> getRecommendationsByUserId(Integer userId);

    /**
     * 基于用户ID和指定模型获取AI推荐电影
     * <p>调用Python AI服务获取推荐结果，支持不同模型</p>
     *
     * @param userId 用户唯一标识
     * @param model 推荐模型，可选值: cosine, doubao, deepseek
     * @return AI推荐的电影列表
     */
    List<Movie> getRecommendationsByUserId(Integer userId, String model);

    /**
     * 获取热门电影推荐（适用于新用户冷启动）
     * <p>根据评分人数和评分综合计算热度分数</p>
     *
     * @param targetUserId 目标用户ID
     * @param limit 推荐数量限制，默认10
     * @return 热门电影推荐列表
     */
    List<Movie> getPopularRecommendations(Integer targetUserId, Integer limit);

    /**
     * 过滤已评分电影的推荐列表
     * <p>从推荐结果中移除用户已经评分过的电影</p>
     *
     * @param targetUserId 目标用户ID
     * @param excludeRated 是否排除已评分电影
     * @return 过滤后的推荐列表
     */
    List<Movie> getFilteredRecommendations(Integer targetUserId, Boolean excludeRated);

    /**
     * 基于多样性的推荐增强
     * <p>通过类型分布优化，提升推荐结果的多样性</p>
     *
     * @param recommendations 原始推荐列表
     * @param diversityWeight 多样性权重 (0.0-1.0)
     * @return 多样化推荐列表
     */
    List<Movie> enhanceRecommendationDiversity(List<Movie> recommendations, Double diversityWeight);

    /**
     * 基于时间衰减的推荐算法
     * <p>结合用户近期偏好，给予近期高评分电影更多权重</p>
     *
     * @param targetUserId 目标用户ID
     * @param daysBack 回溯天数，默认30天
     * @return 时间加权推荐列表
     */
    List<Movie> getTimeDecayRecommendations(Integer targetUserId, Integer daysBack);
}
