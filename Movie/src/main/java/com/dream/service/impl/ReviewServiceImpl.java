package com.dream.service.impl;

import com.dream.mapper.ReviewMapper;
import com.dream.po.Review;
import com.dream.po.ReviewExample;
import com.dream.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

/**
 * 影评管理服务实现类
 * <p>处理用户影评的数据库查询操作</p>
 * 
 * @author Movie System Team
 * @version 2.0
 */
@Service
public class ReviewServiceImpl implements ReviewService {

    @Autowired
    private ReviewMapper reviewQueryMapper;

    /**
     * 查询用户的所有影评
     * @param targetUserId 目标用户ID
     * @return 影评列表（按时间倒序）
     */
    @Override
    public List<Review> getReviewListByUserId(Integer targetUserId) {
        ReviewExample userReviewsQuery = new ReviewExample();
        ReviewExample.Criteria userFilter = userReviewsQuery.createCriteria();
        userFilter.andUseridEqualTo(targetUserId);
        
        List<Review> userReviewList = reviewQueryMapper.selectByExample(userReviewsQuery);
        
        return userReviewList != null ? userReviewList : Collections.emptyList();
    }
}
