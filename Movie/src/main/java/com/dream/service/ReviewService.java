package com.dream.service;

import com.dream.po.Review;

import java.util.List;

/**
 * 影评管理服务接口
 * <p>提供用户影评的查询和管理功能</p>
 * 
 * @author Movie System Team
 * @version 2.0
 */
public interface ReviewService {
    
    /**
     * 获取指定用户的所有影评记录
     * <p>用于个人中心展示用户的评论历史</p>
     * 
     * @param userId 目标用户ID
     * @return 该用户的影评列表
     */
    List<Review> getReviewListByUserId(Integer userId);
}
