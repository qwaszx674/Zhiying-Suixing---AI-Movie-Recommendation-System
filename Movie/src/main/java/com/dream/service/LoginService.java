package com.dream.service;

import com.dream.common.E3Result;

/**
 * 登录认证服务接口
 * <p>处理用户身份验证和登录授权</p>
 * 
 * @author ZXL (Refactored by Movie System Team)
 * @version 2.0
 */
public interface LoginService {
    
    /**
     * 用户登录验证
     * <p>校验用户名和密码，返回登录结果</p>
     * 
     * @param userName 用户名
     * @param passWord 密码（明文）
     * @return 登录结果（成功返回用户信息，失败返回错误码）
     */
    E3Result userLogin(String userName, String passWord);
}
