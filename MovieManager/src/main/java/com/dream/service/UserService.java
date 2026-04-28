package com.dream.service;

import com.dream.common.Page;
import com.dream.po.User;

/**
 * ================================================
 * 用户业务逻辑接口
 * ================================================
 * 功能：用户信息管理（增删改查）
 * 
 * @author whk
 * ================================================
 */
public interface UserService {

    /**
     * 分页查询用户列表
     * @param currentPage 当前页码
     * @param pageSize 每页显示条数
     * @param searchUsername 搜索的用户名
     * @return 分页结果对象
     */
    public Page<User> getUserPageList(Integer currentPage, Integer pageSize, String searchUsername);
    
    /**
     * 删除指定用户（含关联数据）
     * @param userId 用户 ID
     */
    public void removeUserWithRelations(Integer userId);
    
    /**
     * 根据 ID 查询用户信息
     * @param userId 用户 ID
     * @return 用户对象
     */
    public User queryUserById(Integer userId);
    
    /**
     * 更新用户信息
     * @param userObject 用户对象
     */
    public void modifyUserInfo(User userObject);
    
    /**
     * 新增用户账户
     * @param userObject 用户对象
     */
    public void createUserAccount(User userObject);
}
