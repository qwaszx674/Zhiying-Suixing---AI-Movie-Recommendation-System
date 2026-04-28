package com.dream.service;

import com.dream.po.Rectab;

/**
 * 推荐表管理服务接口
 * <p>维护用户个性化推荐电影列表</p>
 * 
 * @author Movie System Team
 * @version 2.0
 */
public interface RectabService {
    
    /**
     * 根据用户ID获取推荐电影
     * @param userId 用户唯一标识
     * @return 推荐记录对象
     */
    Rectab getRectabByUserId(Integer userId);
    
    /**
     * 插入新的推荐记录
     * @param newRecommendation 推荐记录对象
     * @return 影响行数
     */
    int insert(Rectab newRecommendation);
    
    /**
     * 更新现有推荐记录
     * @param updatedRecommendation 更新后的推荐记录
     */
    void update(Rectab updatedRecommendation);
}
