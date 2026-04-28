package com.dream.po;

import java.io.Serializable;
import java.util.Date;

/**
 * 电影实体类
 * <p>对应数据库表 movie，存储电影详细信息</p>
 * 
 * @author Movie System Team
 * @version 2.0
 */
public class Movie implements Serializable {
    
    /** 电影唯一标识ID */
    private Integer movieid;

    /** 电影名称 */
    private String moviename;

    /** 上映日期/年份 */
    private Date showyear;

    /** 制片国家/地区 */
    private String nation;

    /** 导演姓名 */
    private String director;

    /** 主演演员 */
    private String leadactors;

    /** 编剧 */
    private String screenwriter;

    /** 电影海报图片路径 */
    private String picture;

    /** 平均评分 */
    private Double averating;

    /** 评分人数 */
    private Integer numrating;

    /** 剧情描述 */
    private String description;

    /** 类型列表（逗号分隔） */
    private String typelist;

    /** 背景海报路径 */
    private String backpost;
    
    /** IMDB编号 */
    private String imdbnumber;
    
    /** 外部链接URL */
    private String url;

    /** 抖音视频ID */
    private String douyinVid;

    /** B站视频BV号 */
    private String bilibiliVid;

    /**
     * 获取抖音视频ID
     * @return 抖音视频ID
     */
    public String getDouyinVid() {
        return douyinVid;
    }

    /**
     * 设置抖音视频ID
     * @param douyinVid 抖音视频ID
     */
    public void setDouyinVid(String douyinVid) {
        this.douyinVid = douyinVid;
    }

    /**
     * 获取B站视频BV号
     * @return BV号
     */
    public String getBilibiliVid() {
        return bilibiliVid;
    }

    /**
     * 设置B站视频BV号
     * @param bilibiliVid BV号（如：BV1xx411x7xx）
     */
    public void setBilibiliVid(String bilibiliVid) {
        this.bilibiliVid = bilibiliVid;
    }

    /** 中文剧情简介 */
    public String chinesedesc;

    /** 剧情概述 */
    private String plotsummary;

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
     * 获取电影名称
     * @return 电影名称
     */
    public String getMoviename() {
        return this.moviename;
    }

    /**
     * 设置电影名称（自动去除首尾空格）
     * @param movieName 电影名称
     */
    public void setMoviename(String movieName) {
        if (movieName != null) {
            this.moviename = movieName.trim();
        } else {
            this.moviename = null;
        }
    }

    /**
     * 获取上映日期
     * @return 上映日期
     */
    public Date getShowyear() {
        return this.showyear;
    }

    /**
     * 设置上映日期
     * @param releaseDate 上映日期
     */
    public void setShowyear(Date releaseDate) {
        this.showyear = releaseDate;
    }

    /**
     * 获取制片国家
     * @return 制片国家
     */
    public String getNation() {
        return this.nation;
    }

    /**
     * 设置制片国家（自动去除首尾空格）
     * @param country 制片国家
     */
    public void setNation(String country) {
        if (country != null) {
            this.nation = country.trim();
        } else {
            this.nation = null;
        }
    }

    /**
     * 获取导演信息
     * @return 导演姓名
     */
    public String getDirector() {
        return this.director;
    }

    /**
     * 设置导演信息（自动去除首尾空格）
     * @param directorName 导演姓名
     */
    public void setDirector(String directorName) {
        if (directorName != null) {
            this.director = directorName.trim();
        } else {
            this.director = null;
        }
    }

    /**
     * 获取主演信息
     * @return 主演演员名单
     */
    public String getLeadactors() {
        return this.leadactors;
    }

    /**
     * 设置主演信息（自动去除首尾空格）
     * @param mainActors 主演名单
     */
    public void setLeadactors(String mainActors) {
        if (mainActors != null) {
            this.leadactors = mainActors.trim();
        } else {
            this.leadactors = null;
        }
    }

    /**
     * 获取编剧信息
     * @return 编剧姓名
     */
    public String getScreenwriter() {
        return this.screenwriter;
    }

    /**
     * 设置编剧信息（自动去除首尾空格）
     * @param writerName 编剧姓名
     */
    public void setScreenwriter(String writerName) {
        if (writerName != null) {
            this.screenwriter = writerName.trim();
        } else {
            this.screenwriter = null;
        }
    }

    /**
     * 获取海报图片路径
     * @return 图片路径
     */
    public String getPicture() {
        return this.picture;
    }

    /**
     * 设置海报图片路径（自动去除首尾空格）
     * @param imagePath 图片路径
     */
    public void setPicture(String imagePath) {
        if (imagePath != null) {
            this.picture = imagePath.trim();
        } else {
            this.picture = null;
        }
    }


    /**
     * 设置平均评分
     * @param averageRating 平均评分值
     */
    public void setAverating(double averageRating) {
        this.averating = averageRating;
    }

    /**
     * 获取平均评分
     * @return 平均评分
     */
    public Double getAverating() {
        return this.averating;
    }

    /**
     * 设置评分人数
     * @param ratingCount 评分人数
     */
    public void setNumrating(Integer ratingCount) {
        this.numrating = ratingCount;
    }

    /**
     * 获取评分人数
     * @return 评分人数
     */
    public Integer getNumrating() {
        return this.numrating;
    }

    /**
     * 获取剧情描述
     * @return 剧情描述内容
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * 设置剧情描述（自动去除首尾空格）
     * @param plotDescription 剧情描述
     */
    public void setDescription(String plotDescription) {
        if (plotDescription != null) {
            this.description = plotDescription.trim();
        } else {
            this.description = null;
        }
    }

    /**
     * 获取类型列表
     * @return 类型字符串（逗号分隔）
     */
    public String getTypelist() {
        return this.typelist;
    }

    /**
     * 设置类型列表（自动去除首尾空格）
     * @param genreList 类型列表字符串
     */
    public void setTypelist(String genreList) {
        if (genreList != null) {
            this.typelist = genreList.trim();
        } else {
            this.typelist = null;
        }
    }

    /**
     * 获取背景海报路径
     * @return 背景海报路径
     */
    public String getBackpost() {
        return this.backpost;
    }

    /**
     * 设置背景海报路径（自动去除首尾空格）
     * @param backdropPath 背景海报路径
     */
    public void setBackpost(String backdropPath) {
        if (backdropPath != null) {
            this.backpost = backdropPath.trim();
        } else {
            this.backpost = null;
        }
    }

    /**
     * 获取剧情概述
     * @return 剧情概述内容
     */
    public String getPlotsummary() {
        return this.plotsummary;
    }

    /**
     * 设置剧情概述（自动去除首尾空格）
     * @param plotOutline 剧情概述
     */
    public void setPlotsummary(String plotOutline) {
        if (plotOutline != null) {
            this.plotsummary = plotOutline.trim();
        } else {
            this.plotsummary = null;
        }
    }
    
    /**
     * 获取中文剧情简介
     * @return 中文简介内容
     */
    public String getChinesedesc() {
        return this.chinesedesc;
    }
    
    /**
     * 设置中文剧情简介（自动去除首尾空格）
     * @param chineseSummary 中文简介
     */
    public void setChinesedesc(String chineseSummary) {
        if (chineseSummary != null) {
            this.chinesedesc = chineseSummary.trim();
        } else {
            this.chinesedesc = null;
        }
    }

}