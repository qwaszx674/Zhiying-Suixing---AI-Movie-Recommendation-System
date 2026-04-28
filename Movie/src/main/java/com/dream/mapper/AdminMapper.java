package com.dream.mapper;

import com.dream.po.Admin;
import com.dream.po.AdminExample;
import org.apache.ibatis.annotations.Param;

import java.util.List;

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
}
