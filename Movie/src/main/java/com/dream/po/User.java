package com.dream.po;

import java.io.Serializable;
import java.util.Date;

/**
 * 用户实体类
 * <p>对应数据库user表，存储系统用户的基本信息和账号状态</p>
 *
 * @author whk
 * @version 3.0
 */
public class User implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 用户ID（主键） */
    private Integer userid;

    /** 用户名 */
    private String username;

    /** 密码 */
    private String password;

    /** 注册时间 */
    private Date registertime;

    /** 最后登录时间 */
    private Date lastlogintime;

    /** 邮箱 */
    private String email;

    /** 用户角色（扩展字段） */
    private String role;

    /** 账号状态（扩展字段） */
    private Integer status;

    /** 用户头像路径 ✅ 我帮你加好了 */
    private String avatar;

    /**
     * 默认构造函数
     */
    public User() {
        super();
    }

    /**
     * 构造用户对象（注册时使用）
     * @param username 用户名
     * @param password 密码
     * @param email 邮箱
     */
    @SuppressWarnings("unused")
    public User(String username, String password, String email) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.registertime = new Date();
        this.status = 1;
    }

    // ---------------- 头像 GET SET ----------------
    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getUserid() {
        return userid;
    }

    public void setUserid(Integer userid) {
        this.userid = userid;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username == null ? null : username.trim();
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password == null ? null : password.trim();
    }

    public Date getRegistertime() {
        return registertime;
    }

    public void setRegistertime(Date registertime) {
        this.registertime = registertime;
    }

    public Date getLastlogintime() {
        return lastlogintime;
    }

    public void setLastlogintime(Date lastlogintime) {
        this.lastlogintime = lastlogintime;
    }

    /**
     * 获取用户角色
     * @return 角色类型
     */
    @SuppressWarnings("unused")
    public String getRole() {
        return role;
    }

    /**
     * 设置用户角色
     * @param role 角色类型
     */
    @SuppressWarnings("unused")
    public void setRole(String role) {
        this.role = role;
    }

    /**
     * 获取账号状态
     * @return 状态码
     */
    @SuppressWarnings("unused")
    public Integer getStatus() {
        return status;
    }

    /**
     * 设置账号状态
     * @param status 状态码
     */
    @SuppressWarnings("unused")
    public void setStatus(Integer status) {
        this.status = status;
    }

    // ==================== 业务增强方法 ====================

    /**
     * 验证用户数据是否有效（注册验证）
     * @return true表示数据有效
     */
    @SuppressWarnings("unused")
    public boolean isValidForRegistration() {
        return username != null && !username.trim().isEmpty()
                && password != null && password.length() >= 6
                && email != null && email.contains("@");
    }

    /**
     * 验证登录数据是否有效
     * @return true表示数据有效
     */
    @SuppressWarnings("unused")
    public boolean isValidForLogin() {
        return (username != null && !username.trim().isEmpty())
                || (email != null && !email.trim().isEmpty());
    }

    /**
     * 检查账号是否处于激活状态
     * @return true表示激活
     */
    @SuppressWarnings("unused")
    public boolean isAccountActive() {
        return status != null && status == 1;
    }

    /**
     * 检查是否为管理员
     * @return true表示管理员
     */
    @SuppressWarnings("unused")
    public boolean isAdmin() {
        return "admin".equalsIgnoreCase(role);
    }

    /**
     * 检查是否为VIP用户
     * @return true表示VIP用户
     */
    @SuppressWarnings("unused")
    public boolean isVipUser() {
        return "vip".equalsIgnoreCase(role);
    }

    /**
     * 获取脱敏后的用户名（用于显示）
     * @return 脱敏用户名
     */
    @SuppressWarnings("unused")
    public String getMaskedUsername() {
        if (username == null || username.isEmpty()) {
            return "***";
        }
        if (username.length() <= 2) {
            return username.charAt(0) + "*";
        }
        return username.charAt(0) + "***" + username.charAt(username.length() - 1);
    }

    /**
     * 获取脱敏后的邮箱（用于显示）
     * @return 脱敏邮箱
     */
    @SuppressWarnings("unused")
    public String getMaskedEmail() {
        if (email == null || email.isEmpty()) {
            return "***@***.com";
        }
        int atIndex = email.indexOf("@");
        if (atIndex <= 0) {
            return "***@***.com";
        }
        String usernamePart = email.substring(0, atIndex);
        String domain = email.substring(atIndex);
        if (usernamePart.length() <= 2) {
            return usernamePart.charAt(0) + "***" + domain;
        }
        return usernamePart.charAt(0) + "***" + usernamePart.charAt(usernamePart.length() - 1) + domain;
    }

    /**
     * 判断是否为最近注册的用户（7天内）
     * @return true表示最近注册
     */
    @SuppressWarnings("unused")
    public boolean isRecentlyRegistered() {
        if (registertime == null) return false;
        long currentTime = System.currentTimeMillis();
        long registerTime = registertime.getTime();
        long diffDays = (currentTime - registerTime) / (1000 * 60 * 60 * 24);
        return diffDays <= 7;
    }

    /**
     * 判断是否为活跃用户（最近30天有登录）
     * @return true表示活跃
     */
    @SuppressWarnings("unused")
    public boolean isActiveUser() {
        if (lastlogintime == null) return false;
        long currentTime = System.currentTimeMillis();
        long loginTime = lastlogintime.getTime();
        long diffDays = (currentTime - loginTime) / (1000 * 60 * 60 * 24);
        return diffDays <= 30;
    }

    /**
     * 更新最后登录时间
     */
    @SuppressWarnings("unused")
    public void updateLastLoginTime() {
        this.lastlogintime = new Date();
    }

    /**
     * 修改密码
     * @param newPassword 新密码
     */
    @SuppressWarnings("unused")
    public void changePassword(String newPassword) {
        if (newPassword != null && newPassword.length() >= 6) {
            this.password = newPassword.trim();
        }
    }

    /**
     * 更新邮箱
     * @param newEmail 新邮箱
     */
    @SuppressWarnings("unused")
    public void updateEmail(String newEmail) {
        if (newEmail != null && newEmail.contains("@")) {
            this.email = newEmail.trim();
        }
    }

    /**
     * 禁用账号
     */
    @SuppressWarnings("unused")
    public void disableAccount() {
        this.status = 0;
    }

    /**
     * 启用账号
     */
    @SuppressWarnings("unused")
    public void enableAccount() {
        this.status = 1;
    }

    /**
     * 重写toString方法
     * @return 字符串表示
     */
    @Override
    public String toString() {
        return "User{" +
                "userid=" + userid +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", role='" + role + '\'' +
                ", status=" + status +
                ", registertime=" + registertime +
                ", lastlogintime=" + lastlogintime +
                ", avatar='" + avatar + '\'' +
                '}';
    }

    /**
     * 重写equals方法（基于userid）
     * @param obj 比较对象
     * @return 是否相等
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        User other = (User) obj;
        if (userid == null) {
            return other.userid == null;
        }
        return userid.equals(other.userid);
    }

    /**
     * 重写hashCode方法
     * @return 哈希码
     */
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((userid == null) ? 0 : userid.hashCode());
        return result;
    }

    /**
     * 转换为简要描述
     * @return 简要描述字符串
     */
    @SuppressWarnings("unused")
    public String toBriefString() {
        return "用户[" + userid + "] " + getMaskedUsername() + " (" + getMaskedEmail() + ")";
    }
}