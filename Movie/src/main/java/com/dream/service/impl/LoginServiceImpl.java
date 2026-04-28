package com.dream.service.impl;

import com.dream.common.E3Result;
import com.dream.mapper.UserMapper;
import com.dream.po.User;
import com.dream.po.UserExample;
import com.dream.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.util.List;

/**
 * 登录认证服务实现类
 * <p>处理用户登录验证逻辑</p>
 * 
 * @author ZXL (Refactored by Movie System Team)
 * @version 2.0
 */
@Service
public class LoginServiceImpl implements LoginService {

    @Autowired
    private UserMapper userAuthenticationMapper;

    /**
     * 用户登录验证
     * @param loginUsername 登录用户名
     * @param loginPassword 登录密码
     * @return 登录结果
     */
    @Override
    public E3Result userLogin(String loginUsername, String loginPassword) {
        // 构建查询条件
        UserExample queryCondition = new UserExample();
        UserExample.Criteria condition = queryCondition.createCriteria();
        condition.andUsernameEqualTo(loginUsername);
        
        // 执行数据库查询
        List<User> matchedUsers = userAuthenticationMapper.selectByExample(queryCondition);
        
        // 验证用户是否存在
        if (matchedUsers == null || matchedUsers.isEmpty()) {
            return E3Result.build(400, "用户名或密码错误");
        }
        
        User foundUser = matchedUsers.get(0);
        if (foundUser == null) {
            return E3Result.build(400, "用户不存在");
        }
        
        // 验证密码（MD5对比）
        String encryptedInputPwd = DigestUtils.md5DigestAsHex(loginPassword.getBytes());
        String storedPassword = foundUser.getPassword();
        
        if (storedPassword == null || !encryptedInputPwd.equals(storedPassword)) {
            return E3Result.build(400, "用户名或密码错误");
        }
        
        // 登录成功，返回用户信息
        return E3Result.ok(foundUser);
    }
}
