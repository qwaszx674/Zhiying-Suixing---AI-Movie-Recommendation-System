package com.dream.po;

/**
 * 管理员实体类
 * <p>存储系统管理员的登录凭证信息</p>
 * 
 * @author Movie System Team
 * @version 2.0
 */
public class Admin {
    
    /** 管理员唯一标识ID */
    private Integer adminid;

    /** 管理员用户名 */
    private String adminname;

    /** 管理员密码（加密存储） */
    private String adminpassword;

    /**
     * 获取管理员ID
     * @return 管理员ID
     */
    public Integer getAdminid() {
        return this.adminid;
    }

    /**
     * 设置管理员ID
     * @param administratorId 管理员ID
     */
    public void setAdminid(Integer administratorId) {
        this.adminid = administratorId;
    }

    /**
     * 获取管理员用户名
     * @return 用户名
     */
    public String getAdminname() {
        return this.adminname;
    }

    /**
     * 设置管理员用户名（自动去除首尾空格）
     * @param administratorName 用户名
     */
    public void setAdminname(String administratorName) {
        if (administratorName != null) {
            this.adminname = administratorName.trim();
        } else {
            this.adminname = null;
        }
    }

    /**
     * 获取管理员密码
     * @return 密码
     */
    public String getAdminpassword() {
        return this.adminpassword;
    }

    /**
     * 设置管理员密码（自动去除首尾空格）
     * @param administratorPassword 密码
     */
    public void setAdminpassword(String administratorPassword) {
        if (administratorPassword != null) {
            this.adminpassword = administratorPassword.trim();
        } else {
            this.adminpassword = null;
        }
    }
}