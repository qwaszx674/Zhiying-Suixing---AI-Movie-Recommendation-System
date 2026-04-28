package com.dream.po;

import java.io.Serializable;
import java.util.Objects;

/**
 * ================================================
 * 电影分类实体类
 * ================================================
 * 对应数据库表：category
 * 支持序列化传输、数据验证和便捷操作
 * 
 * @author whk
 * @version 2.0
 * ================================================
 */
public class Category implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /** 分类 ID（主键） */
    private Integer categoryId;

    /** 分类名称 */
    private String categoryName;

    /** 默认构造函数 */
    public Category() {
    }

    /**
     * 构造完整的分类对象
     * @param categoryId 分类ID
     * @param categoryName 分类名称
     */
    public Category(Integer categoryId, String categoryName) {
        this.categoryId = categoryId;
        this.categoryName = categoryName;
    }

    /**
     * 构造简化的分类对象（仅名称）
     * @param categoryName 分类名称
     */
    public Category(String categoryName) {
        this.categoryName = categoryName;
    }

    /**
     * 获取分类 ID
     * @return 分类 ID
     */
    public Integer getCategoryid() {
        return categoryId;
    }

    /**
     * 设置分类 ID
     * @param categoryId 分类 ID
     */
    public void setCategoryid(Integer categoryId) {
        this.categoryId = categoryId;
    }

    /**
     * 获取分类名称
     * @return 分类名
     */
    public String getCategory() {
        return categoryName;
    }

    /**
     * 设置分类名称
     * @param categoryName 分类名（去除首尾空格）
     */
    public void setCategory(String categoryName) {
        this.categoryName = categoryName == null ? null : categoryName.trim();
    }

    // ==================== 业务增强方法 ====================

    /**
     * 获取分类名称（带默认值）
     * @param defaultValue 默认值
     * @return 分类名称，如果为空则返回默认值
     */
    public String getCategoryWithDefault(String defaultValue) {
        return (categoryName != null && !categoryName.trim().isEmpty()) 
               ? categoryName 
               : defaultValue;
    }

    /**
     * 获取分类名称的大写形式
     * @return 大写分类名
     */
    public String getCategoryUpperCase() {
        return categoryName != null ? categoryName.toUpperCase() : null;
    }

    /**
     * 获取分类名称的小写形式
     * @return 小写分类名
     */
    public String getCategoryLowerCase() {
        return categoryName != null ? categoryName.toLowerCase() : null;
    }

    /**
     * 检查分类名称是否有效
     * @return true表示名称非空且长度合理
     */
    public boolean hasValidName() {
        return categoryName != null && 
               !categoryName.trim().isEmpty() && 
               categoryName.length() >= 2 && 
               categoryName.length() <= 50;
    }

    /**
     * 检查分类ID是否有效
     * @return true表示ID大于0
     */
    public boolean hasValidId() {
        return categoryId != null && categoryId > 0;
    }

    /**
     * 验证分类对象的完整性
     * @return true表示对象有效
     */
    public boolean isValid() {
        return hasValidId() && hasValidName();
    }

    /**
     * 清理分类名称（去除首尾空格和多余空白）
     */
    public void cleanCategoryName() {
        if (categoryName != null) {
            this.categoryName = categoryName.trim().replaceAll("\\s+", " ");
        }
    }

    /**
     * 判断是否为系统预设分类
     * @return true表示是预设分类（ID较小的）
     */
    public boolean isSystemCategory() {
        return categoryId != null && categoryId <= 100;
    }

    /**
     * 判断是否为用户自定义分类
     * @return true表示是用户自定义分类
     */
    public boolean isUserDefined() {
        return !isSystemCategory();
    }

    /**
     * 获取分类的显示名称（带格式化）
     * @return 格式化后的分类名称
     */
    public String getDisplayName() {
        if (categoryName == null) return "";
        
        // 首字母大写，其余小写
        String trimmed = categoryName.trim();
        if (trimmed.isEmpty()) return "";
        
        if (trimmed.length() == 1) {
            return trimmed.toUpperCase();
        }
        
        return Character.toUpperCase(trimmed.charAt(0)) + 
               trimmed.substring(1).toLowerCase();
    }

    /**
     * 获取分类的描述信息
     * @return 描述字符串
     */
    public String getDescription() {
        return "分类: " + getDisplayName() + " (ID: " + categoryId + ")";
    }

    /**
     * 创建分类的副本
     * @return 新的Category对象
     */
    public Category clone() {
        Category copy = new Category();
        copy.setCategoryid(this.categoryId);
        copy.setCategory(this.categoryName);
        return copy;
    }

    /**
     * 合并另一个分类的信息
     * @param other 另一个分类对象
     */
    public void mergeFrom(Category other) {
        if (other == null) return;
        
        if (this.categoryId == null && other.categoryId != null) {
            this.categoryId = other.categoryId;
        }
        
        if (other.categoryName != null && 
            !other.categoryName.trim().isEmpty()) {
            this.categoryName = other.categoryName.trim();
        }
    }

    @Override
    public String toString() {
        return "Category{" +
               "categoryId=" + categoryId +
               ", categoryName='" + categoryName + '\'' +
               ", displayName='" + getDisplayName() + '\'' +
               ", valid=" + isValid() +
               '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        Category other = (Category) obj;
        
        if (categoryId == null || other.categoryId == null) {
            return false;
        }
        
        return categoryId.equals(other.categoryId);
    }

    @Override
    public int hashCode() {
        return categoryId != null ? categoryId.hashCode() : 0;
    }
}