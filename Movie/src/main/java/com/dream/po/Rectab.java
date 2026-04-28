package com.dream.po;

import java.util.Date;

/**
 * 推荐记录表实体类（增强版）
 * <p>存储用户ID与对应的推荐电影ID列表，用于个性化推荐，支持推荐来源、用户反馈等元数据</p>
 *
 * @author whk
 * @version 4.0
 */
public class Rectab {

    /** 用户唯一标识 */
    private Integer userId;

    /** 推荐电影ID集合（逗号分隔的字符串格式） */
    private String movieIds;

    /** 推荐生成时间 */
    private Date recommendTime;

    /** 推荐模型类型 (ai, als, popular, content) */
    private String recommendModel;

    /** 推荐置信度分数 (0.0-1.0) */
    private Double confidenceScore;

    /** 用户反馈状态 (null-未反馈, 1-喜欢, 0-不喜欢) */
    private Integer userFeedback;

    /** 推荐来源标识 (system-系统推荐, manual-手动调整) */
    private String recommendSource;

    /** 推荐结果有效期（天数） */
    private Integer validityDays;

    /** 推荐结果排序权重 */
    private Integer sortOrder;

    /** 推荐理由标签（逗号分隔） */
    private String recommendReasons;

    /** 是否已过期 */
    private Boolean isExpired;

    /**
     * 获取用户ID
     * @return 用户ID
     */
    public Integer fetchUserId() {
        return this.userId;
    }

    /**
     * 设置用户ID
     * @param uid 用户ID
     */
    public void assignUserId(Integer uid) {
        this.userId = uid;
    }

    /**
     * 获取推荐电影ID列表
     * @return 电影ID字符串
     */
    public String fetchMovieIds() {
        return this.movieIds;
    }

    /**
     * 设置推荐电影ID列表（自动去除首尾空格）
     * @param recommendedMovieIds 电影ID列表
     */
    public void assignMovieIds(String recommendedMovieIds) {
        if (recommendedMovieIds != null) {
            this.movieIds = recommendedMovieIds.trim();
        } else {
            this.movieIds = null;
        }
    }

    /**
     * 获取推荐生成时间
     * @return 推荐时间
     */
    public Date getRecommendTime() {
        return this.recommendTime;
    }

    /**
     * 设置推荐生成时间
     * @param time 推荐时间
     */
    public void setRecommendTime(Date time) {
        this.recommendTime = time;
    }

    /**
     * 获取推荐模型类型
     * @return 模型类型
     */
    public String getRecommendModel() {
        return this.recommendModel;
    }

    /**
     * 设置推荐模型类型
     * @param model 模型类型
     */
    public void setRecommendModel(String model) {
        if (model != null) {
            this.recommendModel = model.trim().toLowerCase();
        } else {
            this.recommendModel = null;
        }
    }

    /**
     * 获取推荐置信度分数
     * @return 置信度分数
     */
    public Double getConfidenceScore() {
        return this.confidenceScore;
    }

    /**
     * 设置推荐置信度分数
     * @param score 置信度分数
     */
    public void setConfidenceScore(Double score) {
        if (score != null) {
            this.confidenceScore = Math.max(0.0, Math.min(1.0, score));
        } else {
            this.confidenceScore = null;
        }
    }

    /**
     * 获取用户反馈状态
     * @return 反馈状态
     */
    public Integer getUserFeedback() {
        return this.userFeedback;
    }

    /**
     * 设置用户反馈状态
     * @param feedback 反馈状态
     */
    public void setUserFeedback(Integer feedback) {
        if (feedback != null && (feedback == 0 || feedback == 1)) {
            this.userFeedback = feedback;
        } else {
            this.userFeedback = null;
        }
    }

    /**
     * 获取推荐来源标识
     * @return 来源标识
     */
    public String getRecommendSource() {
        return this.recommendSource;
    }

    /**
     * 设置推荐来源标识
     * @param source 来源标识
     */
    public void setRecommendSource(String source) {
        if (source != null) {
            this.recommendSource = source.trim().toLowerCase();
        } else {
            this.recommendSource = null;
        }
    }

    /**
     * 获取推荐结果有效期
     * @return 有效期天数
     */
    public Integer getValidityDays() {
        return this.validityDays;
    }

    /**
     * 设置推荐结果有效期
     * @param days 有效期天数
     */
    public void setValidityDays(Integer days) {
        if (days != null && days > 0) {
            this.validityDays = days;
        } else {
            this.validityDays = 7; // 默认7天
        }
    }

    /**
     * 获取推荐结果排序权重
     * @return 排序权重
     */
    public Integer getSortOrder() {
        return this.sortOrder;
    }

    /**
     * 设置推荐结果排序权重
     * @param order 排序权重
     */
    public void setSortOrder(Integer order) {
        if (order != null) {
            this.sortOrder = Math.max(0, order);
        } else {
            this.sortOrder = 0;
        }
    }

    /**
     * 获取推荐理由标签
     * @return 理由标签
     */
    public String getRecommendReasons() {
        return this.recommendReasons;
    }

    /**
     * 设置推荐理由标签
     * @param reasons 理由标签
     */
    public void setRecommendReasons(String reasons) {
        if (reasons != null) {
            this.recommendReasons = reasons.trim();
        } else {
            this.recommendReasons = null;
        }
    }

    /**
     * 获取是否已过期状态
     * @return 是否过期
     */
    public Boolean getIsExpired() {
        if (this.recommendTime == null || this.validityDays == null) {
            return false;
        }
        long currentTime = System.currentTimeMillis();
        long recommendTimeMillis = this.recommendTime.getTime();
        long validityMillis = (long) this.validityDays * 24 * 60 * 60 * 1000;
        return (currentTime - recommendTimeMillis) > validityMillis;
    }

    /**
     * 设置是否已过期状态（通常由系统自动计算）
     * @param expired 是否过期
     */
    public void setIsExpired(Boolean expired) {
        this.isExpired = expired;
    }
}
