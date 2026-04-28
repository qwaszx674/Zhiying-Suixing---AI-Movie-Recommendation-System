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
 * @version 2.0
 * @see Review
 */
public class ReviewExample implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    public ReviewExample() {
        oredCriteria = new ArrayList<Criteria>();
    }

    public void setOrderByClause(String orderByClause) {
        this.orderByClause = orderByClause;
    }

    public String getOrderByClause() {
        return orderByClause;
    }

    public void setDistinct(boolean distinct) {
        this.distinct = distinct;
    }

    public boolean isDistinct() {
        return distinct;
    }

    public List<Criteria> getOredCriteria() {
        return oredCriteria;
    }

    public void or(Criteria criteria) {
        oredCriteria.add(criteria);
    }

    public Criteria or() {
        Criteria criteria = createCriteriaInternal();
        oredCriteria.add(criteria);
        return criteria;
    }

    public Criteria createCriteria() {
        Criteria criteria = createCriteriaInternal();
        if (oredCriteria.size() == 0) {
            oredCriteria.add(criteria);
        }
        return criteria;
    }

    protected Criteria createCriteriaInternal() {
        Criteria criteria = new Criteria();
        return criteria;
    }

    public void clear() {
        oredCriteria.clear();
        orderByClause = null;
        distinct = false;
    }

    /**
     * 生成缓存键（用于Redis等缓存系统）
     * @return 唯一的缓存键字符串
     */
    @SuppressWarnings("unused")
    public String generateCacheKey() {
        StringBuilder key = new StringBuilder("review:query:");
        key.append("distinct:").append(distinct).append(":");
        if (orderByClause != null) {
            key.append("order:").append(orderByClause.replaceAll("\\s+", "_")).append(":");
        }
        key.append("criteria:").append(oredCriteria.size());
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
               ", criteriaCount=" + (oredCriteria != null ? oredCriteria.size() : 0) +
               '}';
    }

    // ==================== 静态工厂方法 ====================

    /**
     * 根据用户ID查询影评
     * @param userId 用户ID
     * @return ReviewExample
     */
    @SuppressWarnings("unused")
    public static ReviewExample createByUserId(Integer userId) {
        ReviewExample example = new ReviewExample();
        Criteria criteria = example.createCriteria();
        criteria.andUseridEqualTo(userId);
        return example;
    }

    /**
     * 根据电影ID查询影评
     * @param movieId 电影ID
     * @return ReviewExample
     */
    @SuppressWarnings("unused")
    public static ReviewExample createByMovieId(Integer movieId) {
        ReviewExample example = new ReviewExample();
        Criteria criteria = example.createCriteria();
        criteria.andMovieidEqualTo(movieId);
        return example;
    }

    /**
     * 查询某用户对某电影的影评
     * @param userId 用户ID
     * @param movieId 电影ID
     * @return ReviewExample
     */
    @SuppressWarnings("unused")
    public static ReviewExample createByUserAndMovie(Integer userId, Integer movieId) {
        ReviewExample example = new ReviewExample();
        Criteria criteria = example.createCriteria();
        criteria.andUseridEqualTo(userId);
        criteria.andMovieidEqualTo(movieId);
        return example;
    }

    /**
     * 查询高评分影评
     * @param minRating 最小评分
     * @return ReviewExample
     */
    @SuppressWarnings("unused")
    public static ReviewExample createByMinRating(Double minRating) {
        ReviewExample example = new ReviewExample();
        Criteria criteria = example.createCriteria();
        criteria.andStarGreaterThanOrEqualTo(minRating.intValue());
        return example;
    }

    /**
     * 按用户和评分组合查询
     * @param userId 用户ID
     * @param minRating 最低评分
     * @return ReviewExample
     */
    @SuppressWarnings("unused")
    public static ReviewExample createByUserAndMinRating(Integer userId, Double minRating) {
        ReviewExample example = new ReviewExample();
        Criteria criteria = example.createCriteria();
        criteria.andUseridEqualTo(userId);
        criteria.andStarGreaterThanOrEqualTo(minRating.intValue());
        return example;
    }

    /**
     * 查询用户的优质评论
     * @param userId 用户ID
     * @param minStar 最低评分
     * @return ReviewExample
     */
    @SuppressWarnings("unused")
    public static ReviewExample createUserQualityReviews(Integer userId, Integer minStar) {
        ReviewExample example = new ReviewExample();
        Criteria criteria = example.createCriteria();
        criteria.andUseridEqualTo(userId);
        criteria.andStarGreaterThanOrEqualTo(minStar);
        example.setOrderByClause("star DESC, reviewtime DESC");
        return example;
    }

    /**
     * 查询电影的热门评论
     * @param movieId 电影ID
     * @param limit 限制数量
     * @return ReviewExample
     */
    @SuppressWarnings("unused")
    public static ReviewExample createMovieHotReviews(Integer movieId, Integer limit) {
        ReviewExample example = new ReviewExample();
        Criteria criteria = example.createCriteria();
        criteria.andMovieidEqualTo(movieId);
        criteria.andStarGreaterThanOrEqualTo(4);
        example.setOrderByClause("star DESC, reviewtime DESC LIMIT " + (limit != null ? limit : 10));
        return example;
    }

    /**
     * 查询最新评论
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
     * 按评分分组统计
     * @return ReviewExample
     */
    @SuppressWarnings("unused")
    public static ReviewExample createGroupByRating() {
        ReviewExample example = new ReviewExample();
        example.setOrderByClause("COUNT(*) as count, star GROUP BY star ORDER BY count DESC");
        return example;
    }

    protected abstract static class GeneratedCriteria {
        protected List<Criterion> criteria;

        protected GeneratedCriteria() {
            super();
            criteria = new ArrayList<Criterion>();
        }

        public boolean isValid() {
            return criteria.size() > 0;
        }

        public List<Criterion> getAllCriteria() {
            return criteria;
        }

        public List<Criterion> getCriteria() {
            return criteria;
        }

        protected void addCriterion(String condition) {
            if (condition == null) {
                throw new RuntimeException("Value for condition cannot be null");
            }
            criteria.add(new Criterion(condition));
        }

        protected void addCriterion(String condition, Object value, String property) {
            if (value == null) {
                throw new RuntimeException("Value for " + property + " cannot be null");
            }
            criteria.add(new Criterion(condition, value));
        }

        protected void addCriterion(String condition, Object value1, Object value2, String property) {
            if (value1 == null || value2 == null) {
                throw new RuntimeException("Between values for " + property + " cannot be null");
            }
            criteria.add(new Criterion(condition, value1, value2));
        }

        public Criteria andReviewidIsNull() {
            addCriterion("reviewid is null");
            return (Criteria) this;
        }

        public Criteria andReviewidIsNotNull() {
            addCriterion("reviewid is not null");
            return (Criteria) this;
        }

        public Criteria andReviewidEqualTo(Integer value) {
            addCriterion("reviewid =", value, "reviewid");
            return (Criteria) this;
        }

        public Criteria andReviewidNotEqualTo(Integer value) {
            addCriterion("reviewid <>", value, "reviewid");
            return (Criteria) this;
        }

        public Criteria andReviewidGreaterThan(Integer value) {
            addCriterion("reviewid >", value, "reviewid");
            return (Criteria) this;
        }

        public Criteria andReviewidGreaterThanOrEqualTo(Integer value) {
            addCriterion("reviewid >=", value, "reviewid");
            return (Criteria) this;
        }

        public Criteria andReviewidLessThan(Integer value) {
            addCriterion("reviewid <", value, "reviewid");
            return (Criteria) this;
        }

        public Criteria andReviewidLessThanOrEqualTo(Integer value) {
            addCriterion("reviewid <=", value, "reviewid");
            return (Criteria) this;
        }

        public Criteria andReviewidIn(List<Integer> values) {
            addCriterion("reviewid in", values, "reviewid");
            return (Criteria) this;
        }

        public Criteria andReviewidNotIn(List<Integer> values) {
            addCriterion("reviewid not in", values, "reviewid");
            return (Criteria) this;
        }

        public Criteria andReviewidBetween(Integer value1, Integer value2) {
            addCriterion("reviewid between", value1, value2, "reviewid");
            return (Criteria) this;
        }

        public Criteria andReviewidNotBetween(Integer value1, Integer value2) {
            addCriterion("reviewid not between", value1, value2, "reviewid");
            return (Criteria) this;
        }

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

        public Criteria andUseridBetween(Integer value1, Integer value2) {
            addCriterion("userid between", value1, value2, "userid");
            return (Criteria) this;
        }

        public Criteria andUseridNotBetween(Integer value1, Integer value2) {
            addCriterion("userid not between", value1, value2, "userid");
            return (Criteria) this;
        }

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

        public Criteria andMovieidBetween(Integer value1, Integer value2) {
            addCriterion("movieid between", value1, value2, "movieid");
            return (Criteria) this;
        }

        public Criteria andMovieidNotBetween(Integer value1, Integer value2) {
            addCriterion("movieid not between", value1, value2, "movieid");
            return (Criteria) this;
        }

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

        public Criteria andContentBetween(String value1, String value2) {
            addCriterion("content between", value1, value2, "content");
            return (Criteria) this;
        }

        public Criteria andContentNotBetween(String value1, String value2) {
            addCriterion("content not between", value1, value2, "content");
            return (Criteria) this;
        }

        public Criteria andStarIsNull() {
            addCriterion("star is null");
            return (Criteria) this;
        }

        public Criteria andStarIsNotNull() {
            addCriterion("star is not null");
            return (Criteria) this;
        }

        public Criteria andStarEqualTo(Integer value) {
            addCriterion("star =", value, "star");
            return (Criteria) this;
        }

        public Criteria andStarNotEqualTo(Integer value) {
            addCriterion("star <>", value, "star");
            return (Criteria) this;
        }

        public Criteria andStarGreaterThan(Integer value) {
            addCriterion("star >", value, "star");
            return (Criteria) this;
        }

        public Criteria andStarGreaterThanOrEqualTo(Integer value) {
            addCriterion("star >=", value, "star");
            return (Criteria) this;
        }

        public Criteria andStarLessThan(Integer value) {
            addCriterion("star <", value, "star");
            return (Criteria) this;
        }

        public Criteria andStarLessThanOrEqualTo(Integer value) {
            addCriterion("star <=", value, "star");
            return (Criteria) this;
        }

        public Criteria andStarIn(List<Integer> values) {
            addCriterion("star in", values, "star");
            return (Criteria) this;
        }

        public Criteria andStarNotIn(List<Integer> values) {
            addCriterion("star not in", values, "star");
            return (Criteria) this;
        }

        public Criteria andStarBetween(Integer value1, Integer value2) {
            addCriterion("star between", value1, value2, "star");
            return (Criteria) this;
        }

        public Criteria andStarNotBetween(Integer value1, Integer value2) {
            addCriterion("star not between", value1, value2, "star");
            return (Criteria) this;
        }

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

        public Criteria andReviewtimeBetween(Date value1, Date value2) {
            addCriterion("reviewtime between", value1, value2, "reviewtime");
            return (Criteria) this;
        }

        public Criteria andReviewtimeNotBetween(Date value1, Date value2) {
            addCriterion("reviewtime not between", value1, value2, "reviewtime");
            return (Criteria) this;
        }

        // ==================== 影评专用便捷方法 ====================

        /**
         * 模糊搜索评论内容
         * @param keyword 关键词
         * @return Criteria对象
         */
        @SuppressWarnings("unused")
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
        @SuppressWarnings("unused")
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
        @SuppressWarnings("unused")
        public Criteria andStarHighRating() {
            addCriterion("star >= 4");
            return (Criteria) this;
        }

        /**
         * 查询指定评分范围的影评
         * @param minRating 最小评分
         * @param maxRating 最大评分
         * @return Criteria对象
         */
        @SuppressWarnings("unused")
        public Criteria andStarInRange(Integer minRating, Integer maxRating) {
            if (minRating != null && maxRating != null) {
                addCriterion("star between", minRating, maxRating, "star");
            }
            return (Criteria) this;
        }

        /**
         * 查询最近发表的评论
         * @param days 天数
         * @return Criteria对象
         */
        @SuppressWarnings("unused")
        public Criteria andReviewtimeRecentDays(int days) {
            java.util.Calendar cal = java.util.Calendar.getInstance();
            cal.add(java.util.Calendar.DAY_OF_MONTH, -days);
            addCriterion("reviewtime >=", cal.getTime(), "reviewtime");
            return (Criteria) this;
        }

        /**
         * 按评分排序（降序）
         * @return Criteria对象
         */
        @SuppressWarnings("unused")
        public Criteria orderByStarDesc() {
            addCriterion("star DESC");
            return (Criteria) this;
        }

        /**
         * 按评论时间排序（降序）
         * @return Criteria对象
         */
        @SuppressWarnings("unused")
        public Criteria orderByReviewtimeDesc() {
            addCriterion("reviewtime DESC");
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
         * 排除指定用户的评论
         * @param excludeUserId 排除的用户ID
         * @return Criteria对象
         */
        @SuppressWarnings("unused")
        public Criteria andExcludeUser(Integer excludeUserId) {
            if (excludeUserId != null) {
                addCriterion("userid <>", excludeUserId, "excludeUser");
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
                addCriterion("YEAR(reviewtime) =", year, "reviewtimeYear");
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

        // ==================== 内容质量过滤 ====================

        /**
         * 按评论长度过滤
         * @param minLength 最小长度
         * @return Criteria对象
         */
        @SuppressWarnings("unused")
        public Criteria andContentMinLength(Integer minLength) {
            if (minLength != null) {
                addCriterion("LENGTH(content) >=", minLength, "contentLength");
            }
            return (Criteria) this;
        }

        /**
         * 查询有图片的评论（如果review表有picture字段）
         * @return Criteria对象
         */
        @SuppressWarnings("unused")
        public Criteria andHasPicture() {
            addCriterion("(picture IS NOT NULL AND picture != '')");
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
            addCriterion("LENGTH(content) >=", threshold, "longReview");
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
    }

    public static class Criteria extends GeneratedCriteria {

        protected Criteria() {
            super();
        }
    }

    public static class Criterion {
        private String condition;

        private Object value;

        private Object secondValue;

        private boolean noValue;

        private boolean singleValue;

        private boolean betweenValue;

        private boolean listValue;

        private String typeHandler;

        public String getCondition() {
            return condition;
        }

        public Object getValue() {
            return value;
        }

        public Object getSecondValue() {
            return secondValue;
        }

        public boolean isNoValue() {
            return noValue;
        }

        public boolean isSingleValue() {
            return singleValue;
        }

        public boolean isBetweenValue() {
            return betweenValue;
        }

        public boolean isListValue() {
            return listValue;
        }

        public String getTypeHandler() {
            return typeHandler;
        }

        protected Criterion(String condition) {
            super();
            this.condition = condition;
            this.typeHandler = null;
            this.noValue = true;
        }

        protected Criterion(String condition, Object value, String typeHandler) {
            super();
            this.condition = condition;
            this.value = value;
            this.typeHandler = typeHandler;
            if (value instanceof List<?>) {
                this.listValue = true;
            } else {
                this.singleValue = true;
            }
        }

        protected Criterion(String condition, Object value) {
            this(condition, value, null);
        }

        protected Criterion(String condition, Object value, Object secondValue, String typeHandler) {
            super();
            this.condition = condition;
            this.value = value;
            this.secondValue = secondValue;
            this.typeHandler = typeHandler;
            this.betweenValue = true;
        }

        protected Criterion(String condition, Object value, Object secondValue) {
            this(condition, value, secondValue, null);
        }
    }
}