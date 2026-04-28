package com.dream.mapper;

import com.dream.po.Admin;
import com.dream.po.AdminExample;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 管理员数据访问接口
 * <p>提供管理员表的 CRUD 操作、登录验证、安全管理等功能</p>
 *
 * @author whk
 * @version 3.0
 */
public interface AdminMapper {

    /**
     * 根据动态条件统计管理员数量
     * @param example 查询条件对象
     * @return 符合条件的管理员总数
     */
    int countByExample(AdminExample example);

    /**
     * 根据动态条件删除管理员
     * @param example 查询条件对象
     * @return 删除的记录数
     */
    int deleteByExample(AdminExample example);

    /**
     * 根据主键ID删除管理员
     * @param adminid 管理员ID
     * @return 删除的记录数
     */
    int deleteByPrimaryKey(Integer adminid);

    /**
     * 批量删除管理员记录
     * @param adminIds 管理员ID列表
     * @return 删除的记录数
     */
    @SuppressWarnings("unused")
    int batchDelete(@Param("adminIds") List<Integer> adminIds);

    /**
     * 插入管理员记录（全字段）
     * @param record 管理员对象
     * @return 影响的行数
     */
    int insert(Admin record);

    /**
     * 插入管理员记录（选择性字段）
     * @param record 管理员对象，null字段不插入
     * @return 影响的行数
     */
    int insertSelective(Admin record);

    /**
     * 批量插入管理员记录
     * @param admins 管理员列表
     * @return 影响的行数
     */
    @SuppressWarnings("unused")
    int batchInsert(@Param("admins") List<Admin> admins);

    /**
     * 根据动态条件查询管理员列表
     * @param example 查询条件对象
     * @return 管理员列表
     */
    List<Admin> selectByExample(AdminExample example);

    /**
     * 根据主键ID查询单个管理员
     * @param adminid 管理员ID
     * @return 管理员对象
     */
    Admin selectByPrimaryKey(Integer adminid);

    /**
     * 根据条件选择性更新管理员信息
     * @param record 包含新值的管理员对象
     * @param example 查询条件对象
     * @return 更新的记录数
     */
    int updateByExampleSelective(@Param("record") Admin record, @Param("example") AdminExample example);

    /**
     * 根据条件全量更新管理员信息
     * @param record 包含新值的管理员对象
     * @param example 查询条件对象
     * @return 更新的记录数
     */
    int updateByExample(@Param("record") Admin record, @Param("example") AdminExample example);

    /**
     * 根据主键选择性更新管理员信息
     * @param record 包含新值的管理员对象
     * @return 更新的记录数
     */
    int updateByPrimaryKeySelective(Admin record);

    /**
     * 根据主键全量更新管理员信息
     * @param record 包含新值的管理员对象
     * @return 更新的记录数
     */
    int updateByPrimaryKey(Admin record);

    /**
     * 批量更新管理员信息
     * @param admins 管理员列表
     * @return 影响的行数
     */
    @SuppressWarnings("unused")
    int batchUpdate(@Param("admins") List<Admin> admins);

    /**
     * 管理员登录验证（用户名+密码）
     * @param username 用户名
     * @param password 密码
     * @return 管理员对象（登录成功返回管理员，失败返回null）
     */
    Admin loginByUsernamePassword(@Param("username") String username, @Param("password") String password);

    /**
     * 按用户名精确查询管理员
     * @param username 用户名
     * @return 管理员对象
     */
    Admin selectByUsername(@Param("username") String username);

    /**
     * 按用户名模糊搜索管理员
     * @param keyword 关键词
     * @param limit 返回数量限制
     * @return 匹配的管理员列表
     */
    List<Admin> selectByUsernameLike(@Param("keyword") String keyword, @Param("limit") int limit);

    /**
     * 检查用户名是否已存在
     * @param username 用户名
     * @return 存在的记录数（0表示不存在）
     */
    int existsByUsername(@Param("username") String username);

    /**
     * 修改管理员密码
     * @param adminid 管理员ID
     * @param newPassword 新密码
     * @return 更新的记录数
     */
    int updatePassword(@Param("adminid") Integer adminid, @Param("newPassword") String newPassword);

    /**
     * 验证原密码是否正确
     * @param adminid 管理员ID
     * @param oldPassword 原密码
     * @return 正确返回1，错误返回0
     */
    int verifyOldPassword(@Param("adminid") Integer adminid, @Param("oldPassword") String oldPassword);

