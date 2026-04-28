package com.dream.po;

import java.io.Serializable;
import java.util.Date;

/**
 * 用户影评实体类
 * <p>对应数据库review表，存储用户对电影的评论和评分信息</p>
 * 
 * @author whk
 * @version 2.0
 */
public class Review implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /** 评论ID */
    private Integer reviewid;

    /** 用户ID */
    private Integer userid;

    /** 电影ID */
    private Integer movieid;

    /** 评论内容 */
    private String content;

    /** 评分（1-5星） */
    private Integer star;

    /** 评论时间 */
    private Date reviewtime;

    /**
     * 默认构造函数
     */
    public Review() {
        super();
    }

    /**
     * 构造影评对象（不含ID，用于插入）
     * @param userid 用户ID
     * @param movieid 电影ID
     * @param content 评论内容
     * @param star 评分
     */
    @SuppressWarnings("unused")
    public Review(Integer userid, Integer movieid, String content, Integer star) {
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
     */
    @SuppressWarnings("unused")
    public Review(Integer reviewid, Integer userid, Integer movieid, String content, Integer star, Date reviewtime) {
        this.reviewid = reviewid;
        this.userid = userid;
        this.movieid = movieid;
        this.content = content;
        this.star = star;
        this.reviewtime = reviewtime;
    }

    public Integer getReviewid() {
        return reviewid;
    }

    public void setReviewid(Integer reviewid) {
        this.reviewid = reviewid;
    }

    public Integer getUserid() {
        return userid;
    }

    public void setUserid(Integer userid) {
        this.userid = userid;
    }

    public Integer getMovieid() {
        return movieid;
    }

    public void setMovieid(Integer movieid) {
        this.movieid = movieid;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content == null ? null : content.trim();
    }

    public Integer getStar() {
        return star;
    }

    public void setStar(Integer star) {
        this.star = star;
    }

    public Date getReviewtime() {
        return reviewtime;
    }

    public void setReviewtime(Date reviewtime) {
        this.reviewtime = reviewtime;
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
            && star != null && star >= 1 && star <= 5;
    }

    /**
     * 检查是否为高评分（>= 4星）
     * @return true表示高评分
     */
    @SuppressWarnings("unused")
    public boolean isHighRating() {
        return star != null && star >= 4;
    }

    /**
     * 检查是否为低评分（<= 2星）
     * @return true表示低评分
     */
    @SuppressWarnings("unused")
    public boolean isLowRating() {
        return star != null && star <= 2;
    }

    /**
     * 获取格式化的评分显示（星级）
     * @return 如 "★★★★☆"
     */
    @SuppressWarnings("unused")
    public String getStarDisplay() {
        if (star == null) return "未评分";
        StringBuilder stars = new StringBuilder();
        for (int i = 1; i <= 5; i++) {
            if (i <= star) {
                stars.append("★");
            } else {
                stars.append("☆");
            }
        }
        return stars.toString();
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
     * 判断是否有图片（如果扩展支持图片）
     * @return true表示有图片
     */
    @SuppressWarnings("unused")
    public boolean hasImage() {
        return false;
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
    public void updateStar(Integer newStar) {
        if (newStar != null && newStar >= 1 && newStar <= 5) {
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
    public int calculateStarDifference(Integer otherStar) {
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