package com.dream.po;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

/**
 * 动态查询参数封装类
 * <p>用于传递电影查询的不同维度参数，支持分类筛选、排序、分页等功能</p>
 * 
 * @author whk
 * @version 4.0
 */
public class Selectquery implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /** 分类ID */
    private Integer categoryId;
    
    /** 用户ID */
    private Integer userId;
    
    /** 查询限制数量 */
    private Integer limit;
    
    /** 喜好标志位 */
    private Integer likeFlag;
    
    /** 排序字段 */
    private String sortField;
    
    /** 电影ID列表 */
    private String movieIdList;
    
    /** 页码 */
    private Integer page;
    
    /** 每页数量 */
    private Integer pageSize;
    
    /** 搜索关键词 */
    private String keyword;
    
    /** 排序方向（asc/desc） */
    private String sortDirection;
    
    /** 开始日期 */
    private Date startDate;
    
    /** 结束日期 */
    private Date endDate;
    
    /** 最低评分 */
    private Double minRating;
    
    /** 最高评分 */
    private Double maxRating;
    
    /** 地区 */
    private String region;
    
    /** 年份 */
    private Integer year;

    /**
     * 默认构造函数
     */
    public Selectquery() {
        super();
    }

    /**
     * 获取分类ID
     * @return 分类ID
     */
    public Integer getCategoryId() {
        return categoryId;
    }

    /**
     * 设置分类ID
     * @param categoryId 分类ID
     */
    public void setCategoryId(Integer categoryId) {
        this.categoryId = categoryId;
    }

    /**
     * 获取用户ID
     * @return 用户ID
     */
    public Integer getUserId() {
        return userId;
    }

    /**
     * 设置用户ID
     * @param userId 用户ID
     */
    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    /**
     * 获取查询限制数量
     * @return 限制数量
     */
    public Integer getLimit() {
        return limit;
    }

    /**
     * 设置查询限制数量
     * @param limit 限制数量
     */
    public void setLimit(Integer limit) {
        if (limit != null && limit < 0) {
            throw new IllegalArgumentException("限制数量不能为负数");
        }
        this.limit = limit;
    }

    /**
     * 获取喜好标志位
     * @return 喜好标志
     */
    public Integer getLikeFlag() {
        return likeFlag;
    }

    /**
     * 设置喜好标志位
     * @param likeFlag 喜好标志
     */
    public void setLikeFlag(Integer likeFlag) {
        this.likeFlag = likeFlag;
    }

    /**
     * 获取排序字段
     * @return 排序字段
     */
    public String getSortField() {
        return sortField;
    }

    /**
     * 设置排序字段
     * @param sortField 排序字段
     */
    public void setSortField(String sortField) {
        this.sortField = sortField;
    }

    /**
     * 获取电影ID列表
     * @return 电影ID列表
     */
    public String getMovieIdList() {
        return movieIdList;
    }

    /**
     * 设置电影ID列表
     * @param movieIdList 电影ID列表
     */
    public void setMovieIdList(String movieIdList) {
        this.movieIdList = movieIdList;
    }

    /**
     * 获取页码
     * @return 页码
     */
    public Integer getPage() {
        return page;
    }

    /**
     * 设置页码
     * @param page 页码
     */
    public void setPage(Integer page) {
        if (page != null && page < 1) {
            throw new IllegalArgumentException("页码必须大于0");
        }
        this.page = page;
    }

    /**
     * 获取每页数量
     * @return 每页数量
     */
    public Integer getPageSize() {
        return pageSize;
    }

    /**
     * 设置每页数量
     * @param pageSize 每页数量
     */
    public void setPageSize(Integer pageSize) {
        if (pageSize != null && (pageSize < 1 || pageSize > 100)) {
            throw new IllegalArgumentException("每页数量必须在1-100之间");
        }
        this.pageSize = pageSize;
    }

    /**
     * 获取搜索关键词
     * @return 搜索关键词
     */
    public String getKeyword() {
        return keyword;
    }

    /**
     * 设置搜索关键词
     * @param keyword 搜索关键词
     */
    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    /**
     * 获取排序方向
     * @return 排序方向
     */
    public String getSortDirection() {
        return sortDirection;
    }

    /**
     * 设置排序方向
     * @param sortDirection 排序方向
     */
    public void setSortDirection(String sortDirection) {
        if (sortDirection != null && !sortDirection.equals("asc") && !sortDirection.equals("desc")) {
            throw new IllegalArgumentException("排序方向必须是asc或desc");
        }
        this.sortDirection = sortDirection;
    }

    /**
     * 获取开始日期
     * @return 开始日期
     */
    public Date getStartDate() {
        return startDate;
    }

    /**
     * 设置开始日期
     * @param startDate 开始日期
     */
    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    /**
     * 获取结束日期
     * @return 结束日期
     */
    public Date getEndDate() {
        return endDate;
    }

    /**
     * 设置结束日期
     * @param endDate 结束日期
     */
    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    /**
     * 获取最低评分
     * @return 最低评分
     */
    public Double getMinRating() {
        return minRating;
    }

    /**
     * 设置最低评分
     * @param minRating 最低评分
     */
    public void setMinRating(Double minRating) {
        if (minRating != null && (minRating < 0 || minRating > 10)) {
            throw new IllegalArgumentException("评分必须在0-10之间");
        }
        this.minRating = minRating;
    }

    /**
     * 获取最高评分
     * @return 最高评分
     */
    public Double getMaxRating() {
        return maxRating;
    }

    /**
     * 设置最高评分
     * @param maxRating 最高评分
     */
    public void setMaxRating(Double maxRating) {
        if (maxRating != null && (maxRating < 0 || maxRating > 10)) {
            throw new IllegalArgumentException("评分必须在0-10之间");
        }
        this.maxRating = maxRating;
    }

    /**
     * 获取地区
     * @return 地区
     */
    public String getRegion() {
        return region;
    }

    /**
     * 设置地区
     * @param region 地区
     */
    public void setRegion(String region) {
        this.region = region;
    }

    /**
     * 获取年份
     * @return 年份
     */
    public Integer getYear() {
        return year;
    }

    /**
     * 设置年份
     * @param year 年份
     */
    public void setYear(Integer year) {
        if (year != null && (year < 1900 || year > 2100)) {
            throw new IllegalArgumentException("年份必须在1900-2100之间");
        }
        this.year = year;
    }

    // ==================== 业务增强方法 ====================

    /**
     * 验证查询参数是否有效
     * @return true表示参数有效
     */
    @SuppressWarnings("unused")
    public boolean isValid() {
        return (categoryId != null || userId != null || keyword != null || 
                region != null || year != null || minRating != null);
    }

    /**
     * 获取偏移量（用于SQL的LIMIT OFFSET）
     * @return 偏移量
     */
    @SuppressWarnings("unused")
    public int getOffset() {
        if (page == null || pageSize == null) {
            return 0;
        }
        return (page - 1) * pageSize;
    }

    /**
     * 获取有效的限制数量
     * @return 限制数量，默认20
     */
    @SuppressWarnings("unused")
    public int getEffectiveLimit() {
        if (limit == null || limit < 0) {
            return 20;
        }
        return Math.min(limit, 100);
    }

    /**
     * 获取有效的每页数量
     * @return 每页数量，默认20
     */
    @SuppressWarnings("unused")
    public int getEffectivePageSize() {
        if (pageSize == null || pageSize < 1) {
            return 20;
        }
        return Math.min(pageSize, 100);
    }

    /**
     * 获取有效的页码
     * @return 页码，默认1
     */
    @SuppressWarnings("unused")
    public int getEffectivePage() {
        if (page == null || page < 1) {
            return 1;
        }
        return page;
    }

    /**
     * 解析电影ID列表
     * @return 电影ID列表
     */
    @SuppressWarnings("unused")
    public List<Integer> parseMovieIdList() {
        if (movieIdList == null || movieIdList.trim().isEmpty()) {
            return Arrays.asList();
        }
        try {
            String[] ids = movieIdList.split(",");
            return Arrays.stream(ids)
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .map(Integer::parseInt)
                .collect(java.util.stream.Collectors.toList());
        } catch (NumberFormatException e) {
            return Arrays.asList();
        }
    }

    /**
     * 构建完整的排序子句
     * @return 排序子句
     */
    @SuppressWarnings("unused")
    public String buildOrderByClause() {
        if (sortField == null || sortField.trim().isEmpty()) {
            return null;
        }
        
        StringBuilder orderBy = new StringBuilder(sortField);
        if (sortDirection != null && (sortDirection.equals("asc") || sortDirection.equals("desc"))) {
            orderBy.append(" ").append(sortDirection.toUpperCase());
        } else {
            orderBy.append(" DESC");
        }
        
        return orderBy.toString();
    }

    /**
     * 检查是否有分页参数
     * @return true表示有分页
     */
    @SuppressWarnings("unused")
    public boolean hasPagination() {
        return page != null && pageSize != null;
    }

    /**
     * 检查是否有日期范围
     * @return true表示有日期范围
     */
    @SuppressWarnings("unused")
    public boolean hasDateRange() {
        return startDate != null || endDate != null;
    }

    /**
     * 检查是否有评分范围
     * @return true表示有评分范围
     */
    @SuppressWarnings("unused")
    public boolean hasRatingRange() {
        return minRating != null || maxRating != null;
    }

    /**
     * 检查是否有关键词
     * @return true表示有关键词
     */
    @SuppressWarnings("unused")
    public boolean hasKeyword() {
        return keyword != null && !keyword.trim().isEmpty();
    }

    /**
     * 重置所有查询条件
     */
    @SuppressWarnings("unused")
    public void reset() {
        this.categoryId = null;
        this.userId = null;
        this.limit = null;
        this.likeFlag = null;
        this.sortField = null;
        this.movieIdList = null;
        this.page = null;
        this.pageSize = null;
        this.keyword = null;
        this.sortDirection = null;
        this.startDate = null;
        this.endDate = null;
        this.minRating = null;
        this.maxRating = null;
        this.region = null;
        this.year = null;
    }

    /**
     * 重写toString方法
     * @return 字符串表示
     */
    @Override
    public String toString() {
        return "Selectquery{" +
               "categoryId=" + categoryId +
               ", userId=" + userId +
               ", limit=" + limit +
               ", likeFlag=" + likeFlag +
               ", sortField='" + sortField + '\'' +
               ", page=" + page +
               ", pageSize=" + pageSize +
               ", keyword='" + keyword + '\'' +
               ", sortDirection='" + sortDirection + '\'' +
               ", startDate=" + startDate +
               ", endDate=" + endDate +
               ", minRating=" + minRating +
               ", maxRating=" + maxRating +
               ", region='" + region + '\'' +
               ", year=" + year +
               '}';
    }

    /**
     * 转换为简要描述
     * @return 简要描述字符串
     */
    @SuppressWarnings("unused")
    public String toBriefString() {
        StringBuilder sb = new StringBuilder("Query[");
        if (categoryId != null) sb.append("category=").append(categoryId).append(", ");
        if (userId != null) sb.append("user=").append(userId).append(", ");
        if (keyword != null) sb.append("keyword='").append(keyword).append("', ");
        if (year != null) sb.append("year=").append(year).append(", ");
        if (region != null) sb.append("region='").append(region).append("', ");
        if (hasPagination()) sb.append("page=").append(page).append("/").append(pageSize).append(", ");
        sb.append("]");
        return sb.toString().replace(", ]", "]");
    }

    /**
     * 构建器类
     */
    public static class Builder {
        private Integer categoryId;
        private Integer userId;
        private Integer limit;
        private Integer likeFlag;
        private String sortField;
        private String movieIdList;
        private Integer page;
        private Integer pageSize;
        private String keyword;
        private String sortDirection;
        private Date startDate;
        private Date endDate;
        private Double minRating;
        private Double maxRating;
        private String region;
        private Integer year;

        public Builder() {
        }

        public Builder categoryId(Integer categoryId) {
            this.categoryId = categoryId;
            return this;
        }

        public Builder userId(Integer userId) {
            this.userId = userId;
            return this;
        }

        public Builder limit(Integer limit) {
            this.limit = limit;
            return this;
        }

        public Builder likeFlag(Integer likeFlag) {
            this.likeFlag = likeFlag;
            return this;
        }

        public Builder sortField(String sortField) {
            this.sortField = sortField;
            return this;
        }

        public Builder movieIdList(String movieIdList) {
            this.movieIdList = movieIdList;
            return this;
        }

        public Builder page(Integer page) {
            this.page = page;
            return this;
        }

        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public Builder keyword(String keyword) {
            this.keyword = keyword;
            return this;
        }

        public Builder sortDirection(String sortDirection) {
            this.sortDirection = sortDirection;
            return this;
        }

        public Builder startDate(Date startDate) {
            this.startDate = startDate;
            return this;
        }

        public Builder endDate(Date endDate) {
            this.endDate = endDate;
            return this;
        }

        public Builder minRating(Double minRating) {
            this.minRating = minRating;
            return this;
        }

        public Builder maxRating(Double maxRating) {
            this.maxRating = maxRating;
            return this;
        }

        public Builder region(String region) {
            this.region = region;
            return this;
        }

        public Builder year(Integer year) {
            this.year = year;
            return this;
        }

        public Selectquery build() {
            Selectquery query = new Selectquery();
            query.setCategoryId(this.categoryId);
            query.setUserId(this.userId);
            query.setLimit(this.limit);
            query.setLikeFlag(this.likeFlag);
            query.setSortField(this.sortField);
            query.setMovieIdList(this.movieIdList);
            query.setPage(this.page);
            query.setPageSize(this.pageSize);
            query.setKeyword(this.keyword);
            query.setSortDirection(this.sortDirection);
            query.setStartDate(this.startDate);
            query.setEndDate(this.endDate);
            query.setMinRating(this.minRating);
            query.setMaxRating(this.maxRating);
            query.setRegion(this.region);
            query.setYear(this.year);
            return query;
        }
    }

    /**
     * 创建构建器实例
     * @return 构建器
     */
    public static Builder builder() {
        return new Builder();
    }
}