    /**
     * 获取所有管理员列表
     * @param limit 返回数量限制
     * @return 管理员列表
     */
    List<Admin> selectAllAdmins(@Param("limit") int limit);

    /**
     * 统计管理员总数
     * @return 管理员总数
     */
    int countAllAdmins();

    /**
     * 禁用管理员账号（软删除）
     * @param adminid 管理员ID
     * @return 更新的记录数
     */
    int disableAdmin(@Param("adminid") Integer adminid);

    /**
     * 启用管理员账号
     * @param adminid 管理员ID
     * @return 更新的记录数
     */
    int enableAdmin(@Param("adminid") Integer adminid);

    /**
     * 检查管理员是否存在
     * @param adminid 管理员ID
     * @return 存在返回1，不存在返回0
     */
    int existsByAdminId(@Param("adminid") Integer adminid);

    /**
     * 分页查询管理员列表
     * @param admin 查询条件对象（包含分页参数）
     * @return 管理员列表
     */
    List<Admin> selectAdminList(Admin admin);

    /**
     * 统计符合条件的管理员数量
     * @param admin 查询条件对象
     * @return 管理员数量
     */
    int selectAdminListCount(Admin admin);

    // ==================== 增强查询方法 ====================

    /**
     * 根据角色权限查询管理员列表
     * @param role 角色类型
     * @param limit 返回数量限制
     * @return 管理员列表
     */
    List<Admin> selectByRole(@Param("role") String role, @Param("limit") Integer limit);

    /**
     * 查询指定时间范围内创建的管理员
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 管理员列表
     */
    @SuppressWarnings("unused")
    List<Admin> selectAdminsCreatedInPeriod(@Param("startDate") String startDate,
                                             @Param("endDate") String endDate);

    /**
     * 查询最近登录的管理员
     * @param days 天数（查询最近N天）
     * @param limit 返回数量限制
     * @return 管理员列表
     */
    @SuppressWarnings("unused")
    List<Admin> selectRecentlyLoggedIn(@Param("days") Integer days,
                                        @Param("limit") Integer limit);

    /**
     * 查询长期未登录的管理员
     * @param days 未登录天数阈值
     * @return 管理员列表
     */
    @SuppressWarnings("unused")
    List<Admin> selectInactiveAdmins(@Param("days") Integer days);

    /**
     * 根据多个管理员ID批量查询
     * @param adminIds 管理员ID列表
     * @return 管理员列表
     */
    @SuppressWarnings("unused")
    List<Admin> selectByAdminIds(@Param("adminIds") List<Integer> adminIds);

    /**
     * 分页查询管理员列表（带总记录数）
     * @param example 查询条件对象
     * @param pageNum 页码（从1开始）
     * @param pageSize 每页大小
     * @return 包含数据和总数的Map {list: 数据列表, total: 总数}
     */
    @SuppressWarnings("unused")
    Map<String, Object> selectWithPageInfo(@Param("example") AdminExample example,
                                           @Param("pageNum") int pageNum,
                                           @Param("pageSize") int pageSize);

    // ==================== 统计分析方法 ====================

    /**
     * 统计各角色的管理员数量
     * @return Map<角色, 数量>
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> countAdminsByRole();

    /**
     * 统计活跃管理员数量
     * @param days 活跃天数阈值（默认30天）
     * @return 活跃管理员数量
     */
    @SuppressWarnings("unused")
    int countActiveAdmins(@Param("days") Integer days);

    /**
     * 统计管理员的月度增长趋势
     * @param months 统计月数
     * @return Map<月份, 数量>
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> getMonthlyGrowthTrend(@Param("months") Integer months);

    /**
     * 获取管理员的整体活跃度统计
     * @return 活跃度统计信息
     */
    @SuppressWarnings("unused")
    Map<String, Object> getActivityStatistics();

    // ==================== 批量操作方法 ====================

    /**
     * 批量更新管理员角色
     * @param adminIds 管理员ID列表
     * @param newRole 新角色
     * @return 更新的记录数
     */
    @SuppressWarnings("unused")
    int batchUpdateRole(@Param("adminIds") List<Integer> adminIds,
                        @Param("newRole") String newRole);

    /**
     * 批量禁用管理员账号
     * @param adminIds 管理员ID列表
     * @return 更新的记录数
     */
    @SuppressWarnings("unused")
    int batchDisableAdmins(@Param("adminIds") List<Integer> adminIds);

