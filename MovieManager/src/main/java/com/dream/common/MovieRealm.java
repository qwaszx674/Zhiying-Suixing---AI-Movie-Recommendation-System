package com.dream.common;

import com.dream.mapper.AdminMapper;
import com.dream.po.Admin;
import com.dream.po.AdminExample;
import org.apache.shiro.authc.*;
import org.apache.shiro.authz.AuthorizationInfo;
import org.apache.shiro.authz.SimpleAuthorizationInfo;
import org.apache.shiro.realm.AuthorizingRealm;
import org.apache.shiro.subject.PrincipalCollection;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * ================================================
 * Shiro 安全认证与授权领域类（后台管理系统）
 * ================================================
 *
 * 功能：
 * - 管理员登录认证（用户名密码验证）
 * - 角色权限授权（admin/user 角色分配）
 * - 与 Apache Shiro 框架集成
 * 
 * 认证流程：
 * 1. 用户提交用户名密码 → UsernamePasswordToken
 * 2. Shiro 调用 doGetAuthenticationInfo()
 * 3. 查询数据库验证管理员账户
 * 4. 返回认证信息或 null（失败）
 * 
 * 授权流程：
 * 1. 已认证用户访问受保护资源
 * 2. Shiro 调用 doGetAuthorizationInfo()
 * 3. 根据 admin.role 字段分配角色
 * 4. 返回角色集合（admin 或 user）
 * 
 * 角色说明：
 * - admin (role=0): 超级管理员，拥有所有权限
 * - user  (role=1): 普通用户，仅基础权限
 * 
 * @author 309
 *
 * ================================================
 */
public class MovieRealm extends AuthorizingRealm{

    /** 管理员数据访问接口（由 Spring 自动注入） */
    @Autowired
    private AdminMapper adminDataMapper;
    
    /**
     * 设置管理员数据访问接口
     * @param adminDataMapper 管理员 Mapper
     */
    public void setAdminMapper(AdminMapper adminDataMapper) {
        this.adminDataMapper = adminDataMapper;
    }

    /**
     * 授权处理：获取用户的角色和权限信息
     * <p>当已认证用户访问需要权限的资源时触发</p>
     * 
     * @param principalCollection 主体集合（包含认证信息）
     * @return 授权信息（角色、权限）
     */
    @Override
    protected AuthorizationInfo doGetAuthorizationInfo(PrincipalCollection principalCollection) {
        // 从主体集合中获取管理员对象
        Admin adminUser = (Admin)principalCollection.getPrimaryPrincipal();
        
        // 创建简单授权信息对象
        SimpleAuthorizationInfo authorizationInfo = new SimpleAuthorizationInfo();
        
        // 角色集合（使用 Set 避免重复）
        Set<String> roleSet = new HashSet<String>();
        
        // 根据 role 字段分配角色
        // 0 = 超级管理员（admin）
        // 1 = 普通用户（user）
        if (0 == adminUser.getRole()) {
            roleSet.add("admin");
        } else {
            roleSet.add("user");
        }
        
        // 将角色集合设置到授权信息中
        authorizationInfo.setRoles(roleSet);

        return authorizationInfo;
    }

    /**
     * 认证处理：验证管理员用户名和密码
     * <p>当用户提交登录表单时触发</p>
     * 
     * @param authenticationToken 认证令牌（包含用户名密码）
     * @return 认证信息对象，验证失败返回 null
     * @throws AuthenticationException 认证异常
     */
    @Override
    protected AuthenticationInfo doGetAuthenticationInfo(AuthenticationToken authenticationToken) throws AuthenticationException {

        System.out.println("----执行了认证方法----");
        
        // 将令牌转换为用户名密码令牌
        UsernamePasswordToken loginToken = (UsernamePasswordToken) authenticationToken;
        String inputAdminName = loginToken.getUsername();
        
        // 构建查询条件：根据管理员名查询
        AdminExample queryExample = new AdminExample();
        AdminExample.Criteria queryCriteria = queryExample.createCriteria();
        queryCriteria.andAdminnameEqualTo(inputAdminName);
        
        // 执行数据库查询
        List<Admin> adminList = adminDataMapper.selectByExample(queryExample);

        // 验证：用户不存在则返回 null（登录失败）
        if (adminList == null || adminList.size() == 0) {
            return null;
        }
        
        // 获取管理员对象
        Admin foundAdmin = adminList.get(0);
        
        // 创建认证信息对象
        // 参数：主体对象、数据库密码、领域名称
        SimpleAuthenticationInfo authenticationInfo = new SimpleAuthenticationInfo(
            foundAdmin, 
            foundAdmin.getAdminpassword(), 
            this.getName()
        );
        
        return authenticationInfo;
    }
}
