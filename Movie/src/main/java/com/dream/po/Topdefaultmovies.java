package com.dream.po;

/**
 * 默认热门电影实体类
 * <p>存储系统默认的热门电影排行榜数据</p>
 * 
 * @author Movie System Team
 * @version 2.0
 */
public class Topdefaultmovies {
    
    /** 记录序号ID */
    private Integer id;
    
    /** 电影ID */
    private Integer movieid;
    
    /** 电影名称 */
    private String moviename;

    /**
     * 默认构造函数
     */
    public Topdefaultmovies() {
    }

    /**
     * 获取记录ID
     * @return 记录ID
     */
    public Integer getId() {
        return this.id;
    }

    /**
     * 设置记录ID
     * @param recordId 记录ID
     */
    public void setId(Integer recordId) {
        this.id = recordId;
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
     * @param filmId 电影ID
     */
    public void setMovieid(Integer filmId) {
        this.movieid = filmId;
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
     * @param movieTitle 电影名称
     */
    public void setMoviename(String movieTitle) {
        if (movieTitle != null) {
            this.moviename = movieTitle.trim();
        } else {
            this.moviename = null;
        }
    }
}
