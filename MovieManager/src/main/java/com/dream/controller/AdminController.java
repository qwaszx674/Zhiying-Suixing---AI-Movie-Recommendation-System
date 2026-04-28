package com.dream.controller;


import com.dream.common.E3Result;
import com.dream.common.Page;
import com.dream.po.Admin;
import com.dream.service.AdminService;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authc.IncorrectCredentialsException;
import org.apache.shiro.authc.UnknownAccountException;
import org.apache.shiro.authc.UsernamePasswordToken;
import org.apache.shiro.authz.annotation.RequiresRoles;
import org.apache.shiro.subject.Subject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

/**
 * ================================================
 * 管理员控制器（后台管理系统）
 * ================================================
-
 * 功能：
 * - 管理员登录认证（Shiro 集成）
 * - 管理员账户管理（增删改查）
 * - 页面路由控制
 * 
 * 权限说明：
 * - adminManage: 仅超级管理员可访问（@RequiresRoles("admin")）
 * - userManage: 用户管理页面
 * - movieManage: 电影管理页面
 * 
 * @author 309

 * ================================================
 */
@Controller
public class AdminController {

    /** 管理员业务逻辑接口（由 Spring 自动注入） */
    @Autowired
    private AdminService adminBusinessService;

    /**
     * 显示首页（重定向到登录页）
     * @return 视图名称
     */
    @RequestMapping("/")
    public String showHomepage(){
        return "adminLogin";
    }

    /**
     * 显示管理员登录页面
     * @return 登录页面视图名
     */
    @RequestMapping("/adminLogin")
    public String showAdminLoginPage() {
        return "adminLogin";
    }

    /**
     * 显示电影管理页面（重定向到列表页）
     * @return 重定向地址
     */
    @RequestMapping("/movieManage")
    public String showMovieManagePage() {
        return "redirect:/movie/list";
    }

    /**
     * 显示用户管理页面
     * @return 用户管理视图名
     */
    @RequestMapping("/userManage")
    public String showUserManagePage() {
        return "userManage";
    }

    /**
     * 显示管理员管理页面
     * @return 管理员管理视图名
     */
    @RequestMapping("/adminManage")
    public String showAdminManagePage() {
        return "adminManage";
    }

    /**
     * 管理员登录接口（基于 Shiro 认证）
     * <p>使用用户名密码进行身份验证</p>
     * 
     * @param adminName 管理员账号
     * @param adminPassword 管理员密码
     * @param servletRequest HTTP 请求对象
     * @return E3Result 统一响应结果
     */
    @RequestMapping(value="/login", method = RequestMethod.POST)
    @ResponseBody
    public E3Result performLogin(String adminname, String adminpassword, HttpServletRequest servletRequest) {
        System.out.println("====== 收到登录请求 ======");
        System.out.println("账号：" + adminname);
        
        try {
            Subject securitySubject = SecurityUtils.getSubject();
            
            UsernamePasswordToken loginToken = new UsernamePasswordToken(adminname, adminpassword);
            
            securitySubject.login(loginToken);
            
            if (securitySubject.isAuthenticated()) {
                Admin authenticatedAdmin = (Admin) securitySubject.getPrincipal();
                
                servletRequest.getSession().setAttribute("adminSession", authenticatedAdmin);
                
                System.out.println("====== 登录成功 ======");
                return E3Result.ok(authenticatedAdmin);
            } else {
                return E3Result.build(400, "登录失败");
            }
        } catch (UnknownAccountException ex) {
            System.out.println("====== 账号不存在 ======");
            return E3Result.build(400, "账号不存在");
        } catch (IncorrectCredentialsException ex) {
            System.out.println("====== 密码错误 ======");
            return E3Result.build(400, "密码错误");
        } catch (Exception ex) {
            System.out.println("====== 登录异常 ======");
            ex.printStackTrace();
            return E3Result.build(500, "登录异常：" + ex.getMessage());
        }
    }

    /**
     * 获取管理员列表（分页 + 条件查询）
     * <p>需要 admin 角色权限</p>
     * 
     * @param currentPage 当前页码（默认 1）
     * @param pageSize 每页条数（默认 10）
     * @param searchAdminName 搜索的管理员名
     * @param model Spring MVC 模型对象
     * @return 管理员管理页面视图
     */
    @RequestMapping(value = "/admin/list")
    @RequiresRoles("admin")
    public String getAdminList(@RequestParam(defaultValue="1") Integer currentPage, 
                               @RequestParam(defaultValue="10") Integer pageSize, 
                               String adminname, 
                               Model model) {

        // 查询管理员列表（分页）
        Page<Admin> adminPageResult = adminBusinessService.getAdminPageList(currentPage, pageSize, adminname);
        
        // 将数据存入模型
        model.addAttribute("pageData", adminPageResult);
        model.addAttribute("searchAdminName", adminname);
        
        return "adminManage";
    }

    /**
     * 删除管理员账户
     * @param adminId 管理员 ID
     * @return 操作结果标识
     */
    @RequestMapping("/admin/delete")
    @ResponseBody
    public String deleteAdminAccount(Integer adminId) {
        adminBusinessService.removeAdmin(adminId);
        return "OK";
    }

    /**
     * 根据 ID 获取管理员信息（用于编辑回显）
     * @param adminId 管理员 ID
     * @return 管理员对象（JSON 格式）
     */
    @RequestMapping("/admin/edit")
    @ResponseBody
    public Admin getAdminById(Integer adminId) {
        Admin foundAdmin = adminBusinessService.queryAdminById(adminId);
        return foundAdmin;
    }

    /**
     * 更新管理员信息
     * @param adminObject 管理员对象
     * @return 操作结果标识
     */
    @RequestMapping("/admin/update")
    @ResponseBody
    public String updateAdminInfo(Admin adminObject) {
        adminBusinessService.modifyAdminInfo(adminObject);
        return "OK";
    }

    /**
     * 新增管理员账户
     * @param adminObject 管理员对象
     * @return 操作结果标识
     */
    @RequestMapping("/admin/add")
    @ResponseBody
    public String addNewAdmin(Admin adminObject) {
        adminBusinessService.createAdminAccount(adminObject);
        return "OK";
    }
}
