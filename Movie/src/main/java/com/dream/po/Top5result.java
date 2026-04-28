package com.dream.po;

import java.io.Serializable;
import java.util.Date;

/**
 * Top5 电影结果实体类（增强版）
 * <p>存储热门电影排行数据，支持分类排名、权重控制、有效期管理及状态追踪</p>
 * 
 * @author whk
 * @version 4.0
 */
public class Top5result implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 电影唯一标识 ID */
    private Integer movieid;

    /** 电影标题/名称 */
    private String title;

    /** 排名位置 (1-5) */
    private Integer rankingPosition;

    /** 分类标签 (action, drama, comedy, sci-fi, animation等) */
    private String categoryTag;

    /** 排名权重分数 (0.0-100.0) */
    private Double weightScore;

    /** 创建时间 */
    private Date createTime;

    /** 最后更新时间 */
    private Date updateTime;

    /** 有效期截止时间 */
    private Date expireTime;

    /** 状态标识 (1-生效, 0-失效) */
    private Integer statusFlag;

    /** 展示优先级 (数值越大越靠前) */
    private Integer displayPriority;

    /** 是否被人工锁定 (1-锁定, 0-可自动更新) */
    private Integer isLocked;

    /**
     * 获取电影 ID
     * @return 电影 ID
     */
    public Integer getMovieid() {
        return this.movieid;
    }

    /**
     * 设置电影 ID
     * @param movieIdVal 电影 ID
     */
    public void setMovieid(Integer movieIdVal) {
        this.movieid = movieIdVal;
    }

    /**
     * 获取电影标题
     * @return 电影标题
     */
    public String getTitle() {
        return this.title;
    }

    /**
     * 设置电影标题（自动去除首尾空格）
     * @param titleVal 电影标题
     */
    public void setTitle(String titleVal) {
        if (titleVal == null) {
            this.title = null;
        } else {
            this.title = titleVal.trim();
        }
    }

    /**
     * 获取排名位置
     * @return 排名位置
     */
    public Integer getRankingPosition() {
        return this.rankingPosition;
    }

    /**
     * 设置排名位置
     * @param position 排名位置
     */
    public void setRankingPosition(Integer position) {
        if (position != null && position > 0) {
            this.rankingPosition = position;
        } else {
            this.rankingPosition = null;
        }
    }

    /**
     * 获取分类标签
     * @return 分类标签
     */
    public String getCategoryTag() {
        return this.categoryTag;
    }

    /**
     * 设置分类标签
     * @param tag 分类标签
     */
    public void setCategoryTag(String tag) {
        if (tag != null) {
            this.categoryTag = tag.trim().toLowerCase();
        } else {
            this.categoryTag = null;
        }
    }

    /**
     * 获取排名权重分数
     * @return 权重分数
     */
    public Double getWeightScore() {
        return this.weightScore;
    }

    /**
     * 设置排名权重分数
     * @param score 权重分数
     */
    public void setWeightScore(Double score) {
        if (score != null) {
            this.weightScore = Math.max(0.0, Math.min(100.0, score));
        } else {
            this.weightScore = null;
        }
    }

    /**
     * 获取创建时间
     * @return 创建时间
     */
    public Date getCreateTime() {
        return this.createTime;
    }

    /**
     * 设置创建时间
     * @param time 创建时间
     */
    public void setCreateTime(Date time) {
        this.createTime = time;
    }

    /**
     * 获取最后更新时间
     * @return 更新时间
     */
    public Date getUpdateTime() {
        return this.updateTime;
    }

    /**
     * 设置最后更新时间
     * @param time 更新时间
     */
    public void setUpdateTime(Date time) {
        this.updateTime = time;
    }

    /**
     * 获取有效期截止时间
     * @return 截止时间
     */
    public Date getExpireTime() {
        return this.expireTime;
    }

    /**
     * 设置有效期截止时间
     * @param time 截止时间
     */
    public void setExpireTime(Date time) {
        this.expireTime = time;
    }

    /**
     * 获取状态标识
     * @return 状态 (1-生效, 0-失效)
     */
    public Integer getStatusFlag() {
        return this.statusFlag;
    }

    /**
     * 设置状态标识
     * @param status 状态
     */
    public void setStatusFlag(Integer status) {
        if (status != null && (status == 0 || status == 1)) {
            this.statusFlag = status;
        } else {
            this.statusFlag = 1;
        }
    }

    /**
     * 获取展示优先级
     * @return 优先级
     */
    public Integer getDisplayPriority() {
        return this.displayPriority;
    }

    /**
     * 设置展示优先级
     * @param priority 优先级
     */
    public void setDisplayPriority(Integer priority) {
        if (priority != null) {
            this.displayPriority = Math.max(0, priority);
        } else {
            this.displayPriority = 0;
        }
    }

    /**
     * 获取是否被人工锁定状态
     * @return 锁定状态
     */
    public Integer getIsLocked() {
        return this.isLocked;
    }

    /**
     * 设置是否被人工锁定
     * @param locked 锁定状态
     */
    public void setIsLocked(Integer locked) {
        if (locked != null && (locked == 0 || locked == 1)) {
            this.isLocked = locked;
        } else {
            this.isLocked = 0;
        }
    }

    /**
     * 检查是否已过期
     * @return true-已过期, false-未过期
     */
    public boolean isExpired() {
        if (this.expireTime == null) {
            return false;
        }
        return System.currentTimeMillis() > this.expireTime.getTime();
    }

    /**
     * 检查是否生效（未过期且状态为生效）
     * @return true-生效中, false-未生效
     */
    public boolean isActive() {
        return (this.statusFlag != null && this.statusFlag == 1) && !isExpired();
    }
}
