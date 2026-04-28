package com.dream.service.impl;

import com.dream.common.E3Result;
import com.dream.mapper.BrowseMapper;
import com.dream.mapper.UserMapper;
import com.dream.po.Browse;
import com.dream.po.User;
import com.dream.po.UserExample;
import com.dream.service.RegisterService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Date;
import java.util.List;

/**
 * 用户注册服务实现类
 * <p>处理注册流程中的数据校验、用户创建和偏好保存</p>
 * 
 * @author ZXL (Refactored by Movie System Team)
 * @version 2.0
 */
@Service
public class RegisterServiceImpl implements RegisterService {

    @Autowired
    private UserMapper userRegistrationMapper;
    
    @Autowired
    private BrowseMapper userPreferenceMapper;

    /**
     * 校验用户数据唯一性
     * @param inputParam 待校验参数值
     * @param validationType 校验类型
     * @return 校验结果
     */
    @Override
    public E3Result checkData(String inputParam, int validationType) {
        UserExample queryCondition = new UserExample();
        UserExample.Criteria filterCriteria = queryCondition.createCriteria();
        
        // 1: 用户名校验, 3: 邮箱校验
        if (validationType == 1) {
            filterCriteria.andUsernameEqualTo(inputParam);
        } else if (validationType == 3) {
            filterCriteria.andEmailEqualTo(inputParam);
        } else {
            return E3Result.build(400, "不支持的校验类型");
        }
        
        // 执行数据库查询
        List<User> matchedUsers = userRegistrationMapper.selectByExample(queryCondition);
        
        // 已存在返回 false，否则返回 true
        if (matchedUsers != null && !matchedUsers.isEmpty()) {
            return E3Result.ok(false);
        }
        
        return E3Result.ok(true);
    }

    /**
     * 执行用户注册流程
     * @param registrationUser 注册用户对象
     * @return 注册结果（包含用户ID）
     */
    @Override
    public E3Result register(User registrationUser) {
        // 数据完整性校验
        if (StringUtils.isBlank(registrationUser.getUsername()) || 
            StringUtils.isBlank(registrationUser.getPassword()) || 
            StringUtils.isBlank(registrationUser.getEmail())) {
            return E3Result.build(400, "用户信息不完整，无法完成注册");
        }
        
        // 补全时间字段
        Date currentTime = new Date();
        registrationUser.setRegistertime(currentTime);
        registrationUser.setLastlogintime(currentTime);
        
        // MD5 加密密码
        String encryptedPassword = DigestUtils.md5DigestAsHex(registrationUser.getPassword().getBytes());
        registrationUser.setPassword(encryptedPassword);
        
        // 插入数据库
        userRegistrationMapper.insert(registrationUser);
        Integer generatedUserId = registrationUser.getUserid();
        
        return E3Result.ok(generatedUserId);
    }

    /**
     * 保存用户电影偏好
     * @param userPreference 用户偏好记录
     */
    @Override
    public void selectFavorite(Browse userPreference) {
        userPreferenceMapper.insert(userPreference);
    }
    
    /**
     * 联合校验用户名和邮箱
     * @param checkUsername 待校验用户名
     * @param checkEmail 待校验邮箱
     * @param combinedCheckType 联合校验类型
     * @return 校验结果
     */
    @Override
    public E3Result checkDataBoth(@PathVariable String checkUsername, 
                                  @PathVariable String checkEmail, 
                                  @PathVariable Integer combinedCheckType) {
        if (combinedCheckType != 4) {
            return E3Result.build(400, "不支持的联合校验类型");
        }
        
        UserExample nameQuery = new UserExample();
        UserExample emailQuery = new UserExample();
        
        UserExample.Criteria nameCondition = nameQuery.createCriteria();
        UserExample.Criteria emailCondition = emailQuery.createCriteria();
        
        nameCondition.andUsernameEqualTo(checkUsername);
        emailCondition.andEmailEqualTo(checkEmail);

        // 执行双重查询
        List<User> existingNames = userRegistrationMapper.selectByExample(nameQuery);
        List<User> existingEmails = userRegistrationMapper.selectByExample(emailQuery);
        
        // 任一已存在则返回 false
        if ((existingNames != null && !existingNames.isEmpty()) || 
            (existingEmails != null && !existingEmails.isEmpty())) {
            return E3Result.ok(false);
        }
        
        return E3Result.ok(true);
    }
}
