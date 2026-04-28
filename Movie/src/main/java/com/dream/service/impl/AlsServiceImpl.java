package com.dream.service.impl;

import com.dream.mapper.AlstabMapper;
import com.dream.mapper.MovieMapper;
import com.dream.po.AlstabExample;
import com.dream.po.Movie;
import com.dream.service.AlsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * ALS算法推荐服务实现类
 * <p>基于用户历史评分数据生成推荐列表</p>
 *
 * @author ZXL (Refactored by Movie System Team)
 * @version 2.0
 */
@Service
public class AlsServiceImpl implements AlsService {

    @Autowired
    private MovieMapper movieRetrievalMapper;

    @Autowired
    private AlstabMapper alsPredictionMapper;

    /**
     * 获取ALS算法推荐结果
     * @param targetUserId 目标用户ID
     * @return 推荐电影列表
     */
    @Override
    public List<Movie> selectAlsMoviesByUserId(Integer targetUserId) {
        AlstabExample alsQuery = new AlstabExample();
        AlstabExample.Criteria userFilter = alsQuery.createCriteria();
        userFilter.andUseridEqualTo(targetUserId);

        List<Integer> predictedMovieIds = alsPredictionMapper.selectAlsByExampleStr(alsQuery);
        List<Movie> recommendedMovieList = new ArrayList<>();

        for (Integer predictedMovieId : predictedMovieIds) {
            Movie retrievedMovie = movieRetrievalMapper.selectByPrimaryKey(predictedMovieId);
            if (retrievedMovie != null) {
                recommendedMovieList.add(retrievedMovie);
            }
        }

        return recommendedMovieList;
    }
}
