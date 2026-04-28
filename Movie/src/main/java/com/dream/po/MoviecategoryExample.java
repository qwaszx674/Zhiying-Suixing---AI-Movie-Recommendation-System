package com.dream.po;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * 电影分类关联表查询条件构建器
 * <p>用于动态生成moviecategory表的SQL查询条件，支持多条件组合、排序和去重</p>
 * 
 * @author Movie System Team
 * @version 2.0
 * @see Moviecategory
 */
public class MoviecategoryExample implements Serializable {
    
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
    public MoviecategoryExample() {
        this.orCriteriaList = new ArrayList<>();
    }

    /**
     * 设置ORDER BY排序表达式
     * @param orderByClause 排序字符串，如 "movcatid DESC"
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
        StringBuilder key = new StringBuilder("moviecategory:query:");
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
        return "MoviecategoryExample{" +
               "orderByClause='" + orderByClause + '\'' +
               ", distinct=" + distinct +
               ", criteriaCount=" + (orCriteriaList != null ? orCriteriaList.size() : 0) +
               '}';
    }

    /**
     * 根据电影ID查询分类（静态工厂方法）
     * @param movieId 电影ID
     * @return MoviecategoryExample
     */
    public static MoviecategoryExample createByMovieId(Integer movieId) {
        MoviecategoryExample example = new MoviecategoryExample();
        Criteria criteria = example.createCriteria();
        criteria.andMovieidEqualTo(movieId);
        return example;
    }

    /**
     * 根据分类ID查询电影（静态工厂方法）
     * @param categoryId 分类ID
     * @return MoviecategoryExample
     */
    public static MoviecategoryExample createByCategoryId(Integer categoryId) {
        MoviecategoryExample example = new MoviecategoryExample();
        Criteria criteria = example.createCriteria();
        criteria.andCategoryidEqualTo(categoryId);
        return example;
    }

    /**
     * 查询特定电影的特定分类（静态工厂方法）
     * @param movieId 电影ID
     * @param categoryId 分类ID
     * @return MoviecategoryExample
     */
    public static MoviecategoryExample createByMovieAndCategory(Integer movieId, Integer categoryId) {
        MoviecategoryExample example = new MoviecategoryExample();
        Criteria criteria = example.createCriteria();
        criteria.andMovieidEqualTo(movieId);
        criteria.andCategoryidEqualTo(categoryId);
        return example;
    }

