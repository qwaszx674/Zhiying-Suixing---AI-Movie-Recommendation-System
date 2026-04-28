package com.dream.service;

import com.dream.po.Browse;

/**
 * 用户浏览/收藏记录服务接口
 * 处理用户收藏电影的增删改查逻辑
 * @author Movie System Team
 * @version 2.0
 */
public interface BrowseService {

    /**
     * 根据用户ID查询浏览/收藏记录
     * @param userId 用户ID
     * @return 浏览/收藏记录实体，无记录则返回null
     */
    Browse getBrowseByUserId(Integer userId);

    /**
     * 新增用户收藏记录
     * @param browse 收藏记录实体（需包含userid、movieids）
     */
    void insert(Browse browse);

    /**
     * 更新用户收藏记录
     * @param browse 收藏记录实体（需包含userid、movieids）
     */
    void update(Browse browse);
}