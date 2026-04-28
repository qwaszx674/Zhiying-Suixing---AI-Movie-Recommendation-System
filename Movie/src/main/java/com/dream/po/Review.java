package com.dream.po;

import java.io.Serializable;
import java.util.Date;

/**
 * 用户影评实体类
 * <p>存储用户对电影的评分和评论信息</p>
 * 
 * @author whk
 * @version 3.0
 */
public class Review implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /** 评论ID（如果数据库有主键） */
    private Integer reviewid;

    /** 用户ID */
    private Integer userid;

    /** 电影ID */
    private Integer movieid;

    /** 评论内容 */
    private String content;

    /** 评分（0-5星） */
    private Double star;

    /** 评论时间 */
    private Date reviewtime;

    /** 电影封面图片路径（扩展字段） */
    private String picture;

    /**
     * 默认构造函数
     */
    public Review() {
        super();
    }

    /**
     * 构造影评对象（不含ID和时间，用于插入）
     * @param userid 用户ID
     * @param movieid 电影ID
     * @param content 评论内容
     * @param star 评分
     */
    @SuppressWarnings("unused")
    public Review(Integer userid, Integer movieid, String content, Double star) {
        this.userid = userid;
        this.movieid = movieid;
        this.content = content;
        this.star = star;
        this.reviewtime = new Date();
    }

    /**
     * 构造影评对象（完整字段）
     * @param reviewid 评论ID
     * @param userid 用户ID
     * @param movieid 电影ID
     * @param content 评论内容
     * @param star 评分
     * @param reviewtime 评论时间
     * @param picture 电影封面
     */
    @SuppressWarnings("unused")
    public Review(Integer reviewid, Integer userid, Integer movieid, String content, Double star, Date reviewtime, String picture) {
        this.reviewid = reviewid;
        this.userid = userid;
        this.movieid = movieid;
        this.content = content;
        this.star = star;
        this.reviewtime = reviewtime;
        this.picture = picture;
    }

    /**
     * 获取评论ID
     * @return 评论ID
     */
    @SuppressWarnings("unused")
    public Integer getReviewid() {
        return reviewid;
    }

    /**
     * 设置评论ID
     * @param reviewid 评论ID
     */
    @SuppressWarnings("unused")
    public void setReviewid(Integer reviewid) {
        this.reviewid = reviewid;
    }

    /**
     * 获取电影封面图片
     * @return 图片路径
     */
    public String getPicture() {
        return this.picture;
    }

    /**
     * 设置电影封面图片
     * @param imageUrl 图片路径
     */
    public void setPicture(String imageUrl) {
        this.picture = imageUrl;
    }

    /**
     * 获取用户ID
     * @return 用户ID
     */
    public Integer getUserid() {
        return this.userid;
    }

    /**
     * 设置用户ID
     * @param userId 用户ID
     */
    public void setUserid(Integer userId) {
        this.userid = userId;
    }

    /**
     * 获取电影ID
     * @return 电影ID
     */
    public Integer getMovieid() {
        return this.movieid;
    }

    /**
     * 设置电影ID
     * @param movieId 电影ID
     */
    public void setMovieid(Integer movieId) {
        this.movieid = movieId;
    }

    /**
     * 获取评论内容
     * @return 评论文本
     */
    public String getContent() {
        return this.content;
    }

    /**
     * 设置评论内容（自动去除首尾空格）
     * @param reviewContent 评论文本
     */
    public void setContent(String reviewContent) {
        if (reviewContent != null) {
            this.content = reviewContent.trim();
        } else {
            this.content = null;
        }
    }

    /**
     * 获取评分
     * @return 评分值（0-5）
     */
    public Double getStar() {
        return this.star;
    }

    /**
     * 设置评分
     * @param ratingScore 评分值
     */
    public void setStar(Double ratingScore) {
        this.star = ratingScore;
    }

    /**
     * 获取评论时间
     * @return 评论发表时间
     */
    public Date getReviewtime() {
        return this.reviewtime;
    }

    /**
     * 设置评论时间
     * @param commentTime 评论时间
     */
    public void setReviewtime(Date commentTime) {
        this.reviewtime = commentTime;
    }

    // ==================== 业务增强方法 ====================

    /**
     * 验证影评数据是否有效
     * @return true表示数据有效
     */
    @SuppressWarnings("unused")
    public boolean isValid() {
        return userid != null && userid > 0
            && movieid != null && movieid > 0
            && content != null && !content.trim().isEmpty()
            && star != null && star >= 0 && star <= 5;
    }

    /**
     * 检查是否为高评分（>= 4分）
     * @return true表示高评分
     */
    @SuppressWarnings("unused")
    public boolean isHighRating() {
        return star != null && star >= 4.0;
    }

    /**
     * 检查是否为低评分（<= 2分）
     * @return true表示低评分
     */
    @SuppressWarnings("unused")
    public boolean isLowRating() {
        return star != null && star <= 2.0;
    }

    /**
     * 获取格式化的评分显示（星级）
     * @return 如 "★★★★☆"
     */
    @SuppressWarnings("unused")
    public String getStarDisplay() {
        if (star == null) return "未评分";
        int fullStars = star.intValue();
        StringBuilder stars = new StringBuilder();
        for (int i = 1; i <= 5; i++) {
            if (i <= fullStars) {
                stars.append("★");
            } else {
                stars.append("☆");
            }
        }
        return stars.toString() + " (" + star + ")";
    }

    /**
     * 获取评论内容的摘要（前100字符）
     * @return 内容摘要
     */
    @SuppressWarnings("unused")
    public String getContentSummary() {
        if (content == null) return "";
        if (content.length() <= 100) {
            return content;
        }
        return content.substring(0, 100) + "...";
    }

    /**
     * 获取评论内容的摘要（指定长度）
     * @param maxLength 最大长度
     * @return 内容摘要
     */
    @SuppressWarnings("unused")
    public String getContentSummary(int maxLength) {
        if (content == null) return "";
        if (content.length() <= maxLength) {
            return content;
        }
        return content.substring(0, maxLength) + "...";
    }

    /**
     * 判断是否为长评（超过200字）
     * @return true表示长评
     */
    @SuppressWarnings("unused")
    public boolean isLongReview() {
        return content != null && content.length() > 200;
    }

    /**
     * 判断是否有图片
     * @return true表示有图片
     */
    @SuppressWarnings("unused")
    public boolean hasImage() {
        return picture != null && !picture.trim().isEmpty();
    }

    /**
     * 更新评论内容和时间
     * @param newContent 新内容
     */
    @SuppressWarnings("unused")
    public void updateContent(String newContent) {
        if (newContent != null && !newContent.trim().isEmpty()) {
            this.content = newContent.trim();
            this.reviewtime = new Date();
        }
    }

    /**
     * 更新评分和时间
     * @param newStar 新评分
     */
    @SuppressWarnings("unused")
    public void updateStar(Double newStar) {
        if (newStar != null && newStar >= 0 && newStar <= 5) {
            this.star = newStar;
            this.reviewtime = new Date();
        }
    }

    /**
     * 计算与另一个评分的差距
     * @param otherStar 另一个评分
     * @return 差距绝对值
     */
    @SuppressWarnings("unused")
    public double calculateStarDifference(Double otherStar) {
        if (this.star == null || otherStar == null) {
            return 0;
        }
        return Math.abs(this.star - otherStar);
    }

    /**
     * 判断是否在指定天数内发表
     * @param days 天数
     * @return true表示在指定天数内
     */
    @SuppressWarnings("unused")
    public boolean isRecent(int days) {
        if (reviewtime == null) return false;
        long currentTime = System.currentTimeMillis();
        long reviewTime = reviewtime.getTime();
        long diffDays = (currentTime - reviewTime) / (1000 * 60 * 60 * 24);
        return diffDays <= days;
    }

    /**
     * 重写toString方法
     * @return 字符串表示
     */
    @Override
    public String toString() {
        return "Review{" +
               "reviewid=" + reviewid +
               ", userid=" + userid +
               ", movieid=" + movieid +
               ", content='" + (content != null ? content.substring(0, Math.min(content.length(), 50)) : "null") + '\'' +
               ", star=" + star +
               ", reviewtime=" + reviewtime +
               ", picture='" + picture + '\'' +
               '}';
    }

    /**
     * 重写equals方法（基于reviewid）
     * @param obj 比较对象
     * @return 是否相等
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Review other = (Review) obj;
        if (reviewid == null) {
            return other.reviewid == null;
        }
        return reviewid.equals(other.reviewid);
    }

    /**
     * 重写hashCode方法
     * @return 哈希码
     */
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((reviewid == null) ? 0 : reviewid.hashCode());
        return result;
    }

    /**
     * 转换为简要描述
     * @return 简要描述字符串
     */
    @SuppressWarnings("unused")
    public String toBriefString() {
        return "用户" + userid + "对电影" + movieid + "的评分: " + getStarDisplay();
    }
}
