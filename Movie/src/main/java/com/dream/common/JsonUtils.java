package com.dream.common;

import java.util.List;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * JSON 序列化工具类
 * <p>基于 Jackson 库提供对象与 JSON 字符串之间的转换功能</p>
 * <p>支持单个对象、集合对象的序列化/反序列化</p>
 * 
 * @author Movie System Team
 * @version 2.0
 */
public class JsonUtils {

    /** Jackson ObjectMapper 实例（线程安全，可复用） */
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
     * <p>适用于单个 POJO 对象</p>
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
        JavaType listType = OBJECT_MAPPER.getTypeFactory()
            .constructParametricType(List.class, elementClass);
        
        try {
            List<T> resultList = OBJECT_MAPPER.readValue(jsonArray, listType);
            return resultList;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        
        return null;
    }
    
}
