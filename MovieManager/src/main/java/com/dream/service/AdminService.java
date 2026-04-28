package com.dream.service;

import com.dream.common.E3Result;
import com.dream.common.Page;
import com.dream.po.Admin;

/**
 * ================================================
 * 管理员业务逻辑接口
 * ================================================
 * 功能：管理员登录认证及账户管理
 * 
 * @author whk
 * ================================================
 */
public interface AdminService {
    
    /**
     * 管理员登录验证
     * @param adminName 管理员用户名
     * @param adminPassword 管理员密码
     * @return 统一响应结果（包含管理员信息）
     */
    E3Result performAdminLogin(String adminName, String adminPassword);
    
    /**
     * 分页查询管理员列表
     * @param currentPage 当前页码
     * @param pageSize 每页显示条数
     * @param searchUsername 搜索的用户名
     * @return 分页结果对象
     */
    public Page<Admin> getAdminPageList(Integer currentPage, Integer pageSize, String searchUsername);
    
    /**
     * 删除指定管理员
     * @param adminId 管理员 ID
     */
    public void removeAdmin(Integer adminId);
    
    /**
     * 根据 ID 查询管理员信息
     * @param adminId 管理员 ID
     * @return 管理员对象
     */
    public Admin queryAdminById(Integer adminId);
    
    /**
     * 更新管理员信息
     * @param adminObject 管理员对象
     */
    public void modifyAdminInfo(Admin adminObject);
    
    /**
     * 新增管理员账户
     * @param adminObject 管理员对象
     */
    public void createAdminAccount(Admin adminObject);
}
