package com.dream.service.impl;

import com.dream.common.E3Result;
import com.dream.common.Page;
import com.dream.mapper.AdminMapper;
import com.dream.po.Admin;
import com.dream.po.AdminExample;
import com.dream.service.AdminService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.util.List;

/**
 * ================================================
 * 管理员业务逻辑实现类
 * ================================================
 * 功能：管理员登录认证及账户管理的具体实现
 * 
 * @author whk
 * ================================================
 */
@Service
public class AdminServiceImpl implements AdminService{

    /** 管理员数据访问接口 */
    @Autowired
    private AdminMapper adminDataMapper;

    /**
     * 管理员登录验证
     * <p>使用 MD5 加密密码进行比对</p>
     * 
     * @param inputAdminName 输入的管理员用户名
     * @param inputAdminPassword 输入的管理员密码
     * @return 统一响应结果（成功返回管理员信息，失败返回错误提示）
     */
    @Override
    public E3Result performAdminLogin(String inputAdminName, String inputAdminPassword) {
        // 1. 构建查询条件：根据用户名查询
        AdminExample queryExample = new AdminExample();
        AdminExample.Criteria queryCriteria = queryExample.createCriteria();
        queryCriteria.andAdminnameEqualTo(inputAdminName);
        
        // 2. 执行数据库查询
        List<Admin> queryResultList = adminDataMapper.selectByExample(queryExample);
        
        // 3. 验证用户是否存在
        if (queryResultList == null || queryResultList.size() == 0) {
            return E3Result.build(400, "用户名或密码错误");
        }
        
        // 4. 获取管理员信息
        Admin foundAdmin = queryResultList.get(0);
        
        // 5. 验证密码（MD5 加密后比对）
        String encryptedInputPassword = DigestUtils.md5DigestAsHex(inputAdminPassword.getBytes());
        if (!encryptedInputPassword.equals(foundAdmin.getAdminpassword())) {
            return E3Result.build(400, "用户名或密码错误");
        } else {
            return E3Result.ok(foundAdmin);
        }
    }

    /**
     * 分页查询管理员列表
     * <p>支持按用户名模糊搜索</p>
     * 
     * @param currentPage 当前页码
     * @param pageSize 每页显示条数
     * @param searchAdminName 搜索的管理员用户名
     * @return 分页结果对象
     */
    @Override
    public Page<Admin> getAdminPageList(Integer currentPage, Integer pageSize, String searchAdminName) {
        Admin queryCondition = new Admin();
        
        // 设置搜索条件
        if (StringUtils.isNotBlank(searchAdminName)) {
            queryCondition.setAdminname(searchAdminName);
        }
        
        // 设置分页参数
        queryCondition.setStart((currentPage - 1) * pageSize);
        queryCondition.setRows(pageSize);
        
        // 查询数据列表
        List<Admin> adminList = adminDataMapper.selectAdminList(queryCondition);
        
        // 查询总记录数
        Integer totalCount = adminDataMapper.selectAdminListCount(queryCondition);
        
        // 封装分页结果
        Page<Admin> pageResult = new Page<>();
        pageResult.setPage(currentPage);
        pageResult.setRows(adminList);
        pageResult.setSize(pageSize);
        pageResult.setTotal(totalCount);
        
        return pageResult;
    }

    /**
     * 删除指定管理员
     * @param adminId 管理员 ID
     */
    @Override
    public void removeAdmin(Integer adminId) {
        adminDataMapper.deleteByPrimaryKey(adminId);
    }

    /**
     * 根据 ID 查询管理员信息
     * @param adminId 管理员 ID
     * @return 管理员对象
     */
    @Override
    public Admin queryAdminById(Integer adminId) {
        Admin foundAdmin = adminDataMapper.selectByPrimaryKey(adminId);
        return foundAdmin;
    }

    /**
     * 更新管理员信息
     * @param adminObject 管理员对象
     */
    @Override
    public void modifyAdminInfo(Admin adminObject) {
        adminDataMapper.updateByPrimaryKey(adminObject);
    }

    /**
     * 新增管理员账户
     * <p>默认设置为普通用户角色（role=1）</p>
     * 
     * @param adminObject 管理员对象
     */
    @Override
    public void createAdminAccount(Admin adminObject) {
        // 设置默认角色为普通用户
        adminObject.setRole(1);
        System.out.println("**************************" + adminObject.getRole());
        
        // 插入新记录
        adminDataMapper.insert(adminObject);
    }
}
