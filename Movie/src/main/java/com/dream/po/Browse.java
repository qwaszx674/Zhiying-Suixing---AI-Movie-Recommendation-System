package com.dream.po;

import java.util.Date;

/**
 * 用户浏览记录实体类
 * <p>记录用户浏览电影的历史信息</p>
 *
 * @author Movie System Team
 * @version 2.0
 */
public class Browse {

    /** 浏览记录ID */
    private Integer browseid;

    /** 用户ID */
    private Integer userid;

    /** 电影ID列表（逗号分隔格式） */
    private String movieids;

    /** 浏览时间 */
    private Date browsetime;

    /**
     * 获取浏览记录ID
     * @return 记录ID
     */
    public Integer getBrowseid() {
        return this.browseid;
    }

    /**
     * 设置浏览记录ID
     * @param recordId 记录ID
     */
    public void setBrowseid(Integer recordId) {
        this.browseid = recordId;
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
     * 获取电影ID列表（修复方法名：首字母大写，符合JavaBean规范）
     * @return 电影ID字符串
     */
    public String getMovieids() {
        return this.movieids;
    }

    /**
     * 设置电影ID列表（修复方法名：首字母大写，符合JavaBean规范）
     * @param movieIdList 电影ID列表字符串
     */
    public void setMovieids(String movieIdList) {
        this.movieids = movieIdList;
    }

    /**
     * 获取浏览时间
     * @return 浏览发生时间
     */
    public Date getBrowsetime() {
        return this.browsetime;
    }

    /**
     * 设置浏览时间
     * @param viewTime 浏览时间
     */
    public void setBrowsetime(Date viewTime) {
        this.browsetime = viewTime;
    }
}