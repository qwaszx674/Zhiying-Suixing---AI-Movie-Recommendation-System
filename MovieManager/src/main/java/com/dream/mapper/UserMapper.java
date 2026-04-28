package com.dream.mapper;

import com.dream.po.User;
import com.dream.po.UserExample;
import java.util.Date;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;

/**
 * ================================================
 * 用户数据访问接口
 * ================================================
 * 功能：提供用户表的 CRUD 操作及自定义查询
 * 
 * @author whk
 * @version 2.0
 * ================================================
 */
public interface UserMapper {
    
    /**
     * 根据动态条件统计用户数量
     * @param example 查询条件对象
     * @return 符合条件的记录总数
     */
    int countByExample(UserExample example);

    /**
     * 根据动态条件删除用户
     * @param example 查询条件对象
     * @return 删除的记录数
     */
    int deleteByExample(UserExample example);

    /**
     * 根据主键 ID 删除用户
     * @param userId 用户 ID
     * @return 删除的记录数
     */
    int deleteByPrimaryKey(Integer userId);

    /**
     * 插入用户记录（全字段）
     * @param record 用户对象
     * @return 影响的行数
     */
    int insert(User record);

    /**
     * 插入用户记录（选择性字段）
     * @param record 用户对象，null 字段不插入
     * @return 影响的行数
     */
    int insertSelective(User record);

    /**
     * 根据动态条件查询用户列表
     * @param example 查询条件对象
     * @return 用户列表
     */
    List<User> selectByExample(UserExample example);

    /**
     * 根据主键 ID 查询单个用户
     * @param userId 用户 ID
     * @return 用户对象
     */
    User selectByPrimaryKey(Integer userId);

    /**
     * 根据条件选择性更新用户信息
     * @param record 包含新值的用户对象
     * @param example 查询条件对象
     * @return 更新的记录数
     */
    int updateByExampleSelective(@Param("record") User record, @Param("example") UserExample example);

    /**
     * 根据条件全量更新用户信息
     * @param record 包含新值的用户对象
     * @param example 查询条件对象
     * @return 更新的记录数
     */
    int updateByExample(@Param("record") User record, @Param("example") UserExample example);

    /**
     * 根据主键选择性更新用户信息
     * @param record 包含新值的用户对象
     * @return 更新的记录数
     */
    int updateByPrimaryKeySelective(User record);

    /**
     * 根据主键全量更新用户信息
     * @param record 包含新值的用户对象
     * @return 更新的记录数
     */
    int updateByPrimaryKey(User record);

    /**
     * 自定义查询：获取用户列表（分页 + 条件）
     * @param userQuery 查询条件对象
     * @return 用户列表
     */
    List<User> selectUserList(User userQuery);
    
    /**
     * 自定义查询：统计用户数量
     * @param userQuery 查询条件对象
     * @return 用户总数
     */
    Integer selectUserListCount(User userQuery);

    // ==================== 批量操作优化 ====================

    /**
     * 批量插入用户记录
     * @param users 用户列表
     * @return 插入的记录数
     */
    @SuppressWarnings("unused")
    int batchInsert(@Param("users") List<User> users);

    /**
     * 批量更新用户信息
     * @param users 用户列表
     * @return 更新的记录数
     */
    @SuppressWarnings("unused")
    int batchUpdate(@Param("users") List<User> users);

    /**
     * 根据ID列表批量查询用户
     * @param userIds 用户ID列表
     * @return 用户列表
     */
    @SuppressWarnings("unused")
    List<User> selectByUserIds(@Param("userIds") List<Integer> userIds);

    /**
     * 批量删除用户记录
     * @param userIds 用户ID列表
     * @return 删除的记录数
     */
    @SuppressWarnings("unused")
    int batchDelete(@Param("userIds") List<Integer> userIds);

    // ==================== 登录验证功能 ====================

    /**
     * 用户名密码登录验证
     * @param username 用户名
     * @param password 密码
     * @return 用户对象（登录成功返回用户，失败返回null）
     */
    @SuppressWarnings("unused")
    User loginByUsernamePassword(@Param("username") String username, @Param("password") String password);

    /**
     * 按邮箱查询用户
     * @param email 邮箱地址
     * @return 用户对象
     */
    @SuppressWarnings("unused")
    User selectByEmail(@Param("email") String email);

    /**
     * 按用户名模糊搜索用户
     * @param keyword 关键词
     * @param limit 返回数量限制
     * @return 匹配的用户列表
     */
    @SuppressWarnings("unused")
    List<User> selectByUsernameLike(@Param("keyword") String keyword, @Param("limit") int limit);

    // ==================== 账号管理功能 ====================

    /**
     * 更新用户最后登录时间
     * @param userid 用户ID
     * @param lastLoginTime 最后登录时间
     * @return 更新的记录数
     */
    @SuppressWarnings("unused")
    int updateLastLoginTime(@Param("userid") Integer userid, @Param("lastLoginTime") Date lastLoginTime);

    /**
     * 禁用用户账号
     * @param userid 用户ID
     * @return 更新的记录数
     */
    @SuppressWarnings("unused")
    int disableUser(@Param("userid") Integer userid);

