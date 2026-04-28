package com.dream.po;

import java.io.Serializable;
import java.util.Date;

/**
 * 存储ALS算法生成的用户电影评分数据
 */
public class Alstab implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    // 用户唯一标识
    private Integer userId;

    // 电影唯一标识
    private Integer movieId;

    // 算法预测的评分值
    private Double predictedScore;
    
    // 评分状态
    private String status;
    
    // 创建时间
    private Date createTime;

    /**
     * 评分状态枚举
     */
    public enum ScoreStatus {
        PREDICTED("PREDICTED", "预测评分"),
        ACTUAL("ACTUAL", "实际评分"),
        ADJUSTED("ADJUSTED", "调整后评分");
        
        private final String code;
        private final String description;
        
        ScoreStatus(String code, String description) {
            this.code = code;
            this.description = description;
        }
        
        public String getCode() {
            return code;
        }
        
        public String getDescription() {
            return description;
        }
        
        @Override
        public String toString() {
            return code;
        }
    }

    /**
     * 构造方法
     */
    public Alstab() {
        this.createTime = new Date();
        this.status = "PREDICTED";
    }

    /**
     * 带参数的构造方法
     * @param userId 用户ID
     * @param movieId 电影ID
     * @param predictedScore 预测评分
     */
    public Alstab(Integer userId, Integer movieId, Double predictedScore) {
        this.userId = userId;
        this.movieId = movieId;
        setPredictedScore(predictedScore);
        this.createTime = new Date();
        this.status = "PREDICTED";
    }

    /**
     * 带全部参数的构造方法
     * @param userId 用户ID
     * @param movieId 电影ID
     * @param predictedScore 预测评分
     * @param status 评分状态
     */
    public Alstab(Integer userId, Integer movieId, Double predictedScore, String status) {
        this.userId = userId;
        this.movieId = movieId;
        setPredictedScore(predictedScore);
        this.status = status != null ? status : ScoreStatus.PREDICTED.toString();
        this.createTime = new Date();
    }

    /**
     * 带枚举状态的构造方法
     * @param userId 用户ID
     * @param movieId 电影ID
     * @param predictedScore 预测评分
     * @param status 评分状态枚举
     */
    public Alstab(Integer userId, Integer movieId, Double predictedScore, ScoreStatus status) {
        this.userId = userId;
        this.movieId = movieId;
        setPredictedScore(predictedScore);
        this.status = status != null ? status.toString() : ScoreStatus.PREDICTED.toString();
        this.createTime = new Date();
    }

    /**
     * 获取用户ID
     * @return 用户ID
     */
    public Integer getUserId() {
        return userId;
    }

    /**
     * 设置用户ID
     * @param userId 用户ID
     */
    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    /**
     * 获取电影ID
     * @return 电影ID
     */
    public Integer getMovieId() {
        return movieId;
    }

    /**
     * 设置电影ID
     * @param movieId 电影ID
     */
    public void setMovieId(Integer movieId) {
        this.movieId = movieId;
    }

    /**
     * 获取预测评分
     * @return 预测评分
     */
    public Double getPredictedScore() {
        return predictedScore;
    }

    /**
     * 设置预测评分
     * @param predictedScore 预测评分
     */
    public void setPredictedScore(Double predictedScore) {
        // 数据验证：确保评分在0-5之间
        if (predictedScore != null) {
            if (predictedScore < 0) {
                this.predictedScore = 0.0;
            } else if (predictedScore > 5) {
                this.predictedScore = 5.0;
            } else {
                this.predictedScore = predictedScore;
            }
        } else {
            this.predictedScore = 0.0;
        }
    }

    /**
     * 获取评分状态
     * @return 评分状态
     */
    public String getStatus() {
        return status;
    }

    /**
     * 设置评分状态
     * @param status 评分状态
     */
    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * 获取创建时间
     * @return 创建时间
     */
    public Date getCreateTime() {
        return createTime;
    }

    /**
     * 设置创建时间
     * @param createTime 创建时间
     */
    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    /**
     * 归一化评分到0-1范围
     * @return 归一化后的评分
     */
    public Double getNormalizedScore() {
        if (predictedScore == null) {
            return 0.0;
        }
        return predictedScore / 5.0;
    }

    /**
     * 重写toString方法
     * @return 对象字符串表示
     */
    @Override
    public String toString() {
        return "Alstab{" +
                "userId=" + userId +
                ", movieId=" + movieId +
                ", predictedScore=" + predictedScore +
                ", status=" + status +
                ", createTime=" + createTime +
                '}';
    }

    /**
     * 重写equals方法
     * @param o 比较对象
     * @return 是否相等
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Alstab alstab = (Alstab) o;

        if (userId != null ? !userId.equals(alstab.userId) : alstab.userId != null) return false;
        return movieId != null ? movieId.equals(alstab.movieId) : alstab.movieId == null;
    }

    /**
     * 重写hashCode方法
     * @return 哈希值
     */
    @Override
    public int hashCode() {
        int result = userId != null ? userId.hashCode() : 0;
        result = 31 * result + (movieId != null ? movieId.hashCode() : 0);
        return result;
    }

    /**
     * 静态工厂方法：创建预测评分实例
     * @param userId 用户ID
     * @param movieId 电影ID
     * @param score 评分值
     * @return Alstab实例
     */
    public static Alstab createPredictedScore(Integer userId, Integer movieId, Double score) {
        return new Alstab(userId, movieId, score, "PREDICTED");
    }

    /**
     * 静态工厂方法：创建实际评分实例
     * @param userId 用户ID
     * @param movieId 电影ID
     * @param score 评分值
     * @return Alstab实例
     */
    public static Alstab createActualScore(Integer userId, Integer movieId, Double score) {
        return new Alstab(userId, movieId, score, "ACTUAL");
    }

    /**
     * 构建器内部类
     */
    public static class Builder {
        private Integer userId;
        private Integer movieId;
        private Double predictedScore;
        private String status = "PREDICTED";

        public Builder userId(Integer userId) {
            this.userId = userId;
            return this;
        }

        public Builder movieId(Integer movieId) {
            this.movieId = movieId;
            return this;
        }

        public Builder score(Double score) {
            this.predictedScore = score;
            return this;
        }

        public Builder status(String status) {
            this.status = status != null ? status : ScoreStatus.PREDICTED.toString();
            return this;
        }

        public Builder status(ScoreStatus status) {
            this.status = status != null ? status.toString() : ScoreStatus.PREDICTED.toString();
            return this;
        }

        public Alstab build() {
            return new Alstab(userId, movieId, predictedScore, status);
        }
    }
}