    /**
     * 抽象条件生成基类
     * <p>封装moviecategory表所有字段的查询条件构建方法</p>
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

        // ==================== movcatid 字段查询方法 ====================

        public Criteria andMovcatidIsNull() {
            addCriterion("movcatid is null");
            return (Criteria) this;
        }

        public Criteria andMovcatidIsNotNull() {
            addCriterion("movcatid is not null");
            return (Criteria) this;
        }

        public Criteria andMovcatidEqualTo(Integer value) {
            addCriterion("movcatid =", value, "movcatid");
            return (Criteria) this;
        }

        public Criteria andMovcatidNotEqualTo(Integer value) {
            addCriterion("movcatid <>", value, "movcatid");
            return (Criteria) this;
        }

        public Criteria andMovcatidGreaterThan(Integer value) {
            addCriterion("movcatid >", value, "movcatid");
            return (Criteria) this;
        }

        public Criteria andMovcatidGreaterThanOrEqualTo(Integer value) {
            addCriterion("movcatid >=", value, "movcatid");
            return (Criteria) this;
        }

        public Criteria andMovcatidLessThan(Integer value) {
            addCriterion("movcatid <", value, "movcatid");
            return (Criteria) this;
        }

        public Criteria andMovcatidLessThanOrEqualTo(Integer value) {
            addCriterion("movcatid <=", value, "movcatid");
            return (Criteria) this;
        }

        public Criteria andMovcatidIn(List<Integer> values) {
            addCriterion("movcatid in", values, "movcatid");
            return (Criteria) this;
        }

        public Criteria andMovcatidNotIn(List<Integer> values) {
            addCriterion("movcatid not in", values, "movcatid");
            return (Criteria) this;
        }

        public Criteria andMovcatidBetween(Integer start, Integer end) {
            addCriterion("movcatid between", start, end, "movcatid");
            return (Criteria) this;
        }

        public Criteria andMovcatidNotBetween(Integer start, Integer end) {
            addCriterion("movcatid not between", start, end, "movcatid");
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

        // ==================== categoryid 字段查询方法 ====================

        public Criteria andCategoryidIsNull() {
            addCriterion("categoryid is null");
            return (Criteria) this;
        }

        public Criteria andCategoryidIsNotNull() {
            addCriterion("categoryid is not null");
            return (Criteria) this;
        }

        public Criteria andCategoryidEqualTo(Integer value) {
            addCriterion("categoryid =", value, "categoryid");
            return (Criteria) this;
        }

        public Criteria andCategoryidNotEqualTo(Integer value) {
            addCriterion("categoryid <>", value, "categoryid");
            return (Criteria) this;
        }

        public Criteria andCategoryidGreaterThan(Integer value) {
            addCriterion("categoryid >", value, "categoryid");
            return (Criteria) this;
        }

        public Criteria andCategoryidGreaterThanOrEqualTo(Integer value) {
            addCriterion("categoryid >=", value, "categoryid");
            return (Criteria) this;
        }

        public Criteria andCategoryidLessThan(Integer value) {
            addCriterion("categoryid <", value, "categoryid");
            return (Criteria) this;
        }

        public Criteria andCategoryidLessThanOrEqualTo(Integer value) {
            addCriterion("categoryid <=", value, "categoryid");
            return (Criteria) this;
        }

        public Criteria andCategoryidIn(List<Integer> values) {
            addCriterion("categoryid in", values, "categoryid");
            return (Criteria) this;
        }

        public Criteria andCategoryidNotIn(List<Integer> values) {
            addCriterion("categoryid not in", values, "categoryid");
            return (Criteria) this;
        }

        public Criteria andCategoryidBetween(Integer start, Integer end) {
            addCriterion("categoryid between", start, end, "categoryid");
            return (Criteria) this;
        }

        public Criteria andCategoryidNotBetween(Integer start, Integer end) {
            addCriterion("categoryid not between", start, end, "categoryid");
            return (Criteria) this;
        }

        // ==================== 电影分类专用便捷方法 ====================

        /**
         * 查询电影所属的多个分类
         * @param categoryIds 分类ID列表
         * @return Criteria对象
         */
        public Criteria andCategoryidInAny(List<Integer> categoryIds) {
            if (categoryIds != null && !categoryIds.isEmpty()) {
                addCriterion("categoryid in", categoryIds, "categoryid");
            }
            return (Criteria) this;
        }

        /**
         * 查询属于特定分类的多部电影
         * @param movieIds 电影ID列表
         * @return Criteria对象
         */
        public Criteria andMovieidInAny(List<Integer> movieIds) {
            if (movieIds != null && !movieIds.isEmpty()) {
                addCriterion("movieid in", movieIds, "movieid");
            }
            return (Criteria) this;
        }

        /**
         * 查询电影是否在指定分类中（存在性检查）
         * @param movieId 电影ID
         * @param categoryId 分类ID
         * @return Criteria对象
         */
        public Criteria andMovieHasCategory(Integer movieId, Integer categoryId) {
            if (movieId != null && categoryId != null) {
                addCriterion("movieid = ? AND categoryid = ?", 
                    java.util.Arrays.asList(movieId, categoryId), "movie_category");
            }
            return (Criteria) this;
        }
    }

    /**
     * 具体查询条件实现类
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
            this.listValue = (value instanceof List<?>);
            this.singleValue = !this.listValue;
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