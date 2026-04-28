package com.dream.po;

/**
 * ================================================
 * 管理员实体类
 * ================================================
 * 对应数据库表：admin
 * 
 * @author whk
 * ================================================
 */
public class Admin {
    
    /** 管理员 ID（主键） */
    private Integer adminId;

    /** 管理员用户名 */
    private String adminName;

    /** 管理员密码 */
    private String adminPassword;

    /** 角色标识（0=超级管理员，1=普通用户） */
    private Integer roleCode;

    /** 分页起始位置（非数据库字段） */
    private Integer pageStart;

    /** 每页显示条数（非数据库字段） */
    private Integer pageSize;

    /**
     * 获取分页起始位置
     * @return 起始位置
     */
    public Integer getStart() {
        return pageStart;
    }

    /**
     * 设置分页起始位置
     * @param pageStart 起始位置
     */
    public void setStart(Integer pageStart) {
        this.pageStart = pageStart;
    }

    /**
     * 获取每页显示条数
     * @return 每页大小
     */
    public Integer getRows() {
        return pageSize;
    }

    /**
     * 设置每页显示条数
     * @param pageSize 每页大小
     */
    public void setRows(Integer pageSize) {
        this.pageSize = pageSize;
    }

    /**
     * 获取角色标识
     * @return 角色代码
     */
    public Integer getRole() {
        return roleCode;
    }

    /**
     * 设置角色标识
     * @param roleCode 角色代码
     */
    public void setRole(Integer roleCode) {
        this.roleCode = roleCode;
    }

    /**
     * 获取管理员 ID
     * @return 管理员 ID
     */
    public Integer getAdminid() {
        return adminId;
    }

    /**
     * 设置管理员 ID
     * @param adminId 管理员 ID
     */
    public void setAdminid(Integer adminId) {
        this.adminId = adminId;
    }

    /**
     * 获取管理员用户名
     * @return 用户名
     */
    public String getAdminname() {
        return adminName;
    }

    /**
     * 设置管理员用户名
     * @param adminName 用户名（去除首尾空格）
     */
    public void setAdminname(String adminName) {
        this.adminName = adminName == null ? null : adminName.trim();
    }

    /**
     * 获取管理员密码
     * @return 密码
     */
    public String getAdminpassword() {
        return adminPassword;
    }

    /**
     * 设置管理员密码
     * @param adminPassword 密码（去除首尾空格）
     */
    public void setAdminpassword(String adminPassword) {
        this.adminPassword = adminPassword == null ? null : adminPassword.trim();
    }
}