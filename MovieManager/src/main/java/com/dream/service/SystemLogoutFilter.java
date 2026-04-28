package com.dream.service;

import org.apache.shiro.session.SessionException;
import org.apache.shiro.subject.Subject;
import org.apache.shiro.web.filter.authc.LogoutFilter;
import org.springframework.stereotype.Service;

import javax.servlet.ServletContext;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

/**
 * ================================================
 * Shiro 自定义登出过滤器
 * ================================================
 * 功能：处理管理员退出登录的逻辑
 * 
 * @author whk
 * ================================================
 */
@Service
public class SystemLogoutFilter extends LogoutFilter{

    /**
     * 登出前处理方法
     * <p>执行用户会话清理和重定向</p>
     * 
     * @param servletRequest Servlet 请求对象
     * @param servletResponse Servlet 响应对象
     * @return false（阻止后续过滤器执行）
     * @throws Exception 会话异常
     */
    @Override
    protected boolean preHandle(ServletRequest servletRequest, ServletResponse servletResponse) throws Exception {

        // 1. 获取当前主体对象
        Subject currentUser = getSubject(servletRequest, servletResponse);
        
        // 2. 获取重定向 URL
        String targetRedirectUrl = getRedirectUrl(servletRequest, servletResponse, currentUser);
        
        // 3. 执行登出操作，清除会话
        try {
            currentUser.logout();
        } catch (SessionException sessionException){
            sessionException.printStackTrace();
        }
        
        // 4. 执行重定向
        issueRedirect(servletRequest, servletResponse, targetRedirectUrl);
        
        return false;
    }
}
