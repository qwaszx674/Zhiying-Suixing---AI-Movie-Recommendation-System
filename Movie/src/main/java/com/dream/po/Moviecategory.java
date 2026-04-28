package com.dream.po;

import java.io.Serializable;
import java.util.Objects;

/**
 * 电影-分类关联实体类
 * <p>存储电影与分类的多对多关系映射</p>
 * 
 * @author Movie System Team
 * @version 2.0
 */
public class Moviecategory implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /** 关联记录ID */
    private Integer movcatid;

    /** 电影ID */
    private Integer movieid;

    /** 分类ID */
    private Integer categoryid;

    /**
     * 默认构造函数
     */
    public Moviecategory() {
    }

    /**
     * 带参数构造函数
     * @param movieid 电影ID
     * @param categoryid 分类ID
     */
    public Moviecategory(Integer movieid, Integer categoryid) {
        this.movieid = movieid;
        this.categoryid = categoryid;
    }

    /**
     * 获取关联记录ID
     * @return 记录ID
     */
    public Integer getMovcatid() {
        return this.movcatid;
    }

    /**
     * 设置关联记录ID
     * @param relationId 关联ID
     */
    public void setMovcatid(Integer relationId) {
        this.movcatid = relationId;
    }

    /**
     * 获取电影ID
     * @return 电影ID
     */
    public Integer getMovieid() {
        return this.movieid;
    }

    /**
     * 设置电影ID
     * @param filmId 电影ID
     */
    public void setMovieid(Integer filmId) {
        this.movieid = filmId;
    }

    /**
     * 获取分类ID
     * @return 分类ID
     */
    public Integer getCategoryid() {
        return this.categoryid;
    }

    /**
     * 设置分类ID
     * @param genreId 分类ID
     */
    public void setCategoryid(Integer genreId) {
        this.categoryid = genreId;
    }

    /**
     * 判断关联是否有效
     * @return true-有效，false-无效
     */
    public boolean isValid() {
        return movieid != null && categoryid != null;
    }

    /**
     * 重写 equals 方法
     * @param obj 比较对象
     * @return 是否相等
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Moviecategory other = (Moviecategory) obj;
        return Objects.equals(movieid, other.movieid) && 
               Objects.equals(categoryid, other.categoryid);
    }

    /**
     * 重写 hashCode 方法
     * @return 哈希值
     */
    @Override
    public int hashCode() {
        return Objects.hash(movieid, categoryid);
    }

    /**
     * 重写 toString 方法
     * @return 字符串表示
     */
    @Override
    public String toString() {
        return "Moviecategory{" +
               "movcatid=" + movcatid +
               ", movieid=" + movieid +
               ", categoryid=" + categoryid +
               '}';
    }
}