    /**
     * 批量启用管理员账号
     * @param adminIds 管理员ID列表
     * @return 更新的记录数
     */
    @SuppressWarnings("unused")
    int batchEnableAdmins(@Param("adminIds") List<Integer> adminIds);

    /**
     * 同步管理员列表（删除旧的，插入新的）
     * @param newAdmins 新的管理员列表
     * @return 影响的行数
     */
    @SuppressWarnings("unused")
    int syncAdmins(@Param("newAdmins") List<Admin> newAdmins);

    // ==================== 安全相关方法 ====================

    /**
     * 强制重置管理员密码
     * @param adminid 管理员ID
     * @param tempPassword 临时密码
     * @return 更新的记录数
     */
    @SuppressWarnings("unused")
    int forceResetPassword(@Param("adminid") Integer adminid,
                           @Param("tempPassword") String tempPassword);

    /**
     * 记录管理员登录日志
     * @param adminid 管理员ID
     * @param loginIp 登录IP
     * @param userAgent 用户代理
     * @return 影响的行数
     */
    @SuppressWarnings("unused")
    int recordLoginLog(@Param("adminid") Integer adminid,
                       @Param("loginIp") String loginIp,
                       @Param("userAgent") String userAgent);

    /**
     * 获取管理员最后登录信息
     * @param adminid 管理员ID
     * @return 最后登录信息（时间、IP等）
     */
    @SuppressWarnings("unused")
    Map<String, Object> getLastLoginInfo(@Param("adminid") Integer adminid);

    /**
     * 检测异常登录行为
     * @param adminid 管理员ID
     * @param hours 检测时间范围（小时）
     * @return 异常登录次数
     */
    @SuppressWarnings("unused")
    int detectAbnormalLogin(@Param("adminid") Integer adminid,
                             @Param("hours") Integer hours);

    /**
     * 锁定管理员账号
     * @param adminid 管理员ID
     * @param reason 锁定原因
     * @param unlockTime 解锁时间
     * @return 更新的记录数
     */
    @SuppressWarnings("unused")
    int lockAdminAccount(@Param("adminid") Integer adminid,
                         @Param("reason") String reason,
                         @Param("unlockTime") String unlockTime);

    /**
     * 解锁管理员账号
     * @param adminid 管理员ID
     * @return 更新的记录数
     */
    @SuppressWarnings("unused")
    int unlockAdminAccount(@Param("adminid") Integer adminid);

    // ==================== 会话管理方法 ====================

    /**
     * 更新管理员最后活动时间
     * @param adminid 管理员ID
     * @return 更新的记录数
     */
    @SuppressWarnings("unused")
    int updateLastActivityTime(@Param("adminid") Integer adminid);

    /**
     * 清除管理员会话
     * @param adminid 管理员ID
     * @return 更新的记录数
     */
    @SuppressWarnings("unused")
    int clearSession(@Param("adminid") Integer adminid);

    /**
     * 获取在线管理员列表
     * @param timeoutMinutes 超时分钟数
     * @return 在线管理员列表
     */
    @SuppressWarnings("unused")
    List<Admin> selectOnlineAdmins(@Param("timeoutMinutes") Integer timeoutMinutes);

    // ==================== 审计日志方法 ====================

    /**
     * 记录管理员操作日志
     * @param adminid 管理员ID
     * @param operation 操作类型
     * @param targetId 目标ID
     * @param details 操作详情
     * @return 影响的行数
     */
    @SuppressWarnings("unused")
    int recordOperationLog(@Param("adminid") Integer adminid,
                           @Param("operation") String operation,
                           @Param("targetId") String targetId,
                           @Param("details") String details);

    /**
     * 查询管理员的操作历史
     * @param adminid 管理员ID
     * @param limit 返回数量
     * @return 操作日志列表
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> selectOperationHistory(@Param("adminid") Integer adminid,
                                                       @Param("limit") Integer limit);

    // ==================== 导入导出方法 ====================

    /**
     * 导出管理员数据（用于备份或审计）
     * @param format 导出格式（JSON/CSV）
     * @return 导出的数据字符串
     */
    @SuppressWarnings("unused")
    String exportAdmins(@Param("format") String format);

    /**
     * 从外部数据源导入管理员
     * @param adminsData 管理员数据列表
     * @return 导入的记录数
     */
    @SuppressWarnings("unused")
    int importAdmins(@Param("adminsData") List<Map<String, Object>> adminsData);

    // ==================== 性能优化方法 ====================

