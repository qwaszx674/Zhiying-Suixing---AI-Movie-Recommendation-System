package com.dream.po;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * ================================================
 * 用户实体类
 * ================================================
 * 对应数据库表：user
 * 
 * @author whk
 * @version 3.0
 * ================================================
 */
public class User implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /** 用户 ID（主键） */
    private Integer userId;

    /** 用户名 */
    private String userName;

    /** 用户密码 */
    private String userPassword;

    /** 注册时间 */
    @JsonFormat(pattern="yyyy-MM-dd", timezone = "GMT+8")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    private Date registrationTime;

    /** 最后登录时间 */
    @JsonFormat(pattern="yyyy-MM-dd", timezone = "GMT+8")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    private Date lastLoginTime;

    /** 分页起始位置（非数据库字段） */
    private Integer pageStart;

    /** 每页显示条数（非数据库字段） */
    private Integer pageSize;

    /** 用户邮箱 */
    private String userEmail;

    /** 用户角色（扩展字段） */
    private String userRole;

    /** 账号状态（扩展字段） */
    private Integer accountStatus;

    /**
     * 默认构造函数
     */
    public User() {
        super();
    }

    /**
     * 构造用户对象（注册时使用）
     * @param userName 用户名
     * @param userPassword 密码
     * @param userEmail 邮箱
     */
    @SuppressWarnings("unused")
    public User(String userName, String userPassword, String userEmail) {
        this.userName = userName;
        this.userPassword = userPassword;
        this.userEmail = userEmail;
        this.registrationTime = new Date();
        this.accountStatus = 1;
    }

    /**
     * 构造用户对象（完整字段）
     * @param userId 用户ID
     * @param userName 用户名
     * @param userPassword 密码
     * @param userEmail 邮箱
     * @param registrationTime 注册时间
     * @param lastLoginTime 最后登录时间
     * @param userRole 角色
     * @param accountStatus 状态
     */
    @SuppressWarnings("unused")
    public User(Integer userId, String userName, String userPassword, String userEmail,
                Date registrationTime, Date lastLoginTime, String userRole, Integer accountStatus) {
        this.userId = userId;
        this.userName = userName;
        this.userPassword = userPassword;
        this.userEmail = userEmail;
        this.registrationTime = registrationTime;
        this.lastLoginTime = lastLoginTime;
        this.userRole = userRole;
        this.accountStatus = accountStatus;
    }

    /**
     * 获取用户邮箱
     * @return 邮箱地址
     */
    public String getEmail() {
        return userEmail;
    }

    /**
     * 设置用户邮箱
     * @param userEmail 邮箱地址
     */
    public void setEmail(String userEmail) {
        this.userEmail = userEmail;
    }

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
     * 获取用户 ID
     * @return 用户 ID
     */
    public Integer getUserid() {
        return userId;
    }

    /**
     * 设置用户 ID
     * @param userId 用户 ID
     */
    public void setUserid(Integer userId) {
        this.userId = userId;
    }

    /**
     * 获取用户名
     * @return 用户名
     */
    public String getUsername() {
        return userName;
    }

    /**
     * 设置用户名
     * @param userName 用户名（去除首尾空格）
     */
    public void setUsername(String userName) {
        this.userName = userName == null ? null : userName.trim();
    }

    /**
     * 获取用户密码
     * @return 密码
     */
    public String getPassword() {
        return userPassword;
    }

    /**
     * 设置用户密码
     * @param userPassword 密码（去除首尾空格）
     */
    public void setPassword(String userPassword) {
        this.userPassword = userPassword == null ? null : userPassword.trim();
    }

    /**
     * 获取注册时间
     * @return 注册日期
     */
    public Date getRegistertime() {
        return registrationTime;
    }

    /**
     * 设置注册时间
     * @param registrationTime 注册日期
     */
    public void setRegistertime(Date registrationTime) {
        this.registrationTime = registrationTime;
    }

    /**
     * 获取最后登录时间
     * @return 最后登录日期
     */
    public Date getLastlogintime() {
        return lastLoginTime;
    }

    /**
     * 设置最后登录时间
     * @param lastLoginTime 最后登录日期
     */
    public void setLastlogintime(Date lastLoginTime) {
        this.lastLoginTime = lastLoginTime;
    }

    /**
     * 获取用户角色
     * @return 角色类型
     */
    @SuppressWarnings("unused")
    public String getUserRole() {
        return userRole;
    }

    /**
     * 设置用户角色
     * @param userRole 角色类型
     */
    @SuppressWarnings("unused")
    public void setUserRole(String userRole) {
        this.userRole = userRole;
    }

    /**
     * 获取账号状态
     * @return 状态码
     */
    @SuppressWarnings("unused")
    public Integer getAccountStatus() {
        return accountStatus;
    }

    /**
     * 设置账号状态
     * @param accountStatus 状态码
     */
    @SuppressWarnings("unused")
    public void setAccountStatus(Integer accountStatus) {
        this.accountStatus = accountStatus;
    }

    // ==================== 业务增强方法 ====================

    /**
     * 验证用户数据是否有效（注册验证）
     * @return true表示数据有效
     */
    @SuppressWarnings("unused")
    public boolean isValidForRegistration() {
        return userName != null && !userName.trim().isEmpty()
            && userPassword != null && userPassword.length() >= 6
            && userEmail != null && userEmail.contains("@");
    }

    /**
     * 验证登录数据是否有效
     * @return true表示数据有效
     */
    @SuppressWarnings("unused")
    public boolean isValidForLogin() {
        return (userName != null && !userName.trim().isEmpty())
            || (userEmail != null && !userEmail.trim().isEmpty());
    }

    /**
     * 检查账号是否处于激活状态
     * @return true表示激活
     */
    @SuppressWarnings("unused")
    public boolean isAccountActive() {
        return accountStatus != null && accountStatus == 1;
    }

    /**
     * 检查是否为管理员
     * @return true表示管理员
     */
    @SuppressWarnings("unused")
    public boolean isAdmin() {
        return "admin".equalsIgnoreCase(userRole);
    }

    /**
     * 检查是否为VIP用户
     * @return true表示VIP用户
     */
    @SuppressWarnings("unused")
    public boolean isVipUser() {
        return "vip".equalsIgnoreCase(userRole);
    }

    /**
     * 获取脱敏后的用户名（用于显示）
     * @return 脱敏用户名
     */
    @SuppressWarnings("unused")
    public String getMaskedUsername() {
        if (userName == null || userName.isEmpty()) {
            return "***";
        }
        if (userName.length() <= 2) {
            return userName.charAt(0) + "*";
        }
        return userName.charAt(0) + "***" + userName.charAt(userName.length() - 1);
    }

    /**
     * 获取脱敏后的邮箱（用于显示）
     * @return 脱敏邮箱
     */
    @SuppressWarnings("unused")
    public String getMaskedEmail() {
        if (userEmail == null || userEmail.isEmpty()) {
            return "***@***.com";
        }
        int atIndex = userEmail.indexOf("@");
        if (atIndex <= 0) {
            return "***@***.com";
        }
        String username = userEmail.substring(0, atIndex);
        String domain = userEmail.substring(atIndex);
        if (username.length() <= 2) {
            return username.charAt(0) + "***" + domain;
        }
        return username.charAt(0) + "***" + username.charAt(username.length() - 1) + domain;
    }

    /**
     * 判断是否为最近注册的用户（7天内）
     * @return true表示最近注册
     */
    @SuppressWarnings("unused")
    public boolean isRecentlyRegistered() {
        if (registrationTime == null) return false;
        long currentTime = System.currentTimeMillis();
        long registerTime = registrationTime.getTime();
        long diffDays = (currentTime - registerTime) / (1000 * 60 * 60 * 24);
        return diffDays <= 7;
    }

    /**
     * 判断是否为活跃用户（最近30天有登录）
     * @return true表示活跃
     */
    @SuppressWarnings("unused")
    public boolean isActiveUser() {
        if (lastLoginTime == null) return false;
        long currentTime = System.currentTimeMillis();
        long loginTime = lastLoginTime.getTime();
        long diffDays = (currentTime - loginTime) / (1000 * 60 * 60 * 24);
        return diffDays <= 30;
    }

    /**
     * 更新最后登录时间
     */
    @SuppressWarnings("unused")
    public void updateLastLoginTime() {
        this.lastLoginTime = new Date();
    }

    /**
     * 修改密码
     * @param newPassword 新密码
     */
    @SuppressWarnings("unused")
    public void changePassword(String newPassword) {
        if (newPassword != null && newPassword.length() >= 6) {
            this.userPassword = newPassword.trim();
        }
    }

    /**
     * 更新邮箱
     * @param newEmail 新邮箱
     */
    @SuppressWarnings("unused")
    public void updateEmail(String newEmail) {
        if (newEmail != null && newEmail.contains("@")) {
            this.userEmail = newEmail.trim();
        }
    }

    /**
     * 禁用账号
     */
    @SuppressWarnings("unused")
    public void disableAccount() {
        this.accountStatus = 0;
    }

    /**
     * 启用账号
     */
    @SuppressWarnings("unused")
    public void enableAccount() {
        this.accountStatus = 1;
    }

    /**
     * 重写toString方法
     * @return 字符串表示
     */
    @Override
    public String toString() {
        return "User{" +
               "userId=" + userId +
               ", userName='" + userName + '\'' +
               ", userEmail='" + userEmail + '\'' +
               ", userRole='" + userRole + '\'' +
               ", accountStatus=" + accountStatus +
               ", registrationTime=" + registrationTime +
               ", lastLoginTime=" + lastLoginTime +
               '}';
    }

    /**
     * 重写equals方法（基于userId）
     * @param obj 比较对象
     * @return 是否相等
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        User other = (User) obj;
        if (userId == null) {
            return other.userId == null;
        }
        return userId.equals(other.userId);
    }

    /**
     * 重写hashCode方法
     * @return 哈希码
     */
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((userId == null) ? 0 : userId.hashCode());
        return result;
    }

    /**
     * 转换为简要描述
     * @return 简要描述字符串
     */
    @SuppressWarnings("unused")
    public String toBriefString() {
        return "用户[" + userId + "] " + getMaskedUsername() + " (" + getMaskedEmail() + ")";
    }
}