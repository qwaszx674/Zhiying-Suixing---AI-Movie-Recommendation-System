package com.dream.po;

/**
 * ================================================
 * 电影查询条件封装类
 * ================================================
 * 功能：封装电影列表查询的分页和筛选条件
 * 
 * @author whk
 * ================================================
 */
public class Query{
    
    /** 电影名称（模糊搜索） */
    private String searchMovieName;

    /** 分类 ID（精确筛选） */
    private int filterCategoryId;
    
    /** 当前页码 */
    private Integer currentPage;
    
    /** 每页显示条数（默认 5 条） */
    private Integer pageSize = 5;
    
    /** 查询起始行（自动计算） */
    private Integer queryStartRow = 0;

    /**
     * 获取电影名称
     * @return 电影名
     */
    public String getMovieName() {
        return searchMovieName;
    }

    /**
     * 获取当前页码
     * @return 页码
     */
    public Integer getPage() {
        return currentPage;
    }

    /**
     * 获取每页显示条数
     * @return 每页大小
     */
    public Integer getSize() {
        return pageSize;
    }

    /**
     * 获取查询起始行
     * @return 起始行号
     */
    public Integer getStartRow() {
        return queryStartRow;
    }

    /**
     * 设置电影名称
     * @param searchMovieName 电影名
     */
    public void setMovieName(String searchMovieName) {
        this.searchMovieName = searchMovieName;
    }

    /**
     * 设置当前页码
     * @param currentPage 页码
     */
    public void setPage(Integer currentPage) {
        this.currentPage = currentPage;
    }

    /**
     * 设置每页显示条数
     * @param pageSize 每页大小
     */
    public void setSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    /**
     * 设置查询起始行
     * @param queryStartRow 起始行号
     */
    public void setStartRow(Integer queryStartRow) {
        this.queryStartRow = queryStartRow;
    }
    
    /**
     * 获取分类 ID
     * @return 分类 ID
     */
    public int getCategoryId() {
        return filterCategoryId;
    }

    /**
     * 设置分类 ID
     * @param filterCategoryId 分类 ID
     */
    public void setCategoryId(int filterCategoryId) {
        this.filterCategoryId = filterCategoryId;
    }
}