    /**
     * 预加载管理员信息到缓存
     * @param cacheKey 缓存键
     * @param limit 加载数量
     * @return 加载的记录数
     */
    @SuppressWarnings("unused")
    int preloadToCache(@Param("cacheKey") String cacheKey,
                       @Param("limit") Integer limit);

    /**
     * 清理已禁用的管理员记录
     * @return 清理的记录数
     */
    @SuppressWarnings("unused")
    int cleanupDisabledAdmins();

    /**
     * 重建管理员索引
     * @return 是否成功
     */
    @SuppressWarnings("unused")
    boolean rebuildIndex();

    // ==================== 高级查询方法 ====================

    /**
     * 多条件组合查询管理员
     * @param username 用户名（可为null）
     * @param role 角色（可为null）
     * @param status 状态（可为null）
     * @param startDate 开始日期（可为null）
     * @param endDate 结束日期（可为null）
     * @param pageNum 页码
     * @param pageSize 每页大小
     * @return 管理员列表
     */
    @SuppressWarnings("unused")
    List<Admin> advancedSearch(@Param("username") String username,
                                @Param("role") String role,
                                @Param("status") Integer status,
                                @Param("startDate") String startDate,
                                @Param("endDate") String endDate,
                                @Param("pageNum") int pageNum,
                                @Param("pageSize") int pageSize);

    /**
     * 查询管理员及其详细信息（关联查询）
     * @param adminid 管理员ID
     * @return 包含详细信息的Map
     */
    @SuppressWarnings("unused")
    Map<String, Object> selectAdminWithDetails(@Param("adminid") Integer adminid);

    /**
     * 按权限级别查询管理员
     * @param minLevel 最小权限级别
     * @param maxLevel 最大权限级别
     * @return 管理员列表
     */
    @SuppressWarnings("unused")
    List<Admin> selectByPermissionLevel(@Param("minLevel") Integer minLevel,
                                         @Param("maxLevel") Integer maxLevel);

    /**
     * 查询有特定操作权限的管理员
     * @param permission 权限标识
     * @return 管理员列表
     */
    @SuppressWarnings("unused")
    List<Admin> selectAdminsWithPermission(@Param("permission") String permission);

    // ==================== 安全增强方法 ====================

    /**
     * 检查管理员是否有特定权限
     * @param adminid 管理员ID
     * @param permission 权限标识
     * @return 有权限返回1，无权限返回0
     */
    @SuppressWarnings("unused")
    int hasPermission(@Param("adminid") Integer adminid,
                      @Param("permission") String permission);

    /**
     * 获取管理员的所有权限列表
     * @param adminid 管理员ID
     * @return 权限列表
     */
    @SuppressWarnings("unused")
    List<String> getAdminPermissions(@Param("adminid") Integer adminid);

    /**
     * 更新管理员权限
     * @param adminid 管理员ID
     * @param permissions 权限列表
     * @return 更新的记录数
     */
    @SuppressWarnings("unused")
    int updateAdminPermissions(@Param("adminid") Integer adminid,
                                @Param("permissions") List<String> permissions);

    /**
     * 记录密码修改历史
     * @param adminid 管理员ID
     * @param oldPasswordHash 旧密码哈希
     * @param newPasswordHash 新密码哈希
     * @return 影响的行数
     */
    @SuppressWarnings("unused")
    int recordPasswordHistory(@Param("adminid") Integer adminid,
                               @Param("oldPasswordHash") String oldPasswordHash,
                               @Param("newPasswordHash") String newPasswordHash);

    /**
     * 检查密码是否在历史记录中
     * @param adminid 管理员ID
     * @param passwordHash 密码哈希
     * @return 存在返回1，不存在返回0
     */
    @SuppressWarnings("unused")
    int isPasswordInHistory(@Param("adminid") Integer adminid,
                             @Param("passwordHash") String passwordHash);

    /**
     * 获取登录失败次数
     * @param adminid 管理员ID
     * @param hours 时间范围（小时）
     * @return 失败次数
     */
    @SuppressWarnings("unused")
    int getLoginFailureCount(@Param("adminid") Integer adminid,
                              @Param("hours") Integer hours);

    /**
     * 重置登录失败计数
     * @param adminid 管理员ID
     * @return 更新的记录数
     */
    @SuppressWarnings("unused")
    int resetLoginFailureCount(@Param("adminid") Integer adminid);

    // ==================== 通知和提醒方法 ====================

    /**
     * 发送管理员账户激活邮件
     * @param adminid 管理员ID
     * @param email 邮箱地址
     * @param token 激活令牌
     * @return 是否成功
     */
    @SuppressWarnings("unused")
    int sendActivationEmail(@Param("adminid") Integer adminid,
                             @Param("email") String email,
                             @Param("token") String token);

