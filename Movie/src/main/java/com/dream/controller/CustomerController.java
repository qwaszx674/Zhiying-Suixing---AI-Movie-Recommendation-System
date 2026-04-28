package com.dream.controller;

import com.dream.common.E3Result;
import com.dream.po.Browse;
import com.dream.po.Movie;
import com.dream.po.User;
import com.dream.service.LoginService;
import com.dream.service.RegisterService;
import com.dream.service.TopDefaultMoviesService;
import com.dream.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.List;

/**
 * 用户控制器
 * <p>处理用户注册、登录、信息更新等相关请求</p>
 *
 * @author Movie System Team
 * @version 2.0
 */
@Controller
public class CustomerController {

    @Autowired
    private UserService userService;

    @Autowired
    private RegisterService registerService;

    @Autowired
    private LoginService loginService;

    @Autowired
    private TopDefaultMoviesService topDefaultMoviesService;

    /**
     * 跳转到注册页面
     * @param request HTTP请求对象
     * @return 注册页面视图名
     */
    @RequestMapping("/page/register")
    public String showRegisterPage(HttpServletRequest request) {
        List<Movie> defaultMovieList = topDefaultMoviesService.SelectRegDefaultMovie();
        request.getSession().setAttribute("TopRegDefaultMovie", defaultMovieList);
        return "register";
    }

    /**
     * 跳转到登录页面
     * @return 登录页面视图名
     */
    @RequestMapping("/page/login")
    public String showLoginPage() {
        return "login";
    }

    /**
     * 校验用户数据（用户名或邮箱是否已存在）
     * @param paramValue 待校验的参数值
     * @param checkType 校验类型（1-用户名，2-邮箱）
     * @return 校验结果
     */
    @RequestMapping("/customer/check/{paramValue}/{checkType}")
    @ResponseBody
    public E3Result validateUserData(@PathVariable String paramValue, @PathVariable Integer checkType) {
        try {
            String decodedParam = URLDecoder.decode(paramValue, "UTF-8");
            return registerService.checkData(decodedParam, checkType);
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }

    /**
     * 用户注册接口
     * @param newUser 注册用户信息
     * @param request HTTP请求对象
     * @return 注册结果
     */
    @RequestMapping(value = "/customer/register", method = RequestMethod.POST)
    @ResponseBody
    public E3Result doRegister(User newUser, HttpServletRequest request) {
        E3Result registerResult = registerService.register(newUser);
        if (registerResult.getStatus() == 200) {
            request.getSession().setAttribute("userId", registerResult.getData());
        }
        return registerResult;
    }


    /**
     * 提交用户选择的电影偏好（核心修复：setmovieids → setMovieids）
     * @param movieIdsStr 电影ID字符串（逗号分隔）
     * @param request HTTP请求对象
     * @return 处理结果（ok/fail）
     */
    @RequestMapping(value = "/customer/register/movieSubmit", method = RequestMethod.POST)
    @ResponseBody
    public String submitFavoriteMovies(String movieIdsStr, HttpServletRequest request) {
        if (movieIdsStr == null || movieIdsStr.trim().isEmpty()) {
            return "fail";
        }

        Browse userBrowse = new Browse();
        // 1. 空值校验：避免Session中userId为null导致空指针
        Integer userId = (Integer) request.getSession().getAttribute("userId");
        if (userId == null) {
            return "fail";
        }
        userBrowse.setUserid(userId);
        // 2. 修复方法名：setmovieids → setMovieids（和实体类保持一致）
        userBrowse.setMovieids(movieIdsStr);
        registerService.selectFavorite(userBrowse);
        return "ok";
    }

    /**
     * 用户登录接口（含AI服务自动启动）
     * @param username 用户名
     * @param password 密码
     * @param request HTTP请求对象
     * @return 登录结果
     */
    @RequestMapping(value = "/customer/login", method = RequestMethod.POST)
    @ResponseBody
    public E3Result doLogin(String username, String password, HttpServletRequest request) {
        E3Result loginResult = loginService.userLogin(username, password);

        // 登录成功处理
        if (loginResult.getStatus() == 200) {
            request.getSession().setAttribute("user", loginResult.getData());

            // 异步启动 AI 推荐服务
            try {
                Thread.sleep(1000);
                String batScriptPath = "C:\\Users\\whk\\Documents\\trae_projects\\Movie\\tart_ai.bat";
                // 以最小化窗口方式执行批处理脚本
                Runtime.getRuntime().exec("cmd /c start /MIN \"\" \"" + batScriptPath + "\"");
                System.out.println("✅ 登录成功，AI推荐服务已启动！");
            } catch (IOException | InterruptedException ex) {
                ex.printStackTrace();
                System.err.println("❌ AI服务启动失败: " + ex.getMessage());
            }
        }

        return loginResult;
    }

    /**
     * 用户登出
     * @param request HTTP请求对象
     * @return 重定向到首页
     */
    @RequestMapping("/page/logout")
    public String doLogout(HttpServletRequest request) {
        request.getSession().invalidate();
        return "redirect:/index";
    }

    /**
     * 同时校验用户名和邮箱
     * @param paramName 用户名参数
     * @param paramEmail 邮箱参数
     * @param checkType 校验类型
     * @return 校验结果
     */
    @RequestMapping("/customer/checkboth/{paramName}/{paramEmail}/{checkType}")
    @ResponseBody
    public E3Result validateBothFields(@PathVariable String paramName,
                                       @PathVariable String paramEmail,
                                       @PathVariable Integer checkType) {
        try {
            String decodedName = URLDecoder.decode(paramName, "UTF-8");
            return registerService.checkDataBoth(decodedName, paramEmail, checkType);
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }

    /**
     * 更新用户信息
     * @param request HTTP请求对象
     * @return 更新结果标识
     */
    @RequestMapping("/user/update")
    @ResponseBody
    public String updateUserInfo(HttpServletRequest request) {
        // 空值校验：避免参数为null导致转换失败
        String userIdStr = request.getParameter("userid");
        String newPassword = request.getParameter("password");
        String newEmail = request.getParameter("email");

        if (userIdStr == null || userIdStr.trim().isEmpty()) {
            return "FAIL";
        }

        int userId = Integer.parseInt(userIdStr);
        userService.updateUser(userId, newPassword, newEmail);
        return "OK";
    }

    /**
     * 根据ID获取用户信息
     * @param userId 用户ID
     * @return 用户对象
     */
    @RequestMapping("/user/edit")
    @ResponseBody
    public User getUserById(Integer userId) {
        // 空值校验：避免传入null导致查询失败
        if (userId == null) {
            return null;
        }
        return userService.getUserById(userId);
    }
}