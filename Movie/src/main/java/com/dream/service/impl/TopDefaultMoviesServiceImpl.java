package com.dream.service.impl;

import com.dream.mapper.TopdefaultmoviesMapper;
import com.dream.po.Movie;
import com.dream.service.TopDefaultMoviesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 默认热门电影服务实现类
 * <p>处理注册页默认电影推荐逻辑</p>
 * 
 * @author Movie System Team
 * @version 2.0
 */
@Service
public class TopDefaultMoviesServiceImpl implements TopDefaultMoviesService {
    
    @Autowired
    private TopdefaultmoviesMapper defaultMovieDataMapper;
    
    /**
     * 获取注册页默认电影
     * @return 热门电影列表
     */
    @Override
    public List<Movie> SelectRegDefaultMovie() {
        List<Movie> popularMovieList = defaultMovieDataMapper.selectRegDefaultMovie();
        return popularMovieList;
    }
}
