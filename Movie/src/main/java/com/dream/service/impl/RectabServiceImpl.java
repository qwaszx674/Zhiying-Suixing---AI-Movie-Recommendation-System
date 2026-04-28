package com.dream.service.impl;

import com.dream.mapper.RectabMapper;
import com.dream.po.Rectab;
import com.dream.po.RectabExample;
import com.dream.service.RectabService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 推荐表管理服务实现类
 * <p>处理用户推荐电影列表的增删改查</p>
 * 
 * @author Movie System Team
 * @version 2.0
 */
@Service
public class RectabServiceImpl implements RectabService {
    
    @Autowired
    private RectabMapper recommendationDataMapper;

    /**
     * 查询用户的推荐记录
     * @param targetUserId 目标用户ID
     * @return 推荐记录对象
     */
    @Override
    public Rectab getRectabByUserId(Integer targetUserId) {
        RectabExample recommendationQuery = new RectabExample();
        RectabExample.Criteria userFilter = recommendationQuery.createCriteria();
        userFilter.andUseridEqualTo(targetUserId);
        
        List<Rectab> recommendationList = recommendationDataMapper.selectByExample(recommendationQuery);
        
        if (recommendationList != null && !recommendationList.isEmpty()) {
            return recommendationList.get(0);
        }
        
        return null;
    }

    /**
     * 插入新的推荐记录
     * @param newRecommendation 新推荐记录
     * @return 插入行数
     */
    @Override
    public int insert(Rectab newRecommendation) {
        return recommendationDataMapper.insert(newRecommendation);
    }

    /**
     * 更新推荐记录
     * @param updatedRecommendation 更新后的记录
     */
    @Override
    public void update(Rectab updatedRecommendation) {
        recommendationDataMapper.update(updatedRecommendation);
    }
}
