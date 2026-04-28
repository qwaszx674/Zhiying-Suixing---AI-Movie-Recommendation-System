package com.dream.common;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.Serializable;
import java.util.List;

/**
 * 统一响应结果封装类
 * <p>用于封装后端返回给前端的标准响应格式，包含状态码、消息和数据</p>
 * <p>支持 JSON 序列化/反序列化操作</p>
 * 
 * @author Movie System Team
 * @version 2.0
 */
public class E3Result implements Serializable {

    /** Jackson JSON 处理器实例 */
    private static final ObjectMapper JSON_MAPPER = new ObjectMapper();

    /** HTTP响应状态码（200表示成功） */
    private Integer status;

    /** 响应描述信息 */
    private String message;

    /** 响应数据载体 */
    private Object data;

    /**
     * 构建自定义响应结果
     * @param statusCode 状态码
     * @param message 响应消息
     * @param responseData 数据对象
     * @return E3Result实例
     */
    public static E3Result build(Integer statusCode, String message, Object responseData) {
        return new E3Result(statusCode, message, responseData);
    }

    /**
     * 构建成功响应（带数据）
     * @param responseData 业务数据
     * @return 成功的E3Result实例
     */
    public static E3Result ok(Object responseData) {
        return new E3Result(responseData);
    }

    /**
     * 构建成功响应（无数据）
     * @return 成功的E3Result实例
     */
    public static E3Result ok() {
        return new E3Result(null);
    }

    /**
     * 默认构造函数
     */
    public E3Result() {
    }

    /**
     * 构建自定义响应（无数据）
     * @param statusCode 状态码
     * @param message 消息
     * @return E3Result实例
     */
    public static E3Result build(Integer statusCode, String message) {
        return new E3Result(statusCode, message, null);
    }

    /**
     * 全参构造函数
     * @param statusCode 状态码
     * @param message 消息
     * @param responseData 数据
     */
    public E3Result(Integer statusCode, String message, Object responseData) {
        this.status = statusCode;
        this.message = message;
        this.data = responseData;
    }

    /**
     * 成功响应构造函数
     * @param responseData 业务数据
     */
    public E3Result(Object responseData) {
        this.status = 200;
        this.message = "OK";
        this.data = responseData;
    }

    /**
     * 获取状态码
     * @return 状态码
     */
    public Integer getStatus() {
        return this.status;
    }

    /**
     * 设置状态码
     * @param statusCode 新的状态码
     */
    public void setStatus(Integer statusCode) {
        this.status = statusCode;
    }

    /**
     * 获取响应消息
     * @return 消息内容
     */
    public String getMsg() {
        return this.message;
    }

    /**
     * 设置响应消息
     * @param message 新的消息内容
     */
    public void setMsg(String message) {
        this.message = message;
    }

    /**
     * 获取响应数据
     * @return 数据对象
     */
    public Object getData() {
        return this.data;
    }

    /**
     * 设置响应数据
     * @param responseData 新的数据对象
     */
    public void setData(Object responseData) {
        this.data = responseData;
    }

    /**
     * 将JSON字符串转换为E3Result对象（包含POJO数据）
     * 
     * @param jsonString JSON格式字符串
     * @param targetClass 目标数据类型
     * @return E3Result对象，失败返回null
     */
    public static E3Result formatToPojo(String jsonString, Class<?> targetClass) {
        try {
            if (targetClass == null) {
                return JSON_MAPPER.readValue(jsonString, E3Result.class);
            }
            
            JsonNode rootNode = JSON_MAPPER.readTree(jsonString);
            JsonNode dataNode = rootNode.get("data");
            Object convertedObj = null;
            
            if (targetClass != null && dataNode != null) {
                if (dataNode.isObject()) {
                    convertedObj = JSON_MAPPER.readValue(dataNode.traverse(), targetClass);
                } else if (dataNode.isTextual()) {
                    convertedObj = JSON_MAPPER.readValue(dataNode.asText(), targetClass);
                }
            }
            
            return build(
                rootNode.get("status").intValue(), 
                rootNode.get("msg").asText(), 
                convertedObj
            );
        } catch (Exception ex) {
            return null;
        }
    }

    /**
     * 将简单JSON字符串转换为E3Result对象（不含复杂数据）
     * 
     * @param jsonString JSON字符串
     * @return E3Result对象，失败返回null
     */
    public static E3Result format(String jsonString) {
        try {
            return JSON_MAPPER.readValue(jsonString, E3Result.class);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    }

    /**
     * 将JSON数组转换为E3Result对象（数据为List集合）
     * 
     * @param jsonString JSON字符串
     * @param elementClass 集合元素类型
     * @return E3Result对象，data字段包含List<T>
     */
    public static E3Result formatToList(String jsonString, Class<?> elementClass) {
        try {
            JsonNode rootNode = JSON_MAPPER.readTree(jsonString);
            JsonNode dataNode = rootNode.get("data");
            Object listObj = null;
            
            if (dataNode != null && dataNode.isArray() && dataNode.size() > 0) {
                listObj = JSON_MAPPER.readValue(
                    dataNode.traverse(),
                    JSON_MAPPER.getTypeFactory().constructCollectionType(List.class, elementClass)
                );
            }
            
            return build(
                rootNode.get("status").intValue(), 
                rootNode.get("msg").asText(), 
                listObj
            );
        } catch (Exception ex) {
            return null;
        }
    }

}
