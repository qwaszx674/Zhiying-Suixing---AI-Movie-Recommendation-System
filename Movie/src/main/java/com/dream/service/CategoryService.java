package com.dream.service;

import com.dream.common.E3Result;

/**
 * 电影分类服务接口
 * <p>提供电影分类标签的查询功能</p>
 * 
 * @author Movie System Team
 * @version 2.0
 */
public interface CategoryService {
    
    /**
     * 获取所有电影分类标签
     * @return 分类列表
     */
    E3Result GetAllCategory();
}
