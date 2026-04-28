package com.dream.service;

import com.dream.common.E3Result;
import com.dream.po.Browse;
import com.dream.po.User;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * 用户注册服务接口
 * <p>处理新用户注册、数据校验和偏好设置</p>
 * 
 * @author ZXL (Refactored by Movie System Team)
 * @version 2.0
 */
public interface RegisterService {
    
    /**
     * 实时校验用户输入数据合法性
     * <p>检查用户名或邮箱是否已存在</p>
     * 
     * @param inputData 待校验的输入数据
     * @param checkType 校验类型（1-用户名，3-邮箱）
     * @return 校验结果（true-可用，false-已存在）
     */
    E3Result checkData(String inputData, int checkType);
    
    /**
     * 执行用户注册
     * <p>创建新用户账户并返回用户ID</p>
     * 
     * @param newUser 注册用户信息对象
     * @return 注册结果（包含新生成的用户ID）
     */
    E3Result register(User newUser);
    
    /**
     * 保存用户电影偏好
     * <p>在注册流程中记录用户喜欢的电影</p>
     * 
     * @param userBrowse 用户浏览记录对象
     */
    void selectFavorite(Browse userBrowse);
    
    /**
     * 同时校验用户名和邮箱
     * <p>用于注册提交前的最终验证</p>
     * 
     * @param checkName 待校验的用户名
     * @param checkEmail 待校验的邮箱
     * @param validationType 校验类型（4-用户名和邮箱组合校验）
     * @return 校验结果
     */
    E3Result checkDataBoth(@PathVariable String checkName, 
                          @PathVariable String checkEmail, 
                          @PathVariable Integer validationType);
}
