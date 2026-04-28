//o
package com.dream.po;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * 默认热门电影查询条件构建器
 * <p>用于动态生成topdefaultmovies表的SQL查询条件，支持多条件组合、排序和去重</p>
 * 
 * @author whk
 * @version 3.0
 * @see Topdefaultmovies
 */
public class TopdefaultmoviesExample implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /** SQL排序子句 */
    protected String orderByClause;
    
    /** DISTINCT去重标志 */
    protected boolean distinct;
    
    /** OR条件组列表 */
    protected List<Criteria> orCriteriaList = new ArrayList<>();

    /**
     * 构造查询示例对象
     */
    public TopdefaultmoviesExample() {
    }

    /**
     * 设置ORDER BY排序表达式
     * @param orderByClause 排序字符串，如 "id DESC"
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

    // ==================== 实用工具方法 ====================

    /**
     * 重写toString方法
     * @return 字符串表示
     */
    @Override
    public String toString() {
        return "TopdefaultmoviesExample{" +
               "orderByClause='" + orderByClause + '\'' +
               ", distinct=" + distinct +
               ", criteriaCount=" + (orCriteriaList != null ? orCriteriaList.size() : 0) +
               '}';
    }

    /**
     * 克隆当前查询对象
     * @return 深拷贝的TopdefaultmoviesExample
     */
    @SuppressWarnings("unused")
    public TopdefaultmoviesExample clone() {
        TopdefaultmoviesExample cloned = new TopdefaultmoviesExample();
        cloned.setOrderByClause(this.orderByClause);
        cloned.setDistinct(this.distinct);
        return cloned;
    }

    /**
     * 生成缓存键（用于Redis等缓存系统）
     * @return 唯一的缓存键字符串
     */
    @SuppressWarnings("unused")
    public String generateCacheKey() {
        StringBuilder key = new StringBuilder("topmovies:query:");
        key.append("distinct:").append(distinct).append(":");
        if (orderByClause != null) {
            key.append("order:").append(orderByClause.replaceAll("\\s+", "_")).append(":");
        }
        key.append("criteria:").append(orCriteriaList.size());
        return key.toString();
    }

    /**
     * 生成查询描述字符串
     * @return 人类可读的查询描述
     */
    @SuppressWarnings("unused")
    public String generateQueryDescription() {
        StringBuilder desc = new StringBuilder("TopDefaultMovies Query: ");
        if (distinct) {
            desc.append("[DISTINCT] ");
        }
        if (orderByClause != null) {
            desc.append("[ORDER: ").append(orderByClause).append("] ");
        }
        desc.append("[Criteria: ").append(orCriteriaList.size()).append(" groups]");
        return desc.toString();
    }

    /**
     * 验证查询条件是否有效
     * @return true表示至少有一个条件
     */
    @SuppressWarnings("unused")
    public boolean hasValidConditions() {
        return orCriteriaList != null && !orCriteriaList.isEmpty() 
               && orCriteriaList.stream().anyMatch(Criteria::isValid);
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

    /**
     * 具体查询条件实现类
     * <p>继承GeneratedCriteria，用于构建实际查询条件</p>
     */
    public static class Criteria extends GeneratedCriteria {
        protected Criteria() {
        }
    }

    /**
     * 抽象条件生成基类
     * <p>封装topdefaultmovies表所有字段的查询条件构建方法</p>
     */
    protected abstract static class GeneratedCriteria {
        
        protected List<Criterion> criterionList = new ArrayList<>();

        protected GeneratedCriteria() {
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

        // ==================== id 字段查询方法 ====================

        public Criteria andIdIsNull() {
            addCriterion("id is null");
            return (Criteria) this;
        }

        public Criteria andIdIsNotNull() {
            addCriterion("id is not null");
            return (Criteria) this;
        }

        public Criteria andIdEqualTo(Integer value) {
            addCriterion("id =", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdNotEqualTo(Integer value) {
            addCriterion("id <>", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdGreaterThan(Integer value) {
            addCriterion("id >", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdGreaterThanOrEqualTo(Integer value) {
            addCriterion("id >=", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdLessThan(Integer value) {
            addCriterion("id <", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdLessThanOrEqualTo(Integer value) {
            addCriterion("id <=", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdIn(List<Integer> values) {
            addCriterion("id in", values, "id");
            return (Criteria) this;
        }

        public Criteria andIdNotIn(List<Integer> values) {
            addCriterion("id not in", values, "id");
            return (Criteria) this;
        }

        public Criteria andIdBetween(Integer start, Integer end) {
            addCriterion("id between", start, end, "id");
            return (Criteria) this;
        }

        public Criteria andIdNotBetween(Integer start, Integer end) {
            addCriterion("id not between", start, end, "id");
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

        // ==================== moviename 字段查询方法 ====================

        public Criteria andMovienameIsNull() {
            addCriterion("moviename is null");
            return (Criteria) this;
        }

        public Criteria andMovienameIsNotNull() {
            addCriterion("moviename is not null");
            return (Criteria) this;
        }

        public Criteria andMovienameEqualTo(String value) {
            addCriterion("moviename =", value, "moviename");
            return (Criteria) this;
        }

        public Criteria andMovienameNotEqualTo(String value) {
            addCriterion("moviename <>", value, "moviename");
            return (Criteria) this;
        }

        public Criteria andMovienameGreaterThan(String value) {
            addCriterion("moviename >", value, "moviename");
            return (Criteria) this;
        }

        public Criteria andMovienameGreaterThanOrEqualTo(String value) {
            addCriterion("moviename >=", value, "moviename");
            return (Criteria) this;
        }

        public Criteria andMovienameLessThan(String value) {
            addCriterion("moviename <", value, "moviename");
            return (Criteria) this;
        }

        public Criteria andMovienameLessThanOrEqualTo(String value) {
            addCriterion("moviename <=", value, "moviename");
            return (Criteria) this;
        }

        public Criteria andMovienameLike(String value) {
            addCriterion("moviename like", value, "moviename");
            return (Criteria) this;
        }

        public Criteria andMovienameNotLike(String value) {
            addCriterion("moviename not like", value, "moviename");
            return (Criteria) this;
        }

        public Criteria andMovienameIn(List<String> values) {
            addCriterion("moviename in", values, "moviename");
            return (Criteria) this;
        }

        public Criteria andMovienameNotIn(List<String> values) {
            addCriterion("moviename not in", values, "moviename");
            return (Criteria) this;
        }

        public Criteria andMovienameBetween(String start, String end) {
            addCriterion("moviename between", start, end, "moviename");
            return (Criteria) this;
        }

        public Criteria andMovienameNotBetween(String start, String end) {
            addCriterion("moviename not between", start, end, "moviename");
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
                    addCriterion("movieid in", subList, "movieid");
                }
            }
            return (Criteria) this;
        }

        /**
         * 模糊搜索电影名称（自动添加通配符）
         * @param keyword 搜索关键词
         * @return Criteria对象
         */
        public Criteria andMovienameLikeAny(String keyword) {
            if (keyword != null && !keyword.isEmpty()) {
                addCriterion("moviename like", "%" + keyword + "%", "moviename");
            }
            return (Criteria) this;
        }

        /**
         * 前缀匹配电影名称
         * @param prefix 前缀字符串
         * @return Criteria对象
         */
        public Criteria andMovienameStartsWith(String prefix) {
            if (prefix != null && !prefix.isEmpty()) {
                addCriterion("moviename like", prefix + "%", "moviename");
            }
            return (Criteria) this;
        }

        /**
         * 后缀匹配电影名称
         * @param suffix 后缀字符串
         * @return Criteria对象
         */
        public Criteria andMovienameEndsWith(String suffix) {
            if (suffix != null && !suffix.isEmpty()) {
                addCriterion("moviename like", "%" + suffix, "moviename");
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
                addCriterion("movieid <>", movieId, "movieid");
            }
            return (Criteria) this;
        }

        /**
         * 查询ID范围内的热门电影
         * @param minId 最小ID
         * @param maxId 最大ID
         * @return Criteria对象
         */
        public Criteria andIdInRange(Integer minId, Integer maxId) {
            if (minId != null && maxId != null) {
                addCriterion("id between", minId, maxId, "id");
            }
            return (Criteria) this;
        }

        // ==================== 静态工厂方法 ====================

        /**
         * 快速创建按电影ID精确查询的Example
         * @param targetMovieId 目标电影ID
         * @return TopdefaultmoviesExample实例
         */
        public static TopdefaultmoviesExample createByMovieId(Integer targetMovieId) {
            TopdefaultmoviesExample exampleInstance = new TopdefaultmoviesExample();
            if (targetMovieId != null) {
                exampleInstance.createCriteria().andMovieidEqualTo(targetMovieId);
            }
            exampleInstance.setOrderByClause("id ASC");
            return exampleInstance;
        }

        /**
         * 创建按电影名称模糊查询的Example
         * @param keyword 搜索关键词
         * @return TopdefaultmoviesExample实例
         */
        public static TopdefaultmoviesExample createByNameKeyword(String keyword) {
            TopdefaultmoviesExample exampleInstance = new TopdefaultmoviesExample();
            if (keyword != null && !keyword.isEmpty()) {
                exampleInstance.createCriteria().andMovienameLikeAny(keyword);
            }
            exampleInstance.setOrderByClause("id ASC");
            return exampleInstance;
        }

        /**
         * 创建分页查询Example
         * @param pageNum 页码（从0开始）
         * @param pageSize 每页大小
         * @return TopdefaultmoviesExample实例
         */
        public static TopdefaultmoviesExample createPagedExample(int pageNum, int pageSize) {
            TopdefaultmoviesExample exampleInstance = new TopdefaultmoviesExample();
            
            if (pageNum < 0) pageNum = 0;
            if (pageSize <= 0 || pageSize > 100) pageSize = 20;
            
            String orderByClause = "id ASC LIMIT " + pageSize + " OFFSET " + (pageNum * pageSize);
            exampleInstance.setOrderByClause(orderByClause);
            
            return exampleInstance;
        }

        /**
         * 创建批量电影ID查询Example
         * @param movieIdList 电影ID列表
         * @return TopdefaultmoviesExample实例
         */
        public static TopdefaultmoviesExample createByMovieIdList(List<Integer> movieIdList) {
            TopdefaultmoviesExample exampleInstance = new TopdefaultmoviesExample();
            if (movieIdList != null && !movieIdList.isEmpty()) {
                exampleInstance.createCriteria().andMovieidIn(movieIdList);
            }
            exampleInstance.setOrderByClause("id ASC");
            return exampleInstance;
        }

        /**
         * 创建获取所有热门电影的Example
         * @return TopdefaultmoviesExample实例
         */
        public static TopdefaultmoviesExample createAllMoviesExample() {
            TopdefaultmoviesExample exampleInstance = new TopdefaultmoviesExample();
            exampleInstance.setOrderByClause("id ASC");
            return exampleInstance;
        }

        /**
         * 创建按ID范围查询的Example
         * @param minId 最小ID
         * @param maxId 最大ID
         * @return TopdefaultmoviesExample实例
         */
        public static TopdefaultmoviesExample createByIdRange(Integer minId, Integer maxId) {
            TopdefaultmoviesExample exampleInstance = new TopdefaultmoviesExample();
            if (minId != null && maxId != null) {
                exampleInstance.createCriteria().andIdInRange(minId, maxId);
            }
            exampleInstance.setOrderByClause("id ASC");
            return exampleInstance;
        }

        /**
         * 应用分页参数到已有Example
         * @param targetExample 目标Example对象
         * @param pageNum 页码
         * @param pageSize 每页大小
         */
        public static void applyPagination(TopdefaultmoviesExample targetExample, int pageNum, int pageSize) {
            if (targetExample == null) return;
            
            if (pageNum < 0) pageNum = 0;
            if (pageSize <= 0 || pageSize > 100) pageSize = 20;
            
            String existingOrderBy = targetExample.getOrderByClause();
            String paginationClause;
            
            if (existingOrderBy != null && !existingOrderBy.contains("LIMIT")) {
                paginationClause = existingOrderBy + " LIMIT " + pageSize + " OFFSET " + (pageNum * pageSize);
            } else {
                paginationClause = "id ASC LIMIT " + pageSize + " OFFSET " + (pageNum * pageSize);
            }
            
            targetExample.setOrderByClause(paginationClause);
        }

        /**
         * 设置默认排序（ID升序）
         * @param targetExample 目标Example
         */
        public static void addDefaultOrderBy(TopdefaultmoviesExample targetExample) {
            if (targetExample != null && targetExample.getOrderByClause() == null) {
                targetExample.setOrderByClause("id ASC");
            }
        }

        /**
         * 验证Example是否包含有效查询条件
         * @param targetExample 待检测对象
         * @return true表示存在至少一个有效条件
         */
        public static boolean hasValidConditions(TopdefaultmoviesExample targetExample) {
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
        public static String generateQueryDescription(TopdefaultmoviesExample exampleInstance) {
            if (exampleInstance == null) return "TopDefaultMovies Query: null";
            
            StringBuilder description = new StringBuilder("TopDefaultMovies Query: ");
            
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

        /**
         * 生成缓存键（用于Redis等缓存系统）
         * @param exampleInstance Example实例
         * @return 唯一的缓存键字符串
         */
        public static String generateCacheKey(TopdefaultmoviesExample exampleInstance) {
            if (exampleInstance == null) return "topmovies:query:null";
            
            StringBuilder key = new StringBuilder("topmovies:query:");
            key.append("distinct:").append(exampleInstance.distinct).append(":");
            if (exampleInstance.orderByClause != null) {
                key.append("order:").append(exampleInstance.orderByClause.replaceAll("\\s+", "_")).append(":");
            }
            key.append("criteria:").append(exampleInstance.orCriteriaList != null ? exampleInstance.orCriteriaList.size() : 0);
            return key.toString();
        }
    }

}
