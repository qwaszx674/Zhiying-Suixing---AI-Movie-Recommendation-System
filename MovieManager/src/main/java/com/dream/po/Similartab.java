package com.dream.po;

import java.util.Date;

/**
 * 相似电影关系实体类
 * <p>存储电影之间的相似度计算结果</p>
 * 
 * @author Movie System Team
 * @version 3.0
 */
public class Similartab {
    
    /** 基准电影ID */
    private Integer itemid1;

    /** 相似电影ID */
    private Integer itemid2;

    /** 相似度分值（0-1之间） */
    private Double similar;

    /** 相似度计算类型（如：content_based, collaborative_filtering等） */
    private String similarityType;

    /** 计算时间戳 */
    private Date calculateTime;

    /** 权重值 */
    private Double weight;

    /** 用户偏好因子 */
    private Double userPreferenceFactor;

    /** 剧情相似度 */
    private Double plotSimilarity;

    /** 演员相似度 */
    private Double actorSimilarity;

    /** 导演相似度 */
    private Double directorSimilarity;

    /** 类型相似度 */
    private Double genreSimilarity;

    /**
     * 获取基准电影ID
     * @return 电影ID
     */
    public Integer getItemid1() {
        return this.itemid1;
    }

    /**
     * 设置基准电影ID
     * @param sourceMovieId 基准电影ID
     */
    public void setItemid1(Integer sourceMovieId) {
        this.itemid1 = sourceMovieId;
    }

    /**
     * 获取相似电影ID
     * @return 电影ID
     */
    public Integer getItemid2() {
        return this.itemid2;
    }

    /**
     * 设置相似电影ID
     * @param targetMovieId 相似电影ID
     */
    public void setItemid2(Integer targetMovieId) {
        this.itemid2 = targetMovieId;
    }

    /**
     * 获取相似度分值
     * @return 相似度值
     */
    public Double getSimilar() {
        return this.similar;
    }

    /**
     * 设置相似度分值
     * @param similarityScore 相似度分值
     */
    public void setSimilar(Double similarityScore) {
        // 验证相似度值在0-1之间
        if (similarityScore != null && (similarityScore < 0 || similarityScore > 1)) {
            throw new IllegalArgumentException("相似度值必须在0-1之间");
        }
        this.similar = similarityScore;
    }

    /**
     * 获取相似度计算类型
     * @return 计算类型
     */
    public String getSimilarityType() {
        return similarityType;
    }

    /**
     * 设置相似度计算类型
     * @param similarityType 计算类型
     */
    public void setSimilarityType(String similarityType) {
        this.similarityType = similarityType;
    }

    /**
     * 获取计算时间戳
     * @return 计算时间
     */
    public Date getCalculateTime() {
        return calculateTime;
    }

    /**
     * 设置计算时间戳
     * @param calculateTime 计算时间
     */
    public void setCalculateTime(Date calculateTime) {
        this.calculateTime = calculateTime;
    }

    /**
     * 获取权重值
     * @return 权重值
     */
    public Double getWeight() {
        return weight;
    }

    /**
     * 设置权重值
     * @param weight 权重值
     */
    public void setWeight(Double weight) {
        this.weight = weight;
    }

    /**
     * 获取用户偏好因子
     * @return 用户偏好因子
     */
    public Double getUserPreferenceFactor() {
        return userPreferenceFactor;
    }

    /**
     * 设置用户偏好因子
     * @param userPreferenceFactor 用户偏好因子
     */
    public void setUserPreferenceFactor(Double userPreferenceFactor) {
        this.userPreferenceFactor = userPreferenceFactor;
    }

    /**
     * 获取剧情相似度
     * @return 剧情相似度
     */
    public Double getPlotSimilarity() {
        return plotSimilarity;
    }

    /**
     * 设置剧情相似度
     * @param plotSimilarity 剧情相似度
     */
    public void setPlotSimilarity(Double plotSimilarity) {
        // 验证相似度值在0-1之间
        if (plotSimilarity != null && (plotSimilarity < 0 || plotSimilarity > 1)) {
            throw new IllegalArgumentException("剧情相似度值必须在0-1之间");
        }
        this.plotSimilarity = plotSimilarity;
    }

    /**
     * 获取演员相似度
     * @return 演员相似度
     */
    public Double getActorSimilarity() {
        return actorSimilarity;
    }

