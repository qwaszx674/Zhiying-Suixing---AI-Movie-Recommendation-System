package com.dream.po;

import java.io.Serializable;

/**
 * 电影分类实体类
 * <p>存储电影的类型分类信息</p>
 * 
 * @author Movie System Team
 * @version 2.0
 */
public class Category implements Serializable {
    
    /** 分类唯一标识ID */
    private Integer categoryid;

    /** 分类名称 */
    private String category;

    /**
     * 获取分类ID
     * @return 分类ID
     */
    public Integer getCategoryid() {
        return this.categoryid;
    }

    /**
     * 设置分类ID
     * @param typeId 分类ID
     */
    public void setCategoryid(Integer typeId) {
        this.categoryid = typeId;
    }

    /**
     * 获取分类名称
     * @return 分类名称
     */
    public String getCategory() {
        return this.category;
    }

    /**
     * 设置分类名称（自动去除首尾空格）
     * @param categoryName 分类名称
     */
    public void setCategory(String categoryName) {
        if (categoryName != null) {
            this.category = categoryName.trim();
        } else {
            this.category = null;
        }
    }
}