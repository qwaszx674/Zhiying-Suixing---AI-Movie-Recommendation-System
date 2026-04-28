package com.dream.po;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 用户影评查询条件构建器
 * <p>用于动态生成review表的SQL查询条件，支持多条件组合、排序和去重</p>
 * 
 * @author whk
 * @version 3.0
 * @see Review
 */
public class ReviewExample implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /** SQL排序子句 */
    protected String orderByClause;

    /** DISTINCT去重标志 */
    protected boolean distinct;

    /** OR条件组列表 */
    protected List<Criteria> orCriteriaList;

    /**
     * 构造查询示例对象，初始化条件集合
     */
    public ReviewExample() {
        this.orCriteriaList = new ArrayList<>();
    }

    /**
     * 设置ORDER BY排序表达式
     * @param orderByClause 排序字符串，如 "reviewtime DESC"
     */
    public void setOrderByClause(String orderByClause) {
        this.orderByClause = orderByClause;
    }

    /**
     * 获取当前配置的排序子句
     * @return 排序字符串
     */
    public String getOrderByClause() {
        return this.orderByClause;
    }

    /**
     * 配置是否使用DISTINCT关键字去重
     * @param distinct true表示启用去重
     */
    public void setDistinct(boolean distinct) {
        this.distinct = distinct;
    }

    /**
     * 判断是否启用了DISTINCT去重
     * @return 去重标志
     */
    public boolean isDistinct() {
        return this.distinct;
    }

    /**
     * 获取所有OR连接的条件组
     * @return 条件组列表
     */
    public List<Criteria> getOredCriteria() {
        return this.orCriteriaList;
    }

    /**
     * 手动添加一个OR条件组
     * @param criteria 已构建的条件对象
     */
    public void or(Criteria criteria) {
        if (criteria != null) {
            this.orCriteriaList.add(criteria);
        }
    }

    /**
     * 创建新的OR条件组并返回
     * @return 新创建的Criteria对象
     */
    public Criteria or() {
        Criteria newObj = this.createCriteriaInternal();
        this.orCriteriaList.add(newObj);
        return newObj;
    }

    /**
     * 创建主查询条件（仅在不存在时创建）
     * @return 主条件对象
     */
    public Criteria createCriteria() {
        Criteria newObj = this.createCriteriaInternal();
        if (this.orCriteriaList.isEmpty()) {
            this.orCriteriaList.add(newObj);
        }
        return newObj;
    }

    /**
     * 内部方法：实例化新的Criteria对象
     * @return 新的Criteria实例
     */
    protected Criteria createCriteriaInternal() {
        return new Criteria();
    }

    /**
     * 清空所有已配置的查询条件和选项
     */
    public void clear() {
        if (this.orCriteriaList != null) {
            this.orCriteriaList.clear();
        }
        this.orderByClause = null;
        this.distinct = false;
    }

    /**
     * 生成缓存键（用于Redis等缓存系统）
     * @return 唯一的缓存键字符串
     */
    public String generateCacheKey() {
        StringBuilder key = new StringBuilder("review:query:");
        key.append("distinct:").append(distinct).append(":");
        if (orderByClause != null) {
            key.append("order:").append(orderByClause.replaceAll("\\s+", "_")).append(":");
        }
        key.append("criteria:").append(orCriteriaList.size());
        return key.toString();
    }

    /**
     * 重写toString方法
     * @return 字符串表示
     */
    @Override
    public String toString() {
        return "ReviewExample{" +
               "orderByClause='" + orderByClause + '\'' +
               ", distinct=" + distinct +
               ", criteriaCount=" + (orCriteriaList != null ? orCriteriaList.size() : 0) +
               '}';
    }

    /**
     * 根据用户ID查询影评（静态工厂方法）
     * @param userId 用户ID
     * @return ReviewExample
     */
    public static ReviewExample createByUserId(Integer userId) {
        ReviewExample example = new ReviewExample();
        Criteria criteria = example.createCriteria();
        criteria.andUseridEqualTo(userId);
        return example;
    }

    /**
     * 根据电影ID查询影评（静态工厂方法）
     * @param movieId 电影ID
     * @return ReviewExample
     */
    public static ReviewExample createByMovieId(Integer movieId) {
        ReviewExample example = new ReviewExample();
        Criteria criteria = example.createCriteria();
        criteria.andMovieidEqualTo(movieId);
        return example;
    }

    /**
     * 查询某用户对某电影的影评（静态工厂方法）
     * @param userId 用户ID
     * @param movieId 电影ID
     * @return ReviewExample
     */
    public static ReviewExample createByUserAndMovie(Integer userId, Integer movieId) {
        ReviewExample example = new ReviewExample();
        Criteria criteria = example.createCriteria();
        criteria.andUseridEqualTo(userId);
        criteria.andMovieidEqualTo(movieId);
        return example;
    }

    /**
     * 查询高评分影评（静态工厂方法）
     * @param minRating 最小评分
     * @return ReviewExample
     */
    public static ReviewExample createByMinRating(Double minRating) {
        ReviewExample example = new ReviewExample();
        Criteria criteria = example.createCriteria();
        criteria.andStarGreaterThanOrEqualTo(minRating);
        return example;
    }

    // ==================== 高级搜索功能 ====================

    /**
     * 按用户和评分组合查询（静态工厂方法）
     * @param userId 用户ID
     * @param minRating 最低评分
     * @return ReviewExample
     */
    @SuppressWarnings("unused")
    public static ReviewExample createByUserAndMinRating(Integer userId, Double minRating) {
        ReviewExample example = new ReviewExample();
        Criteria criteria = example.createCriteria();
        criteria.andUseridEqualTo(userId);
        criteria.andStarGreaterThanOrEqualTo(minRating);
        return example;
    }

    /**
     * 查询用户的优质评论（静态工厂方法）
     * @param userId 用户ID
     * @param minStar 最低评分
     * @return ReviewExample
     */
    @SuppressWarnings("unused")
    public static ReviewExample createUserQualityReviews(Integer userId, Double minStar) {
        ReviewExample example = new ReviewExample();
        Criteria criteria = example.createCriteria();
        criteria.andUseridEqualTo(userId);
        criteria.andStarGreaterThanOrEqualTo(minStar);
        criteria.orderByStarDesc();
        return example;
    }

    /**
     * 查询电影的热门评论（静态工厂方法）
     * @param movieId 电影ID
     * @param limit 限制数量
     * @return ReviewExample
     */
    @SuppressWarnings("unused")
    public static ReviewExample createMovieHotReviews(Integer movieId, Integer limit) {
        ReviewExample example = new ReviewExample();
        Criteria criteria = example.createCriteria();
        criteria.andMovieidEqualTo(movieId);
        criteria.andStarGreaterThanOrEqualTo(4.0);
        example.setOrderByClause("star DESC, reviewtime DESC LIMIT " + (limit != null ? limit : 10));
        return example;
    }

    /**
     * 查询最新评论（静态工厂方法）
     * @param offset 偏移量
     * @param limit 每页数量
     * @return ReviewExample
     */
    @SuppressWarnings("unused")
    public static ReviewExample createLatestReviews(int offset, int limit) {
        ReviewExample example = new ReviewExample();
        example.setOrderByClause("reviewtime DESC LIMIT " + offset + ", " + limit);
        return example;
    }

    /**
     * 按评分分组统计（静态工厂方法）
     * @return ReviewExample
     */
    @SuppressWarnings("unused")
    public static ReviewExample createGroupByRating() {
        ReviewExample example = new ReviewExample();
        example.setOrderByClause("COUNT(*) as count, star GROUP BY star ORDER BY count DESC");
        return example;
    }

    /**
     * 抽象条件生成基类
     * <p>封装review表所有字段的查询条件构建方法</p>
     */
    protected abstract static class GeneratedCriteria {
        
        protected List<Criterion> criterionList;

        protected GeneratedCriteria() {
            super();
            this.criterionList = new ArrayList<>();
        }

        /**
         * 验证条件列表是否有效（至少包含一个条件）
         * @return true表示条件非空
         */
        public boolean isValid() {
            return !this.criterionList.isEmpty();
        }

        /**
         * 获取全部查询条件
         * @return Criterion列表
         */
        public List<Criterion> getAllCriteria() {
            return this.criterionList;
        }

        /**
         * 获取当前条件集合
         * @return 条件列表
         */
        public List<Criterion> getCriteria() {
            return this.criterionList;
        }

        /**
         * 添加无参数的SQL条件（如 IS NULL）
         * @param sqlCondition SQL条件表达式
         */
        protected void addCriterion(String sqlCondition) {
            if (sqlCondition == null || sqlCondition.trim().isEmpty()) {
                throw new RuntimeException("SQL条件表达式不能为空");
            }
            this.criterionList.add(new Criterion(sqlCondition));
        }

        /**
         * 添加带单个参数值的SQL条件
         * @param sqlCondition SQL条件表达式
         * @param paramValue 参数值
         * @param propertyName 属性名称（用于错误提示）
         */
        protected void addCriterion(String sqlCondition, Object paramValue, String propertyName) {
            if (paramValue == null) {
                throw new RuntimeException("查询属性 [" + propertyName + "] 的值不能为null");
            }
            this.criterionList.add(new Criterion(sqlCondition, paramValue));
        }

        /**
         * 添加区间查询条件（BETWEEN...AND）
         * @param sqlCondition SQL条件表达式
         * @param startValue 起始值
         * @param endValue 结束值
         * @param propertyName 属性名称
         */
        protected void addCriterion(String sqlCondition, Object startValue, Object endValue, String propertyName) {
            if (startValue == null || endValue == null) {
                throw new RuntimeException("区间属性 [" + propertyName + "] 的边界值不能为null");
            }
            this.criterionList.add(new Criterion(sqlCondition, startValue, endValue));
        }

        // ==================== userid 字段查询方法 ====================

        public Criteria andUseridIsNull() {
            addCriterion("userid is null");
            return (Criteria) this;
        }

        public Criteria andUseridIsNotNull() {
            addCriterion("userid is not null");
            return (Criteria) this;
        }

        public Criteria andUseridEqualTo(Integer value) {
            addCriterion("userid =", value, "userid");
            return (Criteria) this;
        }

        public Criteria andUseridNotEqualTo(Integer value) {
            addCriterion("userid <>", value, "userid");
            return (Criteria) this;
        }

        public Criteria andUseridGreaterThan(Integer value) {
            addCriterion("userid >", value, "userid");
            return (Criteria) this;
        }

        public Criteria andUseridGreaterThanOrEqualTo(Integer value) {
            addCriterion("userid >=", value, "userid");
            return (Criteria) this;
        }

        public Criteria andUseridLessThan(Integer value) {
            addCriterion("userid <", value, "userid");
            return (Criteria) this;
        }

        public Criteria andUseridLessThanOrEqualTo(Integer value) {
            addCriterion("userid <=", value, "userid");
            return (Criteria) this;
        }

        public Criteria andUseridIn(List<Integer> values) {
            addCriterion("userid in", values, "userid");
            return (Criteria) this;
        }

        public Criteria andUseridNotIn(List<Integer> values) {
            addCriterion("userid not in", values, "userid");
            return (Criteria) this;
        }

        public Criteria andUseridBetween(Integer start, Integer end) {
            addCriterion("userid between", start, end, "userid");
            return (Criteria) this;
        }

        public Criteria andUseridNotBetween(Integer start, Integer end) {
            addCriterion("userid not between", start, end, "userid");
            return (Criteria) this;
        }

        // ==================== movieid 字段查询方法 ====================

        public Criteria andMovieidIsNull() {
            addCriterion("movieid is null");
            return (Criteria) this;
        }

        public Criteria andMovieidIsNotNull() {
            addCriterion("movieid is not null");
            return (Criteria) this;
        }

        public Criteria andMovieidEqualTo(Integer value) {
            addCriterion("movieid =", value, "movieid");
            return (Criteria) this;
        }

        public Criteria andMovieidNotEqualTo(Integer value) {
            addCriterion("movieid <>", value, "movieid");
            return (Criteria) this;
        }

        public Criteria andMovieidGreaterThan(Integer value) {
            addCriterion("movieid >", value, "movieid");
            return (Criteria) this;
        }

        public Criteria andMovieidGreaterThanOrEqualTo(Integer value) {
            addCriterion("movieid >=", value, "movieid");
            return (Criteria) this;
        }

        public Criteria andMovieidLessThan(Integer value) {
            addCriterion("movieid <", value, "movieid");
            return (Criteria) this;
        }

        public Criteria andMovieidLessThanOrEqualTo(Integer value) {
            addCriterion("movieid <=", value, "movieid");
            return (Criteria) this;
        }

        public Criteria andMovieidIn(List<Integer> values) {
            addCriterion("movieid in", values, "movieid");
            return (Criteria) this;
        }

        public Criteria andMovieidNotIn(List<Integer> values) {
            addCriterion("movieid not in", values, "movieid");
            return (Criteria) this;
        }

        public Criteria andMovieidBetween(Integer start, Integer end) {
            addCriterion("movieid between", start, end, "movieid");
            return (Criteria) this;
        }

        public Criteria andMovieidNotBetween(Integer start, Integer end) {
            addCriterion("movieid not between", start, end, "movieid");
            return (Criteria) this;
        }

        // ==================== content 字段查询方法 ====================

        public Criteria andContentIsNull() {
            addCriterion("content is null");
            return (Criteria) this;
        }

        public Criteria andContentIsNotNull() {
            addCriterion("content is not null");
            return (Criteria) this;
        }

        public Criteria andContentEqualTo(String value) {
            addCriterion("content =", value, "content");
            return (Criteria) this;
        }

        public Criteria andContentNotEqualTo(String value) {
            addCriterion("content <>", value, "content");
            return (Criteria) this;
        }

        public Criteria andContentGreaterThan(String value) {
            addCriterion("content >", value, "content");
            return (Criteria) this;
        }

        public Criteria andContentGreaterThanOrEqualTo(String value) {
            addCriterion("content >=", value, "content");
            return (Criteria) this;
        }

        public Criteria andContentLessThan(String value) {
            addCriterion("content <", value, "content");
            return (Criteria) this;
        }

        public Criteria andContentLessThanOrEqualTo(String value) {
            addCriterion("content <=", value, "content");
            return (Criteria) this;
        }

        public Criteria andContentLike(String value) {
            addCriterion("content like", value, "content");
            return (Criteria) this;
        }

        public Criteria andContentNotLike(String value) {
            addCriterion("content not like", value, "content");
            return (Criteria) this;
        }

        public Criteria andContentIn(List<String> values) {
            addCriterion("content in", values, "content");
            return (Criteria) this;
        }

        public Criteria andContentNotIn(List<String> values) {
            addCriterion("content not in", values, "content");
            return (Criteria) this;
        }

        public Criteria andContentBetween(String start, String end) {
            addCriterion("content between", start, end, "content");
            return (Criteria) this;
        }

        public Criteria andContentNotBetween(String start, String end) {
            addCriterion("content not between", start, end, "content");
            return (Criteria) this;
        }

        // ==================== star 字段查询方法 ====================

        public Criteria andStarIsNull() {
            addCriterion("star is null");
            return (Criteria) this;
        }

        public Criteria andStarIsNotNull() {
            addCriterion("star is not null");
            return (Criteria) this;
        }

        public Criteria andStarEqualTo(Double value) {
            addCriterion("star =", value, "star");
            return (Criteria) this;
        }

        public Criteria andStarNotEqualTo(Double value) {
            addCriterion("star <>", value, "star");
            return (Criteria) this;
        }

        public Criteria andStarGreaterThan(Double value) {
            addCriterion("star >", value, "star");
            return (Criteria) this;
        }

        public Criteria andStarGreaterThanOrEqualTo(Double value) {
            addCriterion("star >=", value, "star");
            return (Criteria) this;
        }

        public Criteria andStarLessThan(Double value) {
            addCriterion("star <", value, "star");
            return (Criteria) this;
        }

        public Criteria andStarLessThanOrEqualTo(Double value) {
            addCriterion("star <=", value, "star");
            return (Criteria) this;
        }

        public Criteria andStarIn(List<Double> values) {
            addCriterion("star in", values, "star");
            return (Criteria) this;
        }

        public Criteria andStarNotIn(List<Double> values) {
            addCriterion("star not in", values, "star");
            return (Criteria) this;
        }

        public Criteria andStarBetween(Double start, Double end) {
            addCriterion("star between", start, end, "star");
            return (Criteria) this;
        }

        public Criteria andStarNotBetween(Double start, Double end) {
            addCriterion("star not between", start, end, "star");
            return (Criteria) this;
        }

        // ==================== reviewtime 字段查询方法 ====================

        public Criteria andReviewtimeIsNull() {
            addCriterion("reviewtime is null");
            return (Criteria) this;
        }

        public Criteria andReviewtimeIsNotNull() {
            addCriterion("reviewtime is not null");
            return (Criteria) this;
        }

        public Criteria andReviewtimeEqualTo(Date value) {
            addCriterion("reviewtime =", value, "reviewtime");
            return (Criteria) this;
        }

        public Criteria andReviewtimeNotEqualTo(Date value) {
            addCriterion("reviewtime <>", value, "reviewtime");
            return (Criteria) this;
        }

        public Criteria andReviewtimeGreaterThan(Date value) {
            addCriterion("reviewtime >", value, "reviewtime");
            return (Criteria) this;
        }

        public Criteria andReviewtimeGreaterThanOrEqualTo(Date value) {
            addCriterion("reviewtime >=", value, "reviewtime");
            return (Criteria) this;
        }

        public Criteria andReviewtimeLessThan(Date value) {
            addCriterion("reviewtime <", value, "reviewtime");
            return (Criteria) this;
        }

        public Criteria andReviewtimeLessThanOrEqualTo(Date value) {
            addCriterion("reviewtime <=", value, "reviewtime");
            return (Criteria) this;
        }

        public Criteria andReviewtimeIn(List<Date> values) {
            addCriterion("reviewtime in", values, "reviewtime");
            return (Criteria) this;
        }

        public Criteria andReviewtimeNotIn(List<Date> values) {
            addCriterion("reviewtime not in", values, "reviewtime");
            return (Criteria) this;
        }

        public Criteria andReviewtimeBetween(Date start, Date end) {
            addCriterion("reviewtime between", start, end, "reviewtime");
            return (Criteria) this;
        }

        public Criteria andReviewtimeNotBetween(Date start, Date end) {
            addCriterion("reviewtime not between", start, end, "reviewtime");
            return (Criteria) this;
        }

        // ==================== picture 字段查询方法 ====================

        public Criteria andPictureIsNull() {
            addCriterion("picture is null");
            return (Criteria) this;
        }

        public Criteria andPictureIsNotNull() {
            addCriterion("picture is not null");
            return (Criteria) this;
        }

        public Criteria andPictureEqualTo(String value) {
            addCriterion("picture =", value, "picture");
            return (Criteria) this;
        }

        public Criteria andPictureNotEqualTo(String value) {
            addCriterion("picture <>", value, "picture");
            return (Criteria) this;
        }

        public Criteria andPictureGreaterThan(String value) {
            addCriterion("picture >", value, "picture");
            return (Criteria) this;
        }

        public Criteria andPictureGreaterThanOrEqualTo(String value) {
            addCriterion("picture >=", value, "picture");
            return (Criteria) this;
        }

        public Criteria andPictureLessThan(String value) {
            addCriterion("picture <", value, "picture");
            return (Criteria) this;
        }

        public Criteria andPictureLessThanOrEqualTo(String value) {
            addCriterion("picture <=", value, "picture");
            return (Criteria) this;
        }

        public Criteria andPictureLike(String value) {
            addCriterion("picture like", value, "picture");
            return (Criteria) this;
        }

        public Criteria andPictureNotLike(String value) {
            addCriterion("picture not like", value, "picture");
            return (Criteria) this;
        }

        public Criteria andPictureIn(List<String> values) {
            addCriterion("picture in", values, "picture");
            return (Criteria) this;
        }

        public Criteria andPictureNotIn(List<String> values) {
            addCriterion("picture not in", values, "picture");
            return (Criteria) this;
        }

        public Criteria andPictureBetween(String start, String end) {
            addCriterion("picture between", start, end, "picture");
            return (Criteria) this;
        }

        public Criteria andPictureNotBetween(String start, String end) {
            addCriterion("picture not between", start, end, "picture");
            return (Criteria) this;
        }

        // ==================== 影评专用便捷方法 ====================

        /**
         * 模糊搜索评论内容
         * @param keyword 关键词
         * @return Criteria对象
         */
        public Criteria andContentLikeAny(String keyword) {
            if (keyword != null && !keyword.isEmpty()) {
                addCriterion("content like", "%" + keyword + "%", "content");
            }
            return (Criteria) this;
        }

        /**
         * 前缀匹配评论内容
         * @param prefix 前缀字符串
         * @return Criteria对象
         */
        public Criteria andContentStartsWith(String prefix) {
            if (prefix != null && !prefix.isEmpty()) {
                addCriterion("content like", prefix + "%", "content");
            }
            return (Criteria) this;
        }

        /**
         * 查询高评分影评（>= 4星）
         * @return Criteria对象
         */
        public Criteria andStarHighRating() {
            addCriterion("star >= ?", 4.0, "star");
            return (Criteria) this;
        }

        /**
         * 查询指定评分范围的影评
         * @param minRating 最小评分
         * @param maxRating 最大评分
         * @return Criteria对象
         */
        public Criteria andStarInRange(Double minRating, Double maxRating) {
            if (minRating != null && maxRating != null) {
                addCriterion("star between ? and ?", minRating, maxRating, "star");
            }
            return (Criteria) this;
        }

        /**
         * 查询最近发表的评论
         * @param days 天数
         * @return Criteria对象
         */
        public Criteria andReviewtimeRecentDays(int days) {
            java.util.Calendar cal = java.util.Calendar.getInstance();
            cal.add(java.util.Calendar.DAY_OF_MONTH, -days);
            addCriterion("reviewtime >= ?", cal.getTime(), "reviewtime");
            return (Criteria) this;
        }

        /**
         * 按评分排序（降序）
         * @return Criteria对象
         */
        public Criteria orderByStarDesc() {
            addCriterion("star DESC");
            return (Criteria) this;
        }

        /**
         * 按评论时间排序（降序）
         * @return Criteria对象
         */
        public Criteria orderByReviewtimeDesc() {
            addCriterion("reviewtime DESC");
            return (Criteria) this;
        }

        /**
         * 按用户ID分组统计
         * @return Criteria对象
         */
        public Criteria groupByUserid() {
            addCriterion("GROUP BY userid");
            return (Criteria) this;
        }

        /**
         * 按电影ID分组统计
         * @return Criteria对象
         */
        public Criteria groupByMovieid() {
            addCriterion("GROUP BY movieid");
            return (Criteria) this;
        }

        // ==================== 高级搜索增强方法 ====================

        /**
         * 多关键词搜索评论内容（OR逻辑）
         * @param keywords 关键词列表
         * @return Criteria对象
         */
        @SuppressWarnings("unused")
        public Criteria andContentMatchAnyKeyword(List<String> keywords) {
            if (keywords != null && !keywords.isEmpty()) {
                StringBuilder condition = new StringBuilder("(");
                for (int i = 0; i < keywords.size(); i++) {
                    if (i > 0) condition.append(" OR ");
                    condition.append("content like '%").append(keywords.get(i)).append("%'");
                }
                condition.append(")");
                addCriterion(condition.toString());
            }
            return (Criteria) this;
        }

        /**
         * 搜索评论内容和图片（联合搜索）
         * @param keyword 关键词
         * @return Criteria对象
         */
        @SuppressWarnings("unused")
        public Criteria andSearchContentOrPicture(String keyword) {
            if (keyword != null && !keyword.isEmpty()) {
                String pattern = "%" + keyword + "%";
                addCriterion("(content LIKE ? OR picture LIKE ?)", pattern, pattern, "contentOrPicture");
            }
            return (Criteria) this;
        }

        /**
         * 排除指定用户的评论
         * @param excludeUserId 排除的用户ID
         * @return Criteria对象
         */
        @SuppressWarnings("unused")
        public Criteria andExcludeUser(Integer excludeUserId) {
            if (excludeUserId != null) {
                addCriterion("userid <> ?", excludeUserId, "excludeUser");
            }
            return (Criteria) this;
        }

        // ==================== 时间维度查询 ====================

        /**
         * 查询指定年份的评论
         * @param year 年份
         * @return Criteria对象
         */
        @SuppressWarnings("unused")
        public Criteria andReviewtimeYear(Integer year) {
            if (year != null) {
                addCriterion("YEAR(reviewtime) = ?", year, "reviewtimeYear");
            }
            return (Criteria) this;
        }

        /**
         * 查询指定月份的评论
         * @param year 年份
         * @param month 月份
         * @return Criteria对象
         */
        @SuppressWarnings("unused")
        public Criteria andReviewtimeYearMonth(Integer year, Integer month) {
            if (year != null && month != null) {
                addCriterion("YEAR(reviewtime) = ? AND MONTH(reviewtime) = ?", 
                           year, month, "reviewtimeYearMonth");
            }
            return (Criteria) this;
        }

        /**
         * 查询工作日/周末的评论
         * @param isWeekend true=周末, false=工作日
         * @return Criteria对象
         */
        @SuppressWarnings("unused")
        public Criteria andReviewtimeIsWeekend(Boolean isWeekend) {
            if (isWeekend != null) {
                if (isWeekend) {
                    addCriterion("DAYOFWEEK(reviewtime) IN (1, 7)");
                } else {
                    addCriterion("DAYOFWEEK(reviewtime) BETWEEN 2 AND 6");
                }
            }
            return (Criteria) this;
        }

        // ==================== 内容质量过滤 ====================

        /**
         * 按评论长度过滤
         * @param minLength 最小长度
         * @return Criteria对象
         */
        @SuppressWarnings("unused")
        public Criteria andContentMinLength(Integer minLength) {
            if (minLength != null) {
                addCriterion("LENGTH(content) >= ?", minLength, "contentLength");
            }
            return (Criteria) this;
        }

        /**
         * 查询有图片的评论
         * @return Criteria对象
         */
        @SuppressWarnings("unused")
        public Criteria andHasPicture() {
            addCriterion("picture IS NOT NULL AND picture != ''");
            return (Criteria) this;
        }

        /**
         * 查询长评（字数超过阈值）
         * @param threshold 字数阈值
         * @return Criteria对象
         */
        @SuppressWarnings("unused")
        public Criteria andLongReview(Integer threshold) {
            if (threshold == null) threshold = 200;
            addCriterion("LENGTH(content) >= ?", threshold, "longReview");
            return (Criteria) this;
        }

        // ==================== 复合排序增强 ====================

        /**
         * 复合排序：评分+时间（高质量优先）
         * @return Criteria对象
         */
        @SuppressWarnings("unused")
        public Criteria orderByQuality() {
            addCriterion("star DESC, reviewtime DESC");
            return (Criteria) this;
        }

        /**
         * 复合排序：时间+评分（最新优先）
         * @return Criteria对象
         */
        @SuppressWarnings("unused")
        public Criteria orderByRecency() {
            addCriterion("reviewtime DESC, star DESC");
            return (Criteria) this;
        }

        /**
         * 随机抽样评论
         * @param limit 限制数量
         * @return Criteria对象
         */
        @SuppressWarnings("unused")
        public Criteria orderByRandom(Integer limit) {
            addCriterion("RAND() LIMIT " + (limit != null ? limit : 10));
            return (Criteria) this;
        }
    }

    /**
     * 具体查询条件实现类
     * <p>继承GeneratedCriteria，用于构建实际查询条件</p>
     */
    public static class Criteria extends GeneratedCriteria {
        protected Criteria() {
            super();
        }
    }

    /**
     * SQL查询条件封装类
     * <p>存储单个条件的完整信息，包括表达式、参数值和类型处理器</p>
     */
    public static class Criterion {
        
        private String conditionExpr;
        private Object parameterValue;
        private Object secondParameterValue;
        private boolean noValue;
        private boolean singleValue;
        private boolean betweenValue;
        private boolean listValue;
        private String typeHandler;

        public String getCondition() {
            return this.conditionExpr;
        }

        public Object getValue() {
            return this.parameterValue;
        }

        public Object getSecondValue() {
            return this.secondParameterValue;
        }

        public boolean isNoValue() {
            return this.noValue;
        }

        public boolean isSingleValue() {
            return this.singleValue;
        }

        public boolean isBetweenValue() {
            return this.betweenValue;
        }

        public boolean isListValue() {
            return this.listValue;
        }

        public String getTypeHandler() {
            return this.typeHandler;
        }

        /**
         * 构造无参数值的条件（如 IS NULL / IS NOT NULL）
         * @param condition SQL条件表达式
         */
        protected Criterion(String condition) {
            super();
            this.conditionExpr = condition;
            this.typeHandler = null;
            this.noValue = true;
        }

        /**
         * 构造带参数值和类型处理器的条件
         * @param condition SQL条件
         * @param value 参数值
         * @param typeHandler 类型处理器
         */
        protected Criterion(String condition, Object value, String typeHandler) {
            super();
            this.conditionExpr = condition;
            this.parameterValue = value;
            this.typeHandler = typeHandler;
            if (value instanceof List<?>) {
                this.listValue = true;
                this.singleValue = false;
            } else {
                this.listValue = false;
                this.singleValue = true;
            }
        }

        /**
         * 构造单值条件的快捷方式
         * @param condition SQL条件
         * @param value 参数值
         */
        protected Criterion(String condition, Object value) {
            this(condition, value, null);
        }

        /**
         * 构造双值条件（如 BETWEEN...AND）
         * @param condition SQL条件
         * @param firstValue 第一个值
         * @param secondValue 第二个值
         * @param typeHandler 类型处理器
         */
        protected Criterion(String condition, Object firstValue, Object secondValue, String typeHandler) {
            super();
            this.conditionExpr = condition;
            this.parameterValue = firstValue;
            this.secondParameterValue = secondValue;
            this.typeHandler = typeHandler;
            this.betweenValue = true;
        }

        /**
         * 构造双值条件的快捷方式（不含类型处理器）
         * @param condition SQL条件
         * @param firstValue 第一个值
         * @param secondValue 第二个值
         */
        protected Criterion(String condition, Object firstValue, Object secondValue) {
            this(condition, firstValue, secondValue, null);
        }
    }
}