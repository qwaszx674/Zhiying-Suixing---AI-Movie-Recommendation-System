package com.dream.po;

import java.io.Serializable;
import java.util.Date;

/**
 * 电影评论实体类
 *
 * @author Movie System Team
 * @version 1.0
 */
public class MovieComment implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer id;
    private Integer movieId;
    private Integer userId;
    private String content;
    private Date createTime;

    private String username;

    public MovieComment() {
    }

    public MovieComment(Integer movieId, Integer userId, String content) {
        this.movieId = movieId;
        this.userId = userId;
        this.content = content;
        this.createTime = new Date();
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getMovieId() {
        return movieId;
    }

    public void setMovieId(Integer movieId) {
        this.movieId = movieId;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    @Override
    public String toString() {
        return "MovieComment{" +
                "id=" + id +
                ", movieId=" + movieId +
                ", userId=" + userId +
                ", content='" + content + '\'' +
                ", createTime=" + createTime +
                ", username='" + username + '\'' +
                '}';
    }
}