    /**
     * 启用用户账号
     * @param userid 用户ID
     * @return 更新的记录数
     */
    @SuppressWarnings("unused")
    int enableUser(@Param("userid") Integer userid);

    /**
     * 修改用户密码
     * @param userid 用户ID
     * @param newPassword 新密码
     * @return 更新的记录数
     */
    @SuppressWarnings("unused")
    int updatePassword(@Param("userid") Integer userid, @Param("newPassword") String newPassword);

    /**
     * 重置用户密码（管理员功能）
     * @param userid 用户ID
     * @param tempPassword 临时密码
     * @return 更新的记录数
     */
    @SuppressWarnings("unused")
    int resetPassword(@Param("userid") Integer userid, @Param("tempPassword") String tempPassword);

    // ==================== 安全检查功能 ====================

    /**
     * 检查用户名是否已存在
     * @param username 用户名
     * @return 存在的记录数（0表示不存在）
     */
    @SuppressWarnings("unused")
    int existsByUsername(@Param("username") String username);

    /**
     * 检查邮箱是否已注册
     * @param email 邮箱地址
     * @return 存在的记录数（0表示未注册）
     */
    @SuppressWarnings("unused")
    int existsByEmail(@Param("email") String email);

    // ==================== 统计分析功能 ====================

    /**
     * 查询最近注册的用户
     * @param days 天数范围
     * @param limit 返回数量限制
     * @return 最近注册的用户列表
     */
    @SuppressWarnings("unused")
    List<User> selectRecentRegistrations(@Param("days") int days, @Param("limit") int limit);

    /**
     * 查询活跃用户（最近登录过的用户）
     * @param days 天数范围
     * @param limit 返回数量限制
     * @return 活跃用户列表
     */
    @SuppressWarnings("unused")
    List<User> selectActiveUsers(@Param("days") int days, @Param("limit") int limit);

    /**
     * 统计指定时间范围内注册的用户数
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 用户数量
     */
    @SuppressWarnings("unused")
    int countByRegistertimeRange(@Param("startDate") Date startDate, @Param("endDate") Date endDate);

    /**
     * 统计活跃用户数
     * @param days 天数范围
     * @return 活跃用户数
     */
    @SuppressWarnings("unused")
    int countActiveUsers(@Param("days") int days);

    /**
     * 获取用户统计信息
     * @return 统计信息（总用户数、活跃用户数等）
     */
    @SuppressWarnings("unused")
    Map<String, Object> getUserStatistics();

    /**
     * 统计今日新增用户数
     * @return 今日新增用户数
     */
    @SuppressWarnings("unused")
    int countTodayNewUsers();

    /**
     * 统计本周新增用户数
     * @return 本周新增用户数
     */
    @SuppressWarnings("unused")
    int countWeekNewUsers();

    /**
     * 统计本月新增用户数
     * @return 本月新增用户数
     */
    @SuppressWarnings("unused")
    int countMonthNewUsers();

    // ==================== 高级查询功能 ====================

    /**
     * 查询指定角色的用户列表
     * @param role 角色类型
     * @return 用户列表
     */
    @SuppressWarnings("unused")
    List<User> selectByRole(@Param("role") String role);

    /**
     * 多关键词搜索用户（用户名或邮箱）
     * @param keyword 关键词
     * @param limit 返回数量限制
     * @return 匹配的用户列表
     */
    @SuppressWarnings("unused")
    List<User> searchUsers(@Param("keyword") String keyword, @Param("limit") int limit);

    /**
     * 按注册时间排序查询用户
     * @param orderBy 排序方式（"DESC" 或 "ASC"）
     * @param limit 返回数量限制
     * @return 用户列表
     */
    @SuppressWarnings("unused")
    List<User> selectOrderByRegistertime(@Param("orderBy") String orderBy, @Param("limit") int limit);

    /**
     * 查询指定时间段内注册的用户
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @param limit 返回数量限制
     * @return 用户列表
     */
    @SuppressWarnings("unused")
    List<User> selectByRegistertimeRange(@Param("startDate") Date startDate,
                                         @Param("endDate") Date endDate,
                                         @Param("limit") int limit);

    /**
     * 查询长时间未登录的用户
     * @param days 未登录天数
     * @return 用户列表
     */
    @SuppressWarnings("unused")
    List<User> selectLongTimeNoLoginUsers(@Param("days") int days);

    // ==================== 数据维护功能 ====================

    /**
     * 删除长期未活跃的用户
     * @param inactiveDays 未活跃天数
     * @return 删除的记录数
     */
    @SuppressWarnings("unused")
    int deleteInactiveUsers(@Param("inactiveDays") int inactiveDays);

    /**
     * 批量清理无效用户（未激活且超过指定天数）
     * @param inactiveDays 未活跃天数
     * @return 删除的记录数
     */
    @SuppressWarnings("unused")
    int cleanInvalidUsers(@Param("inactiveDays") int inactiveDays);

    /**
     * 导出用户数据（用于数据分析）
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 用户数据列表
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> exportUserData(@Param("startDate") Date startDate, @Param("endDate") Date endDate);
}