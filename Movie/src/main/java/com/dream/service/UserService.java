package com.dream.service;

import com.dream.po.User;

/**
 * 用户业务逻辑接口
 * <p>提供用户管理相关的核心业务功能</p>
 * 
 * @author Movie System Team
 * @version 2.0
 */
public interface UserService {

    /**
     * 根据ID查询用户信息
     * @param userId 用户唯一标识
     * @return 用户对象，不存在返回null
     */
    User getUserById(Integer userId);

    /**
     * 更新用户密码和邮箱
     * @param userId 用户ID
     * @param newPassword 新密码（会自动MD5加密）
     * @param newEmail 新邮箱地址
     */
    void updateUser(Integer userId, String newPassword, String newEmail);
}
