package com.dream.service;

import com.dream.po.Movie;

import java.util.List;

/**
 * ALS算法推荐服务接口
 * <p>基于交替最小二乘法的电影推荐系统</p>
 * 
 *
 *
 */
public interface AlsService {
    
    /**
     * 基于ALS算法为用户推荐电影
     * @param userId 用户ID
     * @return ALS推荐的电影列表
     */
    List<Movie> selectAlsMoviesByUserId(Integer userId);
}
