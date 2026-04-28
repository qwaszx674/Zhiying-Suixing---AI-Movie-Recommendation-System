package com.dream.controller;


import com.dream.common.Page;
import com.dream.po.*;
import com.dream.service.MovieService;
import com.dream.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * ================================================
 * 电影管理控制器（后台管理系统）
 * ================================================

 * 功能：
 * - 电影列表展示（分页 + 条件查询）
 * - 电影信息管理（增删改查）
 * - 分类信息查询
 * - 用户/管理员管理跳转
 * 
 * 业务场景：
 * - 电影资料维护
 * - 电影分类管理
 * - 电影元数据更新
 * 
 * @author 309
 * ================================================
 */
@Controller
public class MovieController {

    /** 电影业务逻辑接口 */
    @Autowired
    private MovieService movieBusinessService;
    
    /** 用户业务逻辑接口 */
    @Autowired
    private UserService userBusinessService;

    /**
     * 显示电影管理首页（重定向到列表页）
     * @return 重定向地址
     */
    @RequestMapping(value = "/movie")
    public String showMovieHomepage() {
        return "redirect:/movie/list.action";
    }

    /**
     * 获取电影列表（分页 + 条件查询）
     * <p>支持按电影名、分类筛选</p>
     * 
     * @param searchQuery 查询条件对象
     * @param modelAndView Spring MVC 模型对象
     * @return 电影管理页面视图
     */
    @RequestMapping(value = "/movie/list")
    public String getMovieList(Query searchQuery, Model modelAndView) {
        // 查询电影列表（分页）
        Page<NewMovie> moviePageResult = movieBusinessService.getMoviePageList(searchQuery);
        
        // 查询所有分类
        List<Category> allCategories = movieBusinessService.getAllCategories();
        
        // 将数据存入模型
        modelAndView.addAttribute("pageData", moviePageResult);
        modelAndView.addAttribute("categoryList", allCategories);

        // 参数回显（避免变量名冲突）
        modelAndView.addAttribute("searchMovieName", searchQuery.getMovieName());
        modelAndView.addAttribute("searchCategoryId", searchQuery.getCategoryId());
        
        return "movieManage";
    }

    /**
     * 显示用户管理页面（重定向）
     * @return 重定向地址
     */
    @RequestMapping(value = "/movie/userlist")
    public String redirectToUserManage() {
        return "redirect:/user/list.action";
    }
    
    /**
     * 显示管理员管理页面（重定向）
     * @return 重定向地址
     */
    @RequestMapping(value = "/movie/adminlist")
    public String redirectToAdminManage() {
        return "redirect:/admin/list.action";
    }


    /**
     * 删除电影
     * @param movieId 电影 ID
     * @return 操作结果标识
     */
    @RequestMapping("/movie/delete")
    @ResponseBody
    public String deleteMovieRecord(Integer movieId) {
        movieBusinessService.removeMovieWithCategories(movieId);
        return "OK";
    }

    /**
     * 根据 ID 获取电影信息（用于编辑回显）
     * @param movieId 电影 ID
     * @return 电影对象（JSON 格式）
     */
    @RequestMapping("/movie/edit")
    @ResponseBody
    public NewMovie getMovieById(Integer movieId) {
        NewMovie foundMovie = movieBusinessService.queryMovieDetailById(movieId);
        return foundMovie;
    }

    /**
     * 更新电影信息
     * @param movieObject 电影对象
     * @param servletRequest HTTP 请求对象
     * @return 操作结果标识
     */
    @RequestMapping("/movie/update")
    @ResponseBody
    public String updateMovieInfo(Movie movieObject, HttpServletRequest servletRequest) {
        // 获取分类 ID 数组
        String[] categoryIds = servletRequest.getParameterValues("categoryId");
        
        // 执行更新
        movieBusinessService.modifyMovieWithCategories(movieObject, categoryIds);
        return "OK";
    }

    /**
     * 新增电影
     * @param movieObject 电影对象
     * @param servletRequest HTTP 请求对象
     * @return 操作结果标识
     */
    @RequestMapping("/movie/add")
    @ResponseBody
    public String addNewMovie(Movie movieObject, HttpServletRequest servletRequest) {
        // 获取分类 ID 数组
        String[] categoryIds = servletRequest.getParameterValues("categoryId");
        
        // 执行新增
        movieBusinessService.createMovieWithCategories(movieObject, categoryIds);
        return "OK";
    }

}
