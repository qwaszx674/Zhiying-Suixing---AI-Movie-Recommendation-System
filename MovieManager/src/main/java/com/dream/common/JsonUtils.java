package com.dream.common;

import java.util.List;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * ================================================
 * JSON 序列化工具类（后台管理系统）
 * ================================================
 * 项目：Movie Recommendation System - Manager Admin
 * 功能：
 * - 基于 Jackson 库提供对象与 JSON 互转
 * - 支持单个对象、集合对象的序列化/反序列化
 * - 提供便捷的静态工具方法
 * 
 * 技术栈：
 * - Jackson 2.x (FasterXML)
 * - 泛型类型转换支持
 * 
 * @author Movie System Team
 * @version 2.0 (Manager Edition)
 * ================================================
 */
public class JsonUtils {

    /** Jackson ObjectMapper 实例（线程安全，单例复用） */
    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    /**
     * 将 Java 对象转换为 JSON 字符串
     * <p>适用于单个对象、Map、List 等任意类型</p>
     * 
     * @param targetObject 要转换的对象
     * @return JSON 格式字符串，失败返回 null
     */
    public static String objectToJson(Object targetObject) {
        try {
            String jsonString = OBJECT_MAPPER.writeValueAsString(targetObject);
            return jsonString;
        } catch (JsonProcessingException ex) {
            ex.printStackTrace();
        }
        return null;
    }
    
    /**
     * 将 JSON 字符串转换为指定类型的 Java 对象
     * <p>适用于单个 POJO 对象的反序列化</p>
     * 
     * @param jsonString JSON 字符串
     * @param beanClass 目标对象类型
     * @param <T> 泛型类型
     * @return 转换后的对象，失败返回 null
     */
    public static <T> T jsonToPojo(String jsonString, Class<T> beanClass) {
        try {
            T resultObject = OBJECT_MAPPER.readValue(jsonString, beanClass);
            return resultObject;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    }
    
    /**
     * 将 JSON 数组字符串转换为 List 集合
     * <p>适用于 JSON 数组到 List<Bean> 的转换</p>
     * 
     * @param jsonArray JSON 数组字符串
     * @param elementClass 集合元素类型
     * @param <T> 泛型类型
     * @return 转换后的 List 集合，失败返回 null
     */
    public static <T> List<T> jsonToList(String jsonArray, Class<T> elementClass) {
        JavaType collectionType = OBJECT_MAPPER.getTypeFactory()
            .constructParametricType(List.class, elementClass);
        
        try {
            List<T> resultList = OBJECT_MAPPER.readValue(jsonArray, collectionType);
            return resultList;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        
        return null;
    }
    
}