    /**
     * 设置演员相似度
     * @param actorSimilarity 演员相似度
     */
    public void setActorSimilarity(Double actorSimilarity) {
        // 验证相似度值在0-1之间
        if (actorSimilarity != null && (actorSimilarity < 0 || actorSimilarity > 1)) {
            throw new IllegalArgumentException("演员相似度值必须在0-1之间");
        }
        this.actorSimilarity = actorSimilarity;
    }

    /**
     * 获取导演相似度
     * @return 导演相似度
     */
    public Double getDirectorSimilarity() {
        return directorSimilarity;
    }

    /**
     * 设置导演相似度
     * @param directorSimilarity 导演相似度
     */
    public void setDirectorSimilarity(Double directorSimilarity) {
        // 验证相似度值在0-1之间
        if (directorSimilarity != null && (directorSimilarity < 0 || directorSimilarity > 1)) {
            throw new IllegalArgumentException("导演相似度值必须在0-1之间");
        }
        this.directorSimilarity = directorSimilarity;
    }

    /**
     * 获取类型相似度
     * @return 类型相似度
     */
    public Double getGenreSimilarity() {
        return genreSimilarity;
    }

    /**
     * 设置类型相似度
     * @param genreSimilarity 类型相似度
     */
    public void setGenreSimilarity(Double genreSimilarity) {
        // 验证相似度值在0-1之间
        if (genreSimilarity != null && (genreSimilarity < 0 || genreSimilarity > 1)) {
            throw new IllegalArgumentException("类型相似度值必须在0-1之间");
        }
        this.genreSimilarity = genreSimilarity;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Similartab that = (Similartab) o;

        if (itemid1 != null ? !itemid1.equals(that.itemid1) : that.itemid1 != null) return false;
        return itemid2 != null ? itemid2.equals(that.itemid2) : that.itemid2 == null;
    }

    @Override
    public int hashCode() {
        int result = itemid1 != null ? itemid1.hashCode() : 0;
        result = 31 * result + (itemid2 != null ? itemid2.hashCode() : 0);
        return result;
    }

    /**
     * 构建器类
     */
    public static class Builder {
        private Integer itemid1;
        private Integer itemid2;
        private Double similar;
        private String similarityType;
        private Date calculateTime;
        private Double weight;
        private Double userPreferenceFactor;
        private Double plotSimilarity;
        private Double actorSimilarity;
        private Double directorSimilarity;
        private Double genreSimilarity;

        public Builder itemid1(Integer itemid1) {
            this.itemid1 = itemid1;
            return this;
        }

        public Builder itemid2(Integer itemid2) {
            this.itemid2 = itemid2;
            return this;
        }

        public Builder similar(Double similar) {
            this.similar = similar;
            return this;
        }

        public Builder similarityType(String similarityType) {
            this.similarityType = similarityType;
            return this;
        }

        public Builder calculateTime(Date calculateTime) {
            this.calculateTime = calculateTime;
            return this;
        }

        public Builder weight(Double weight) {
            this.weight = weight;
            return this;
        }

        public Builder userPreferenceFactor(Double userPreferenceFactor) {
            this.userPreferenceFactor = userPreferenceFactor;
            return this;
        }

        public Builder plotSimilarity(Double plotSimilarity) {
            this.plotSimilarity = plotSimilarity;
            return this;
        }

        public Builder actorSimilarity(Double actorSimilarity) {
            this.actorSimilarity = actorSimilarity;
            return this;
        }

        public Builder directorSimilarity(Double directorSimilarity) {
            this.directorSimilarity = directorSimilarity;
            return this;
        }

        public Builder genreSimilarity(Double genreSimilarity) {
            this.genreSimilarity = genreSimilarity;
            return this;
        }

        public Similartab build() {
            Similartab similartab = new Similartab();
            similartab.setItemid1(this.itemid1);
            similartab.setItemid2(this.itemid2);
            similartab.setSimilar(this.similar);
            similartab.setSimilarityType(this.similarityType);
            similartab.setCalculateTime(this.calculateTime);
            similartab.setWeight(this.weight);
            similartab.setUserPreferenceFactor(this.userPreferenceFactor);
            similartab.setPlotSimilarity(this.plotSimilarity);
            similartab.setActorSimilarity(this.actorSimilarity);
            similartab.setDirectorSimilarity(this.directorSimilarity);
            similartab.setGenreSimilarity(this.genreSimilarity);
            return similartab;
        }
    }

    /**
     * 创建构建器实例
     * @return 构建器
     */
    public static Builder builder() {
        return new Builder();
    }
}