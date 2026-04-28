package com.dream.common;


import org.springframework.core.convert.converter.Converter;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * ================================================
 * Spring MVC 日期类型转换器（后台管理系统）
 * ================================================
 *
 * 功能：
 * - 将前端传来的字符串日期转换为 Java Date 对象
 * - 支持格式：yyyy-MM-dd（如：2024-01-15）
 * - 用于表单提交、AJAX 请求的日期参数绑定
 * 
 * 使用场景：
 * - 电影上映日期转换
 * - 用户注册日期转换
 * - 评论时间转换
 * 
 * 配置方式：
 *   在 springmvc.xml 中注册：
 *   <mvc:annotation-driven conversion-service="conversionService"/>
 * 
 *
 * ================================================
 */
public class DateConverter implements Converter<String, Date> {
    
    /**
     * 将字符串日期转换为 Date 对象
     * <p>支持的格式：yyyy-MM-dd</p>
     * 
     * @param dateString 日期字符串（如："2024-01-15"）
     * @return Date 对象，失败返回 null
     */
    @Override
    public Date convert(String dateString) {
        SimpleDateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd");
        // 禁止宽松解析（防止 2024-13-45 被解析为合法日期）
        dateFormatter.setLenient(false);
        
        try {
            return dateFormatter.parse(dateString);
        } catch (ParseException ex) {
            ex.printStackTrace();
        }
        return null;
    }
}