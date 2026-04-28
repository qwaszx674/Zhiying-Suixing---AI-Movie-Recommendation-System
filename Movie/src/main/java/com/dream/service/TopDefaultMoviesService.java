package com.dream.service;

import com.dream.po.Movie;

import java.util.List;

/**
 * 默认热门电影服务接口
 * <p>提供系统默认的热门电影排行榜</p>
 * 
 * @author Movie System Team
 * @version 2.0
 */
public interface TopDefaultMoviesService {
    
    /**
     * 查询注册页默认展示的热门电影
     * <p>用于新用户注册时选择偏好</p>
     * 
     * @return 默认热门电影列表（10部）
     */
    List<Movie> SelectRegDefaultMovie();
}
