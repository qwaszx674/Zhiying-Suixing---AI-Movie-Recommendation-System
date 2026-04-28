package com.dream.po;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * ================================================
 * 电影实体类
 * ================================================
 * 对应数据库表：movie
 * 
 * @author whk
 * ================================================
 */
public class Movie implements Serializable {
    
    /** 电影 ID（主键） */
    private Integer movieId;

    /** 电影名称 */
    private String movieName;

    /** 上映年份 */
    @JsonFormat(pattern="yyyy-MM-dd", timezone = "GMT+8")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    private Date releaseYear;

    /** 制片国家/地区 */
    private String productionCountry;

    /** 导演姓名 */
    private String director;

    /** 电影类型 */
    private String typelist;

    /** 主演阵容 */
    private String leadactors;

    /** 编剧姓名 */
    private String screenWriter;

    /** 电影海报 URL */
    private String posterUrl;

    /** 平均评分 */
    private Double averageRating;

    /** 评分人数 */
    private Integer ratingCount;

    /** 剧情简介 */
    private String plotSummary;

    /** 分页起始位置（非数据库字段） */
    private Integer pageStart;

    /** 每页显示条数（非数据库字段） */
    private Integer pageSize;

    /**
     * 获取分页起始位置
     * @return 起始位置
     */
    public Integer getStart() {
        return pageStart;
    }

    /**
     * 设置分页起始位置
     * @param pageStart 起始位置
     */
    public void setStart(Integer pageStart) {
        this.pageStart = pageStart;
    }

    /**
     * 获取每页显示条数
     * @return 每页大小
     */
    public Integer getRows() {
        return pageSize;
    }

    /**
     * 设置每页显示条数
     * @param pageSize 每页大小
     */
    public void setRows(Integer pageSize) {
        this.pageSize = pageSize;
    }

    /**
     * 获取电影 ID
     * @return 电影 ID
     */
    public Integer getMovieid() {
        return movieId;
    }

    /**
     * 设置电影 ID
     * @param movieId 电影 ID
     */
    public void setMovieid(Integer movieId) {
        this.movieId = movieId;
    }

    /**
     * 获取电影名称
     * @return 电影名
     */
    public String getMoviename() {
        return movieName;
    }

    /**
     * 设置电影名称
     * @param movieName 电影名（去除首尾空格）
     */
    public void setMoviename(String movieName) {
        this.movieName = movieName == null ? null : movieName.trim();
    }

    /**
     * 获取上映年份
     * @return 上映日期
     */
    public Date getShowyear() {
        return releaseYear;
    }

    /**
     * 设置上映年份
     * @param releaseYear 上映日期
     */
    public void setShowyear(Date releaseYear) {
        this.releaseYear = releaseYear;
    }

    /**
     * 获取制片国家
     * @return 国家/地区
     */
    public String getNation() {
        return productionCountry;
    }

    /**
     * 设置制片国家
     * @param productionCountry 国家/地区（去除首尾空格）
     */
    public void setNation(String productionCountry) {
        this.productionCountry = productionCountry == null ? null : productionCountry.trim();
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getTypelist() {
        return typelist;
    }

    public void setTypelist(String typelist) {
        this.typelist = typelist;
    }

    public String getLeadactors() {
        return leadactors;
    }

    public void setLeadactors(String leadactors) {
        this.leadactors = leadactors;
    }

    /**
     * 获取编剧姓名
     * @return 编剧名
     */
    public String getScreenwriter() {
        return screenWriter;
    }

    /**
     * 设置编剧姓名
     * @param screenWriter 编剧名（去除首尾空格）
     */
    public void setScreenwriter(String screenWriter) {
        this.screenWriter = screenWriter == null ? null : screenWriter.trim();
    }

    /**
     * 获取海报 URL
     * @return 图片地址
     */
    public String getPicture() {
        return posterUrl;
    }

    /**
     * 设置海报 URL
     * @param posterUrl 图片地址（去除首尾空格）
     */
    public void setPicture(String posterUrl) {
        this.posterUrl = posterUrl == null ? null : posterUrl.trim();
    }

    /**
     * 获取平均评分
     * @return 平均分
     */
    public Double getAverating() {
        return averageRating;
    }

    /**
     * 设置平均评分
     * @param averageRating 平均分
     */
    public void setAverating(Double averageRating) {
        this.averageRating = averageRating;
    }

    /**
     * 获取评分人数
     * @return 评分数量
     */
    public Integer getNumrating() {
        return ratingCount;
    }

    /**
     * 设置评分人数
     * @param ratingCount 评分数量
     */
    public void setNumrating(Integer ratingCount) {
        this.ratingCount = ratingCount;
    }

    /**
     * 获取剧情简介
     * @return 描述文本
     */
    public String getDescription() {
        return plotSummary;
    }

    /**
     * 设置剧情简介
     * @param plotSummary 描述文本
     */
    public void setDescription(String plotSummary) {
        this.plotSummary = plotSummary;
    }
}