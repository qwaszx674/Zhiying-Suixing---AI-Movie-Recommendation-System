package com.dream.service.impl;

import com.dream.mapper.UserMapper;
import com.dream.po.User;
import com.dream.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

/**
 * 用户业务逻辑实现类
 * <p>处理用户信息查询和更新操作</p>
 * 
 * @author Movie System Team
 * @version 2.0
 */
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userDataMapper;

    /**
     * 根据ID查询用户
     * @param userId 用户ID
     * @return 用户对象
     */
    @Override
    public User getUserById(Integer userId) {
        return userDataMapper.selectByPrimaryKey(userId);
    }

    /**
     * 更新用户密码和邮箱
     * @param userId 用户ID
     * @param plainPassword 明文密码
     * @param newEmail 新邮箱
     */
    @Override
    public void updateUser(Integer userId, String plainPassword, String newEmail) {
        // MD5 加密密码
        String encryptedPassword = DigestUtils.md5DigestAsHex(plainPassword.getBytes());
        
        // 构建部分更新对象
        User partialUpdate = new User();
        partialUpdate.setUserid(userId);
        partialUpdate.setPassword(encryptedPassword);
        partialUpdate.setEmail(newEmail);
        
        // 执行选择性更新
        userDataMapper.updateByPrimaryKeySelective(partialUpdate);
    }
}
