package com.dream.po;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Top5电影结果查询条件构建器
 * <p>用于动态生成top5result表的SQL查询条件，支持多条件组合、排序和去重</p>
 * 

 */
public class Top5resultExample implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /** ORDER BY排序子句 */
    protected String orderByClause;

    /** DISTINCT去重标志 */
    protected boolean distinct;

    /** OR条件组集合 */
    protected List<Criteria> orCriteriaList;

    /**
     * 构造查询示例对象，初始化条件列表
     */
    public Top5resultExample() {
        this.orCriteriaList = new ArrayList<>();
    }

    /**
     * 设置ORDER BY排序表达式
     * @param orderByClause 排序字符串，如 "movieid DESC, title ASC"
     */
    public void setOrderByClause(String orderByClause) {
        this.orderByClause = orderByClause;
    }

    /**
     * 获取当前配置的排序表达式
     * @return 排序字符串
     */
    public String getOrderByClause() {
        return this.orderByClause;
    }

    /**
     * 设置是否使用DISTINCT关键字去除重复记录
     * @param distinct true启用去重，false允许重复
     */
    public void setDistinct(boolean distinct) {
        this.distinct = distinct;
    }

    /**
     * 判断是否启用了DISTINCT去重功能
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
     * 添加一个已构建的OR条件组
     * @param criteria 条件对象
     */
    public void or(Criteria criteria) {
        if (criteria != null) {
            this.orCriteriaList.add(criteria);
        }
    }

    /**
     * 创建并添加新的OR条件组
     * @return 新创建的Criteria对象
     */
    public Criteria or() {
        Criteria newCriteria = this.createCriteriaInternal();
        this.orCriteriaList.add(newCriteria);
        return newCriteria;
    }

    /**
     * 创建主查询条件（仅在不存在条件组时创建）
     * @return 主条件对象
     */
    public Criteria createCriteria() {
        Criteria newCriteria = this.createCriteriaInternal();
        if (this.orCriteriaList.isEmpty()) {
            this.orCriteriaList.add(newCriteria);
        }
        return newCriteria;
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
        StringBuilder key = new StringBuilder("top5result:query:");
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
        return "Top5resultExample{" +
               "orderByClause='" + orderByClause + '\'' +
               ", distinct=" + distinct +
               ", criteriaCount=" + (orCriteriaList != null ? orCriteriaList.size() : 0) +
               '}';
    }

    /**
     * 根据电影ID查询（静态工厂方法）
     * @param movieId 电影ID
     * @return Top5resultExample
     */
    public static Top5resultExample createByMovieId(Integer movieId) {
        Top5resultExample example = new Top5resultExample();
        Criteria criteria = example.createCriteria();
        criteria.andMovieidEqualTo(movieId);
        return example;
    }

    /**
     * 模糊搜索电影标题（静态工厂方法）
     * @param keyword 关键词
     * @return Top5resultExample
     */
    public static Top5resultExample createByTitleKeyword(String keyword) {
        Top5resultExample example = new Top5resultExample();
        Criteria criteria = example.createCriteria();
        criteria.andTitleLikeAny(keyword);
        return example;
    }

    /**
     * 抽象条件生成基类
     * <p>封装top5result表所有字段的查询条件构建方法</p>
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
         * 添加无参数的SQL条件表达式
         * @param sqlCondition SQL条件，如 "movieid IS NULL"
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
         * @param propertyName 属性名（用于错误提示）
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

        // ==================== movieid 字段查询方法 ====================

        public Criteria andMovieidIsNull() {
            addCriterion("movieId is null");
            return (Criteria) this;
        }

        public Criteria andMovieidIsNotNull() {
            addCriterion("movieId is not null");
            return (Criteria) this;
        }

        public Criteria andMovieidEqualTo(Integer value) {
            addCriterion("movieId =", value, "movieid");
            return (Criteria) this;
        }

        public Criteria andMovieidNotEqualTo(Integer value) {
            addCriterion("movieId <>", value, "movieid");
            return (Criteria) this;
        }

        public Criteria andMovieidGreaterThan(Integer value) {
            addCriterion("movieId >", value, "movieid");
            return (Criteria) this;
        }

        public Criteria andMovieidGreaterThanOrEqualTo(Integer value) {
            addCriterion("movieId >=", value, "movieid");
            return (Criteria) this;
        }

        public Criteria andMovieidLessThan(Integer value) {
            addCriterion("movieId <", value, "movieid");
            return (Criteria) this;
        }

        public Criteria andMovieidLessThanOrEqualTo(Integer value) {
            addCriterion("movieId <=", value, "movieid");
            return (Criteria) this;
        }

        public Criteria andMovieidIn(List<Integer> values) {
            addCriterion("movieId in", values, "movieid");
            return (Criteria) this;
        }

        public Criteria andMovieidNotIn(List<Integer> values) {
            addCriterion("movieId not in", values, "movieid");
            return (Criteria) this;
        }

        public Criteria andMovieidBetween(Integer start, Integer end) {
            addCriterion("movieId between", start, end, "movieid");
            return (Criteria) this;
        }

        public Criteria andMovieidNotBetween(Integer start, Integer end) {
            addCriterion("movieId not between", start, end, "movieid");
            return (Criteria) this;
        }

        // ==================== title 字段查询方法 ====================

        public Criteria andTitleIsNull() {
            addCriterion("title is null");
            return (Criteria) this;
        }

        public Criteria andTitleIsNotNull() {
            addCriterion("title is not null");
            return (Criteria) this;
        }

        public Criteria andTitleEqualTo(String value) {
            addCriterion("title =", value, "title");
            return (Criteria) this;
        }

        public Criteria andTitleNotEqualTo(String value) {
            addCriterion("title <>", value, "title");
            return (Criteria) this;
        }

        public Criteria andTitleGreaterThan(String value) {
            addCriterion("title >", value, "title");
            return (Criteria) this;
        }

        public Criteria andTitleGreaterThanOrEqualTo(String value) {
            addCriterion("title >=", value, "title");
            return (Criteria) this;
        }

        public Criteria andTitleLessThan(String value) {
            addCriterion("title <", value, "title");
            return (Criteria) this;
        }

        public Criteria andTitleLessThanOrEqualTo(String value) {
            addCriterion("title <=", value, "title");
            return (Criteria) this;
        }

        public Criteria andTitleLike(String value) {
            addCriterion("title like", value, "title");
            return (Criteria) this;
        }

        public Criteria andTitleNotLike(String value) {
            addCriterion("title not like", value, "title");
            return (Criteria) this;
        }

        public Criteria andTitleIn(List<String> values) {
            addCriterion("title in", values, "title");
            return (Criteria) this;
        }

        public Criteria andTitleNotIn(List<String> values) {
            addCriterion("title not in", values, "title");
            return (Criteria) this;
        }

        public Criteria andTitleBetween(String start, String end) {
            addCriterion("title between", start, end, "title");
            return (Criteria) this;
        }

        public Criteria andTitleNotBetween(String start, String end) {
            addCriterion("title not between", start, end, "title");
            return (Criteria) this;
        }

        // ==================== 电影搜索专用便捷方法 ====================

        /**
         * 模糊搜索电影标题（自动添加通配符）
         * @param keyword 关键词
         * @return Criteria对象
         */
        public Criteria andTitleLikeAny(String keyword) {
            if (keyword != null && !keyword.isEmpty()) {
                addCriterion("title like", "%" + keyword + "%", "title");
            }
            return (Criteria) this;
        }

        /**
         * 前缀匹配电影标题
         * @param prefix 前缀字符串
         * @return Criteria对象
         */
        public Criteria andTitleStartsWith(String prefix) {
            if (prefix != null && !prefix.isEmpty()) {
                addCriterion("title like", prefix + "%", "title");
            }
            return (Criteria) this;
        }

        /**
         * 后缀匹配电影标题
         * @param suffix 后缀字符串
         * @return Criteria对象
         */
        public Criteria andTitleEndsWith(String suffix) {
            if (suffix != null && !suffix.isEmpty()) {
                addCriterion("title like", "%" + suffix, "title");
            }
            return (Criteria) this;
        }

        /**
         * 忽略大小写的标题精确匹配
         * @param title 电影标题
         * @return Criteria对象
         */
        public Criteria andTitleEqualToIgnoreCase(String title) {
            if (title != null) {
                addCriterion("UPPER(title) =", title.toUpperCase(), "title");
            }
            return (Criteria) this;
        }

        /**
         * 多关键词搜索（任一匹配）
         * @param keywords 关键词列表
         * @return Criteria对象
         */
        public Criteria andTitleInAny(List<String> keywords) {
            if (keywords != null && !keywords.isEmpty()) {
                List<String> patterns = new ArrayList<>();
                for (String keyword : keywords) {
                    if (keyword != null && !keyword.isEmpty()) {
                        patterns.add("%" + keyword + "%");
                    }
                }
                if (!patterns.isEmpty()) {
                    StringBuilder condition = new StringBuilder("(");
                    for (int i = 0; i < patterns.size(); i++) {
                        if (i > 0) {
                            condition.append(" OR ");
                        }
                        condition.append("title LIKE ?");
                    }
                    condition.append(")");
                    addCriterion(condition.toString(), patterns, "title");
                }
            }
            return (Criteria) this;
        }

        // ==================== 业务增强查询方法 ====================

        /**
         * 批量查询多个电影ID（分批优化，防止IN语句超限）
         * @param movieIdList 电影ID列表
         * @param batchSize 每批最大数量
         * @return Criteria对象
         */
        public Criteria andMovieidInWithBatch(List<Integer> movieIdList, int batchSize) {
            if (movieIdList != null && !movieIdList.isEmpty()) {
                int totalSize = movieIdList.size();
                for (int startIndex = 0; startIndex < totalSize; startIndex += batchSize) {
                    int endIndex = Math.min(startIndex + batchSize, totalSize);
                    List<Integer> subList = movieIdList.subList(startIndex, endIndex);
                    addCriterion("movieId in", subList, "movieid");
                }
            }
            return (Criteria) this;
        }

        /**
         * 排除指定电影ID
         * @param movieId 需排除的电影ID
         * @return Criteria对象
         */
        public Criteria andExcludeMovieid(Integer movieId) {
            if (movieId != null) {
                addCriterion("movieId <>", movieId, "movieid");
            }
            return (Criteria) this;
        }

        /**
         * 查询电影ID在指定范围内的记录
         * @param minId 最小电影ID
         * @param maxId 最大电影ID
         * @return Criteria对象
         */
        public Criteria andMovieidInRange(Integer minId, Integer maxId) {
            if (minId != null && maxId != null) {
                addCriterion("movieId between", minId, maxId, "movieid");
            }
            return (Criteria) this;
        }

        /**
         * 精确匹配电影标题（去除首尾空格）
         * @param exactTitle 精确标题
         * @return Criteria对象
         */
        public Criteria andTitleExactMatch(String exactTitle) {
            if (exactTitle != null) {
                addCriterion("title =", exactTitle.trim(), "title");
            }
            return (Criteria) this;
        }

        /**
         * 查询标题长度大于指定值的记录
         * @param minLength 最小标题长度
         * @return Criteria对象
         */
        public Criteria andTitleLengthGreaterThan(Integer minLength) {
            if (minLength != null) {
                addCriterion("LENGTH(title) >", minLength, "title");
            }
            return (Criteria) this;
        }

        /**
         * 查询标题包含中文的记录
         * @return Criteria对象
         */
        public Criteria andTitleContainsChinese() {
            addCriterion("title REGEXP", "[\u4e00-\u9fa5]", "title");
            return (Criteria) this;
        }

        /**
         * 查询标题包含英文的记录
         * @return Criteria对象
         */
        public Criteria andTitleContainsEnglish() {
            addCriterion("title REGEXP", "[a-zA-Z]", "title");
            return (Criteria) this;
        }

        // ==================== 静态工厂方法 ====================

        /**
         * 快速创建按电影ID精确查询的Example
         * @param targetMovieId 目标电影ID
         * @return Top5resultExample实例
         */
        public static Top5resultExample createByMovieIdExact(Integer targetMovieId) {
            Top5resultExample exampleInstance = new Top5resultExample();
            if (targetMovieId != null) {
                exampleInstance.createCriteria().andMovieidEqualTo(targetMovieId);
            }
            exampleInstance.setOrderByClause("movieId ASC");
            return exampleInstance;
        }

        /**
         * 创建批量电影ID查询Example
         * @param movieIdList 电影ID列表
         * @return Top5resultExample实例
         */
        public static Top5resultExample createByMovieIdList(List<Integer> movieIdList) {
            Top5resultExample exampleInstance = new Top5resultExample();
            if (movieIdList != null && !movieIdList.isEmpty()) {
                exampleInstance.createCriteria().andMovieidIn(movieIdList);
            }
            exampleInstance.setOrderByClause("movieId ASC");
            return exampleInstance;
        }

        /**
         * 创建分页查询Example
         * @param pageNum 页码（从0开始）
         * @param pageSize 每页大小
         * @return Top5resultExample实例
         */
        public static Top5resultExample createPagedExample(int pageNum, int pageSize) {
            Top5resultExample exampleInstance = new Top5resultExample();
            
            if (pageNum < 0) pageNum = 0;
            if (pageSize <= 0 || pageSize > 100) pageSize = 20;
            
            String orderByClause = "movieId ASC LIMIT " + pageSize + " OFFSET " + (pageNum * pageSize);
            exampleInstance.setOrderByClause(orderByClause);
            
            return exampleInstance;
        }

        /**
         * 创建获取所有Top5电影的Example
         * @return Top5resultExample实例
         */
        public static Top5resultExample createAllMoviesExample() {
            Top5resultExample exampleInstance = new Top5resultExample();
            exampleInstance.setOrderByClause("movieId ASC");
            return exampleInstance;
        }

        /**
         * 创建按ID范围查询的Example
         * @param minId 最小ID
         * @param maxId 最大ID
         * @return Top5resultExample实例
         */
        public static Top5resultExample createByIdRange(Integer minId, Integer maxId) {
            Top5resultExample exampleInstance = new Top5resultExample();
            if (minId != null && maxId != null) {
                exampleInstance.createCriteria().andMovieidInRange(minId, maxId);
            }
            exampleInstance.setOrderByClause("movieId ASC");
            return exampleInstance;
        }

        /**
         * 应用分页参数到已有Example
         * @param targetExample 目标Example对象
         * @param pageNum 页码
         * @param pageSize 每页大小
         */
        public static void applyPagination(Top5resultExample targetExample, int pageNum, int pageSize) {
            if (targetExample == null) return;
            
            if (pageNum < 0) pageNum = 0;
            if (pageSize <= 0 || pageSize > 100) pageSize = 20;
            
            String existingOrderBy = targetExample.getOrderByClause();
            String paginationClause;
            
            if (existingOrderBy != null && !existingOrderBy.contains("LIMIT")) {
                paginationClause = existingOrderBy + " LIMIT " + pageSize + " OFFSET " + (pageNum * pageSize);
            } else {
                paginationClause = "movieId ASC LIMIT " + pageSize + " OFFSET " + (pageNum * pageSize);
            }
            
            targetExample.setOrderByClause(paginationClause);
        }

        /**
         * 设置默认排序（电影ID升序）
         * @param targetExample 目标Example
         */
        public static void addDefaultOrderBy(Top5resultExample targetExample) {
            if (targetExample != null && targetExample.getOrderByClause() == null) {
                targetExample.setOrderByClause("movieId ASC");
            }
        }

        /**
         * 验证Example是否包含有效查询条件
         * @param targetExample 待检测对象
         * @return true表示存在至少一个有效条件
         */
        public static boolean hasValidConditions(Top5resultExample targetExample) {
            if (targetExample == null) return false;
            
            List<Criteria> criteriaCollection = targetExample.getOredCriteria();
            if (criteriaCollection == null || criteriaCollection.isEmpty()) {
                return false;
            }
            
            for (Criteria singleCriteria : criteriaCollection) {
                if (singleCriteria != null && singleCriteria.isValid()) {
                    return true;
                }
            }
            
            return false;
        }

        /**
         * 生成人类可读的查询描述（用于日志调试）
         * @param exampleInstance Example实例
         * @return 查询描述字符串
         */
        public static String generateQueryDescription(Top5resultExample exampleInstance) {
            if (exampleInstance == null) return "Top5Result Query: null";
            
            StringBuilder description = new StringBuilder("Top5Result Query: ");
            
            if (exampleInstance.distinct) {
                description.append("[DISTINCT] ");
            }
            
            if (exampleInstance.orCriteriaList != null) {
                description.append("Conditions: ").append(exampleInstance.orCriteriaList.size()).append(" groups");
            }
            
            if (exampleInstance.orderByClause != null) {
                description.append(", Order: ").append(exampleInstance.orderByClause);
            }
            
            return description.toString();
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
            } else {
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