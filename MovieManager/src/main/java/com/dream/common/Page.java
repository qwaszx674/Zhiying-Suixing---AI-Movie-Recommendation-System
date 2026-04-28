package com.dream.common;


import java.util.List;

/**
 * ================================================
 * 分页数据封装类（后台管理系统）
 * ================================================

 * 功能：
 * - 封装分页查询结果（总记录数、当前页、每页大小、数据列表）
 * - 支持泛型数据类型
 * - 适配 Bootstrap Table、EasyUI 等前端组件
 * 
 * 使用场景：
 * - 电影列表分页
 * - 用户管理分页
 * - 评论审核分页
 * 
 * @author 309

 * ================================================
 */
public class Page<T> {

    /** 总记录数（数据库查询结果总数） */
    private int totalRecords;

    /** 当前页码（从1开始） */
    private int currentPage;

    /** 每页显示条数（默认10/20/50） */
    private int pageSize;

    /** 当前页的数据列表（泛型类型） */
    private List<T> dataList;

    /**
     * 获取总记录数
     * @return 总记录数
     */
    public int getTotal() {
        return totalRecords;
    }

    /**
     * 设置总记录数
     * @param totalRecords 新的总记录数
     */
    public void setTotal(int totalRecords) {
        this.totalRecords = totalRecords;
    }

    /**
     * 获取当前页码
     * @return 当前页码
     */
    public int getPage() {
        return currentPage;
    }

    /**
     * 设置当前页码
     * @param currentPage 新的当前页码
     */
    public void setPage(int currentPage) {
        this.currentPage = currentPage;
    }

    /**
     * 获取每页显示条数
     * @return 每页大小
     */
    public int getSize() {
        return pageSize;
    }

    /**
     * 设置每页显示条数
     * @param pageSize 新的每页大小
     */
    public void setSize(int pageSize) {
        this.pageSize = pageSize;
    }

    /**
     * 获取当前页的数据列表
     * @return 数据列表
     */
    public List<T> getRows() {
        return dataList;
    }

    /**
     * 设置当前页的数据列表
     * @param dataList 新的数据列表
     */
    public void setRows(List<T> dataList) {
        this.dataList = dataList;
    }
}