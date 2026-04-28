package com.dream.controller;

import com.dream.common.Page;
import com.dream.po.User;
import com.dream.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * ================================================
 * 用户管理控制器（后台管理系统）
 * ================================================

 * 功能：
 * - 用户列表展示（分页 + 条件查询）
 * - 用户信息管理（增删改查）
 * - 用户账户维护
 * 
 * 业务场景：
 * - 用户资料管理
 * - 用户账户禁用/启用
 * - 用户信息查询
 * 
 * @author 309
 * ================================================
 */
@Controller
public class UserController {

    /** 用户业务逻辑接口 */
    @Autowired
    private UserService userBusinessService;

    /**
     * 获取用户列表（分页 + 条件查询）
     * <p>支持按用户名模糊搜索</p>
     * 
     * @param currentPage 当前页码（默认 1）
     * @param pageSize 每页条数（默认 10）
     * @param searchUsername 搜索的用户名
     * @param modelAndView Spring MVC 模型对象
     * @return 用户管理页面视图
     */
    @RequestMapping(value = "/user/list")
    public String getUserList(@RequestParam(defaultValue="1") Integer currentPage, 
                              @RequestParam(defaultValue="10") Integer pageSize, 
                              String username, 
                              Model modelAndView) {

        // 查询用户列表（分页）
        Page<User> userPageResult = userBusinessService.getUserPageList(currentPage, pageSize, username);
        
        // 将数据存入模型
        modelAndView.addAttribute("pageData", userPageResult);
        modelAndView.addAttribute("searchUsername", username);
        
        return "userManage";
    }

    /**
     * 删除用户账户
     * @param userId 用户 ID
     * @return 操作结果标识
     */
    @RequestMapping("/user/delete")
    @ResponseBody
    public String deleteUserAccount(Integer userId) {
        userBusinessService.removeUserWithRelations(userId);
        return "OK";
    }

    /**
     * 根据 ID 获取用户信息（用于编辑回显）
     * @param userId 用户 ID
     * @return 用户对象（JSON 格式）
     */
    @RequestMapping("/user/edit")
    @ResponseBody
    public User getUserById(Integer userId) {
        User foundUser = userBusinessService.queryUserById(userId);
        return foundUser;
    }

    /**
     * 更新用户信息
     * @param userObject 用户对象
     * @return 操作结果标识
     */
    @RequestMapping("/user/update")
    @ResponseBody
    public String updateUserInfo(User userObject) {
        userBusinessService.modifyUserInfo(userObject);
        return "OK";
    }

    /**
     * 新增用户账户
     * @param userObject 用户对象
     * @return 操作结果标识
     */
    @RequestMapping("/user/add")
    @ResponseBody
    public String addNewUser(User userObject) {
        userBusinessService.createUserAccount(userObject);
        return "OK";
    }
}