    /**
     * 记录通知发送历史
     * @param adminid 管理员ID
     * @param notificationType 通知类型
     * @param content 通知内容
     * @return 影响的行数
     */
    @SuppressWarnings("unused")
    int recordNotification(@Param("adminid") Integer adminid,
                           @Param("notificationType") String notificationType,
                           @Param("content") String content);

    /**
     * 获取未读通知数量
     * @param adminid 管理员ID
     * @return 未读通知数量
     */
    @SuppressWarnings("unused")
    int getUnreadNotificationCount(@Param("adminid") Integer adminid);

    // ==================== 数据分析方法 ====================

    /**
     * 获取管理员操作频率统计
     * @param days 统计天数
     * @return 操作频率统计
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> getOperationFrequencyStats(@Param("days") Integer days);

    /**
     * 获取管理员活跃时间段分析
     * @param days 分析天数
     * @return 活跃时间段分布
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> getActiveTimeAnalysis(@Param("days") Integer days);

    /**
     * 获取管理员绩效评估数据
     * @param adminid 管理员ID
     * @param months 评估月数
     * @return 绩效数据
     */
    @SuppressWarnings("unused")
    Map<String, Object> getPerformanceMetrics(@Param("adminid") Integer adminid,
                                               @Param("months") Integer months);

    /**
     * 比较管理员之间的活跃度
     * @param days 比较天数
     * @param limit 返回数量
     * @return 活跃度排名
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> compareAdminActivity(@Param("days") Integer days,
                                                     @Param("limit") Integer limit);

    // ==================== 备份和恢复方法 ====================

    /**
     * 创建管理员配置快照
     * @param adminid 管理员ID
     * @param snapshotName 快照名称
     * @return 快照ID
     */
    @SuppressWarnings("unused")
    int createConfigSnapshot(@Param("adminid") Integer adminid,
                              @Param("snapshotName") String snapshotName);

    /**
     * 恢复管理员配置
     * @param adminid 管理员ID
     * @param snapshotId 快照ID
     * @return 是否成功
     */
    @SuppressWarnings("unused")
    int restoreConfigSnapshot(@Param("adminid") Integer adminid,
                               @Param("snapshotId") Integer snapshotId);

    /**
     * 获取配置快照列表
     * @param adminid 管理员ID
     * @return 快照列表
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> getConfigSnapshots(@Param("adminid") Integer adminid);

    // ==================== 团队协作方法 ====================

    /**
     * 获取管理员所属团队
     * @param adminid 管理员ID
     * @return 团队信息
     */
    @SuppressWarnings("unused")
    Map<String, Object> getAdminTeam(@Param("adminid") Integer adminid);

    /**
     * 查询团队内的管理员
     * @param teamId 团队ID
     * @return 管理员列表
     */
    @SuppressWarnings("unused")
    List<Admin> selectAdminsByTeam(@Param("teamId") Integer teamId);

    /**
     * 分配管理员到团队
     * @param adminid 管理员ID
     * @param teamId 团队ID
     * @return 更新的记录数
     */
    @SuppressWarnings("unused")
    int assignAdminToTeam(@Param("adminid") Integer adminid,
                          @Param("teamId") Integer teamId);

    /**
     * 获取管理员的下属列表
     * @param adminid 管理员ID
     * @return 下属管理员列表
     */
    @SuppressWarnings("unused")
    List<Admin> selectSubordinates(@Param("adminid") Integer adminid);

    // ==================== 系统监控方法 ====================

    /**
     * 记录管理员系统访问日志
     * @param adminid 管理员ID
     * @param module 访问模块
     * @param action 执行动作
     * @param duration 执行时长（毫秒）
     * @return 影响的行数
     */
    @SuppressWarnings("unused")
    int recordSystemAccessLog(@Param("adminid") Integer adminid,
                               @Param("module") String module,
                               @Param("action") String action,
                               @Param("duration") Long duration);

    /**
     * 获取系统访问统计
     * @param days 统计天数
     * @return 访问统计数据
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> getSystemAccessStats(@Param("days") Integer days);

    /**
     * 检测异常操作行为
     * @param adminid 管理员ID
     * @param hours 检测时间范围
     * @return 异常行为列表
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> detectAbnormalOperations(@Param("adminid") Integer adminid,
                                                         @Param("hours") Integer hours);
}
