package com.dream.common;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.Serializable;
import java.util.List;

/**
 * ================================================
 * 统一响应结果封装类（后台管理系统）
 * ================================================
 *
 * 功能：
 * - 封装后端返回给前端的标准响应格式
 * - 包含状态码、消息和数据载体
 * - 支持 JSON 序列化/反序列化操作
 * - 提供便捷的静态工厂方法
 * 
 * 使用示例：
 *   E3Result.ok(data)           - 成功响应
 *   E3Result.build(400, msg)    - 自定义错误
 * 
 *
 * ================================================
 */
public class E3Result implements Serializable {

    /** Jackson JSON 处理器实例（线程安全，可复用） */
    private static final ObjectMapper JSON_MAPPER = new ObjectMapper();

    /** HTTP 响应状态码（200表示成功，其他为错误码） */
    private Integer statusCode;

    /** 响应描述消息（成功提示或错误信息） */
    private String responseMessage;

    /** 响应数据载体（可以是对象、集合或null） */
    private Object responseData;

    /**
     * 构建自定义响应结果（全参数）
     * @param httpStatus 状态码
     * @param messageText 响应消息
     * @param resultData 数据对象
     * @return E3Result 实例
     */
    public static E3Result build(Integer httpStatus, String messageText, Object resultData) {
        return new E3Result(httpStatus, messageText, resultData);
    }

    /**
     * 构建成功响应（带业务数据）
     * @param businessData 业务数据对象
     * @return 成功的 E3Result 实例
     */
    public static E3Result ok(Object businessData) {
        return new E3Result(businessData);
    }

    /**
     * 构建成功响应（无业务数据）
     * @return 成功的 E3Result 实例
     */
    public static E3Result ok() {
        return new E3Result(null);
    }

    /**
     * 默认构造函数（用于反序列化）
     */
    public E3Result() {
    }

    /**
     * 构建自定义响应（无数据）
     * @param httpStatus 状态码
     * @param messageText 消息内容
     * @return E3Result 实例
     */
    public static E3Result build(Integer httpStatus, String messageText) {
        return new E3Result(httpStatus, messageText, null);
    }

    /**
     * 全参数构造函数
     * @param httpStatus 状态码
     * @param messageText 消息内容
     * @param resultData 数据对象
     */
    public E3Result(Integer httpStatus, String messageText, Object resultData) {
        this.statusCode = httpStatus;
        this.responseMessage = messageText;
        this.responseData = resultData;
    }

    /**
     * 成功响应构造函数（默认状态码200）
     * @param businessData 业务数据
     */
    public E3Result(Object businessData) {
        this.statusCode = 200;
        this.responseMessage = "OK";
        this.responseData = businessData;
    }

    /**
     * 获取状态码
     * @return HTTP 状态码
     */
    public Integer getStatus() {
        return this.statusCode;
    }

    /**
     * 设置状态码
     * @param httpStatus 新的状态码
     */
    public void setStatus(Integer httpStatus) {
        this.statusCode = httpStatus;
    }

    /**
     * 获取响应消息
     * @return 消息文本
     */
    public String getMsg() {
        return this.responseMessage;
    }

    /**
     * 设置响应消息
     * @param messageText 新的消息内容
     */
    public void setMsg(String messageText) {
        this.responseMessage = messageText;
    }

    /**
     * 获取响应数据
     * @return 数据对象
     */
    public Object getData() {
        return this.responseData;
    }

    /**
     * 设置响应数据
     * @param businessData 新的数据对象
     */
    public void setData(Object businessData) {
        this.responseData = businessData;
    }

    /**
     * 将 JSON 字符串转换为 E3Result 对象（包含 POJO 数据）
     * <p>适用于复杂对象类型的反序列化</p>
     * 
     * @param jsonString JSON 格式字符串
     * @param targetClass 目标数据类型
     * @return E3Result 对象，失败返回 null
     */
    public static E3Result formatToPojo(String jsonString, Class<?> targetClass) {
        try {
            if (targetClass == null) {
                return JSON_MAPPER.readValue(jsonString, E3Result.class);
            }
            
            JsonNode rootNode = JSON_MAPPER.readTree(jsonString);
            JsonNode dataNode = rootNode.get("data");
            Object convertedObject = null;
            
            if (targetClass != null && dataNode != null) {
                if (dataNode.isObject()) {
                    convertedObject = JSON_MAPPER.readValue(dataNode.traverse(), targetClass);
                } else if (dataNode.isTextual()) {
                    convertedObject = JSON_MAPPER.readValue(dataNode.asText(), targetClass);
                }
            }
            
            return build(
                rootNode.get("status").intValue(), 
                rootNode.get("msg").asText(), 
                convertedObject
            );
        } catch (Exception ex) {
            return null;
        }
    }

    /**
     * 将简单 JSON 字符串转换为 E3Result 对象
     * <p>适用于不含复杂数据的响应</p>
     * 
     * @param jsonString JSON 字符串
     * @return E3Result 对象，失败返回 null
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
     * 将 JSON 数组转换为 E3Result 对象（数据为 List 集合）
     * <p>适用于返回列表的接口响应</p>
     * 
     * @param jsonString JSON 字符串
     * @param elementClass 集合元素类型
     * @return E3Result 对象，data 字段包含 List<T>
     */
    public static E3Result formatToList(String jsonString, Class<?> elementClass) {
        try {
            JsonNode rootNode = JSON_MAPPER.readTree(jsonString);
            JsonNode dataNode = rootNode.get("data");
            Object listObject = null;
            
            if (dataNode != null && dataNode.isArray() && dataNode.size() > 0) {
                listObject = JSON_MAPPER.readValue(
                    dataNode.traverse(),
                    JSON_MAPPER.getTypeFactory().constructCollectionType(List.class, elementClass)
                );
            }
            
            return build(
                rootNode.get("status").intValue(), 
                rootNode.get("msg").asText(), 
                listObject
            );
        } catch (Exception ex) {
            return null;
        }
    }

}
