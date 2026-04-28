package com.dream.service.impl;

import com.dream.common.Page;
import com.dream.mapper.BrowseMapper;
import com.dream.mapper.RectabMapper;
import com.dream.mapper.ReviewMapper;
import com.dream.mapper.UserMapper;
import com.dream.po.*;
import com.dream.service.UserService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.util.List;

/**
 * ================================================
 * 用户业务逻辑实现类
 * ================================================
 * 功能：用户信息管理的具体实现（含级联删除）
 * 
 * @author whk
 * ================================================
 */
@Service
public class UserServiceImpl implements UserService{

    /** 用户数据访问接口 */
    @Autowired
    private UserMapper userDataMapper;

    /** 评论数据访问接口 */
    @Autowired
    private ReviewMapper reviewDataMapper;

    /** 浏览记录数据访问接口 */
    @Autowired
    private BrowseMapper browseDataMapper;

    /** 推荐表数据访问接口 */
    @Autowired
    private RectabMapper recommendDataMapper;

    /**
     * 分页查询用户列表
     * <p>支持按用户名模糊搜索</p>
     * 
     * @param currentPage 当前页码
     * @param pageSize 每页显示条数
     * @param searchUsername 搜索的用户名
     * @return 分页结果对象
     */
    @Override
    public Page<User> getUserPageList(Integer currentPage, Integer pageSize, String searchUsername) {
        User queryCondition = new User();

        // 设置搜索条件
        if (StringUtils.isNotBlank(searchUsername)) {
            queryCondition.setUsername(searchUsername);
        }
        
        // 设置分页参数
        queryCondition.setStart((currentPage - 1) * pageSize);
        queryCondition.setRows(pageSize);
        
        // 查询数据列表
        List<User> userList = userDataMapper.selectUserList(queryCondition);
        
        // 查询总记录数
        Integer totalCount = userDataMapper.selectUserListCount(queryCondition);
        
        // 封装分页结果
        Page<User> pageResult = new Page<>();
        pageResult.setPage(currentPage);
        pageResult.setRows(userList);
        pageResult.setSize(pageSize);
        pageResult.setTotal(totalCount);
        
        return pageResult;
    }
    
    /**
     * 删除用户及其关联数据
     * <p>级联删除：评论、浏览记录、推荐记录</p>
     * 
     * @param userId 用户 ID
     */
    @Override
    public void removeUserWithRelations(Integer userId) {

        // 1. 删除该用户的评论记录
        ReviewExample reviewQueryExample = new ReviewExample();
        ReviewExample.Criteria reviewCriteria = reviewQueryExample.createCriteria();
        reviewCriteria.andUseridEqualTo(userId);
        List<Review> reviewList = reviewDataMapper.selectByExample(reviewQueryExample);
        if(reviewList != null) {
            reviewDataMapper.deleteByExample(reviewQueryExample);
        }

        // 2. 删除该用户的浏览记录
        BrowseExample browseQueryExample = new BrowseExample();
        BrowseExample.Criteria browseCriteria = browseQueryExample.createCriteria();
        browseCriteria.andUseridEqualTo(userId);
        List<Browse> browseList = browseDataMapper.selectByExample(browseQueryExample);
        if(browseList != null) {
            browseDataMapper.deleteByExample(browseQueryExample);
        }

        // 3. 删除该用户的推荐记录
        RectabExample rectabQueryExample = new RectabExample();
        RectabExample.Criteria rectabCriteria = rectabQueryExample.createCriteria();
        rectabCriteria.andUseridEqualTo(userId);
        List<Rectab> rectabList = recommendDataMapper.selectByExample(rectabQueryExample);
        if(rectabList != null) {
            recommendDataMapper.deleteByExample(rectabQueryExample);
        }

        // 4. 删除用户基本信息
        userDataMapper.deleteByPrimaryKey(userId);
    }

    /**
     * 根据 ID 查询用户信息
     * @param userId 用户 ID
     * @return 用户对象
     */
    @Override
    public User queryUserById(Integer userId) {
        User foundUser = userDataMapper.selectByPrimaryKey(userId);
        return foundUser;
    }

    /**
     * 更新用户信息
     * @param userObject 用户对象
     */
    @Override
    public void modifyUserInfo(User userObject) {
        userDataMapper.updateByPrimaryKey(userObject);
    }

    /**
     * 新增用户账户
     * <p>密码使用 MD5 加密存储</p>
     * 
     * @param userObject 用户对象
     */
    @Override
    public void createUserAccount(User userObject) {
        // MD5 加密密码
        String encryptedPassword = DigestUtils.md5DigestAsHex(userObject.getPassword().getBytes());
        userObject.setPassword(encryptedPassword);
        
        // 插入新记录
        userDataMapper.insert(userObject);
    }
}
