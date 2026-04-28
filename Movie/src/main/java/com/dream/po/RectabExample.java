//o
package com.dream.po;

import java.util.ArrayList;
import java.util.List;

/**
 * 推荐结果表(rectab)动态查询构造器
 * <p>支持用户ID、电影ID列表的多维度组合查询，提供分页、去重等增强功能</p>
 * 

 * @since 2026-04-14

 */
public class RectabExample {
    
    /** ORDER BY排序子句 */
    protected String orderByClause;

    /** DISTINCT去重标识 */
    protected boolean distinct;

    /** OR条件组集合 */
    protected List<Criteria> orCriteriaList;

    /**
     * 默认构造函数，初始化OR条件列表
     */
    public RectabExample() {
        this.orCriteriaList = new ArrayList<>();
    }

    /**
     * 设置SQL排序规则
     * @param sortStr 排序表达式，例如 "userId DESC, movieIds ASC"
     */
    public void setOrderByClause(String sortStr) {
        this.orderByClause = sortStr;
    }

    /**
     * 获取已配置的排序子句
     * @return 排序字符串，未配置则返回null
     */
    public String getOrderByClause() {
        return this.orderByClause;
    }

    /**
     * 启用或禁用DISTINCT去重
     * @param distinctFlag true启用去重，false关闭
     */
    public void setDistinct(boolean distinctFlag) {
        this.distinct = distinctFlag;
    }

    /**
     * 检查是否启用了DISTINCT关键字
     * @return true表示已启用
     */
    public boolean isDistinct() {
        return this.distinct;
    }

    /**
     * 检索所有OR连接的条件组
     * @return 条件组列表，可能为空但不会为null
     */
    public List<Criteria> getOredCriteria() {
        return this.orCriteriaList;
    }

    /**
     * 追加一个OR条件组到现有条件集合
     * @param criteria 预构建的Criteria对象
     */
    public void or(Criteria criteria) {
        if (criteria != null) {
            this.orCriteriaList.add(criteria);
        }
    }

    /**
     * 新建并添加一个OR条件组
     * @return 新创建的Criteria实例，可继续链式调用
     */
    public Criteria or() {
        Criteria newObj = this.createCriteriaInternal();
        this.orCriteriaList.add(newObj);
        return newObj;
    }

    /**
     * 创建主查询条件组（仅当不存在任何条件组时）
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
     * 内部工具方法：实例化Criteria对象
     * @return 新的Criteria实例
     */
    protected Criteria createCriteriaInternal() {
        return new Criteria();
    }

    /**
     * 重置所有查询条件和配置项
     */
    public void clear() {
        if (this.orCriteriaList != null) {
            this.orCriteriaList.clear();
        }
        this.orderByClause = null;
        this.distinct = false;
    }

    /**
     * 抽象条件生成基类
     * <p>封装rectab表字段的各类查询条件构造逻辑</p>
     */
    protected abstract static class GeneratedCriteria {
        
        protected List<Criterion> criterionList;

        protected GeneratedCriteria() {
            this.criterionList = new ArrayList<>();
        }

        /**
         * 校验当前条件组是否包含有效条件
         * @return true表示至少有一个条件
         */
        public boolean isValid() {
            return !this.criterionList.isEmpty();
        }

        /**
         * 获取全部Criterion对象
         * @return 完整的条件列表
         */
        public List<Criterion> getAllCriteria() {
            return this.criterionList;
        }

        /**
         * 获取当前条件集合引用
         * @return 条件列表
         */
        public List<Criterion> getCriteria() {
            return this.criterionList;
        }

        /**
         * 添加无参数SQL条件（IS NULL/IS NOT NULL等）
         * @param sqlCondition SQL条件片段
         */
        protected void addCriterion(String sqlCondition) {
            if (sqlCondition == null || sqlCondition.trim().isEmpty()) {
                throw new RuntimeException("SQL条件表达式不能为空");
            }
            this.criterionList.add(new Criterion(sqlCondition));
        }

        /**
         * 添加单值SQL条件
         * @param sqlCondition SQL条件模板
         * @param paramValue 绑定参数值
         * @param propertyName 属性名（用于异常提示）
         */
        protected void addCriterion(String sqlCondition, Object paramValue, String propertyName) {
            if (paramValue == null) {
                throw new RuntimeException("查询属性 [" + propertyName + "] 的值不能为null");
            }
            this.criterionList.add(new Criterion(sqlCondition, paramValue));
        }

        /**
         * 添加范围查询条件（BETWEEN...AND）
         * @param sqlCondition SQL模板
         * @param startValue 起始边界
         * @param endValue 结束边界
         * @param propertyName 属性名称
         */
        protected void addCriterion(String sqlCondition, Object startValue, Object endValue, String propertyName) {
            if (startValue == null || endValue == null) {
                throw new RuntimeException("区间属性 [" + propertyName + "] 的边界值不能为null");
            }
            this.criterionList.add(new Criterion(sqlCondition, startValue, endValue));
        }

        // ==================== userId 字段条件构造 ====================

        @SuppressWarnings("unused")
        public Criteria andUseridIsNull() {
            addCriterion("userId is null");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andUseridIsNotNull() {
            addCriterion("userId is not null");
            return (Criteria) this;
        }

        public Criteria andUseridEqualTo(Integer value) {
            addCriterion("userId =", value, "userid");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andUseridNotEqualTo(Integer value) {
            addCriterion("userId <>", value, "userid");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andUseridGreaterThan(Integer value) {
            addCriterion("userId >", value, "userid");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andUseridGreaterThanOrEqualTo(Integer value) {
            addCriterion("userId >=", value, "userid");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andUseridLessThan(Integer value) {
            addCriterion("userId <", value, "userid");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andUseridLessThanOrEqualTo(Integer value) {
            addCriterion("userId <=", value, "userid");
            return (Criteria) this;
        }

        public Criteria andUseridIn(List<Integer> values) {
            addCriterion("userId in", values, "userid");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andUseridNotIn(List<Integer> values) {
            addCriterion("userId not in", values, "userid");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andUseridBetween(Integer start, Integer end) {
            addCriterion("userId between", start, end, "userid");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andUseridNotBetween(Integer start, Integer end) {
            addCriterion("userId not between", start, end, "userid");
            return (Criteria) this;
        }

        // ==================== movieIds 字段条件构造 ====================

        @SuppressWarnings("unused")
        public Criteria andMovieidsIsNull() {
            addCriterion("movieIds is null");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andMovieidsIsNotNull() {
            addCriterion("movieIds is not null");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andMovieidsEqualTo(String value) {
            addCriterion("movieIds =", value, "movieids");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andMovieidsNotEqualTo(String value) {
            addCriterion("movieIds <>", value, "movieids");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andMovieidsGreaterThan(String value) {
            addCriterion("movieIds >", value, "movieids");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andMovieidsGreaterThanOrEqualTo(String value) {
            addCriterion("movieIds >=", value, "movieids");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andMovieidsLessThan(String value) {
            addCriterion("movieIds <", value, "movieids");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andMovieidsLessThanOrEqualTo(String value) {
            addCriterion("movieIds <=", value, "movieids");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andMovieidsLike(String value) {
            addCriterion("movieIds like", value, "movieids");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andMovieidsNotLike(String value) {
            addCriterion("movieIds not like", value, "movieids");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andMovieidsIn(List<String> values) {
            addCriterion("movieIds in", values, "movieids");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andMovieidsNotIn(List<String> values) {
            addCriterion("movieIds not in", values, "movieids");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andMovieidsBetween(String start, String end) {
            addCriterion("movieIds between", start, end, "movieids");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andMovieidsNotBetween(String start, String end) {
            addCriterion("movieIds not between", start, end, "movieids");
            return (Criteria) this;
        }

        // ==================== 业务增强查询方法 ====================

        /**
         * 分批查询多用户推荐记录（防止IN语句超限）
         * @param userIdList 用户ID集合
         * @param batchSize 单批最大数量
         * @return 当前Criteria对象
         */
        public Criteria andUseridInWithBatch(List<Integer> userIdList, int batchSize) {
            if (userIdList != null && !userIdList.isEmpty()) {
                int totalSize = userIdList.size();
                for (int startIndex = 0; startIndex < totalSize; startIndex += batchSize) {
                    int endIndex = Math.min(startIndex + batchSize, totalSize);
                    List<Integer> subList = userIdList.subList(startIndex, endIndex);
                    addCriterion("userId in", subList, "userid");
                }
            }
            return (Criteria) this;
        }

        /**
         * 模糊匹配包含指定电影ID的记录
         * @param movieId 目标电影ID
         * @return 当前Criteria对象
         */
        public Criteria andMovieidsContains(Integer movieId) {
            if (movieId != null) {
                addCriterion("movieIds like", "%" + movieId + "%", "movieids");
            }
            return (Criteria) this;
        }

        /**
         * 排除包含特定电影ID的推荐
         * @param movieId 需排除的电影ID
         * @return 当前Criteria对象
         */
        public Criteria andMovieidsNotContains(Integer movieId) {
            if (movieId != null) {
                addCriterion("movieIds not like", "%" + movieId + "%", "movieids");
            }
            return (Criteria) this;
        }

        /**
         * 匹配movieIds前缀
         * @param prefix 前缀字符串
         * @return 当前Criteria对象
         */
        public Criteria andMovieidsStartsWith(String prefix) {
            if (prefix != null && !prefix.isEmpty()) {
                addCriterion("movieIds like", prefix + "%", "movieids");
            }
            return (Criteria) this;
        }

        /**
         * 匹配movieIds后缀
         * @param suffix 后缀字符串
         * @return 当前Criteria对象
         */
        public Criteria andMovieidsEndsWith(String suffix) {
            if (suffix != null && !suffix.isEmpty()) {
                addCriterion("movieIds like", "%" + suffix, "movieids");
            }
            return (Criteria) this;
        }

        /**
         * 筛选非空movieIds字段
         * @return 当前Criteria对象
         */
        public Criteria andMovieidsNotEmpty() {
            addCriterion("movieIds is not null");
            addCriterion("movieIds <>", "", "movieids");
            return (Criteria) this;
        }

        // ==================== 静态工厂方法 ====================

        /**
         * 快速构建单用户查询示例
         * @param targetUserId 目标用户ID
         * @return 配置好的RectabExample实例
         */
        public static RectabExample createByUserId(Integer targetUserId) {
            RectabExample exampleInstance = new RectabExample();
            if (targetUserId != null) {
                exampleInstance.createCriteria().andUseridEqualTo(targetUserId);
            }
            exampleInstance.setOrderByClause("userId ASC");
            return exampleInstance;
        }

        /**
         * 构建包含指定电影的推荐查询
         * @param targetMovieId 电影ID
         * @return RectabExample实例
         */
        public static RectabExample createByMovieId(Integer targetMovieId) {
            RectabExample exampleInstance = new RectabExample();
            Criteria criteriaObj = exampleInstance.createCriteria();
            criteriaObj.andMovieidsNotEmpty();
            criteriaObj.andMovieidsContains(targetMovieId);
            return exampleInstance;
        }

        /**
         * 构建带分页功能的查询示例
         * @param filterUserId 过滤用户ID（可为null）
         * @param pageIndex 页码索引（从0开始）
         * @param pageSize 每页记录数
         * @return RectabExample实例
         */
        public static RectabExample createPagedExample(Integer filterUserId, int pageIndex, int pageSize) {
            RectabExample exampleInstance = new RectabExample();
            Criteria criteriaObj = exampleInstance.createCriteria();
            
            if (filterUserId != null) {
                criteriaObj.andUseridEqualTo(filterUserId);
            }
            
            if (pageIndex < 0) pageIndex = 0;
            if (pageSize <= 0 || pageSize > 100) pageSize = 10;
            
            String orderByClause = "userId ASC LIMIT " + pageSize + " OFFSET " + (pageIndex * pageSize);
            exampleInstance.setOrderByClause(orderByClause);
            
            return exampleInstance;
        }

        /**
         * 构建批量用户查询示例
         * @param userIdCollection 用户ID集合
         * @return RectabExample实例
         */
        public static RectabExample createBatchUserExample(List<Integer> userIdCollection) {
            RectabExample exampleInstance = new RectabExample();
            if (userIdCollection != null && !userIdCollection.isEmpty()) {
                exampleInstance.createCriteria().andUseridIn(userIdCollection);
            }
            exampleInstance.setOrderByClause("userId ASC");
            return exampleInstance;
        }

        /**
         * 为已有Example应用分页参数
         * @param targetExample 目标Example对象
         * @param pageIndex 页码
         * @param pageSize 页面大小
         */
        public static void applyPagination(RectabExample targetExample, int pageIndex, int pageSize) {
            if (targetExample == null) return;
            
            if (pageIndex < 0) pageIndex = 0;
            if (pageSize <= 0 || pageSize > 100) pageSize = 10;
            
            String existingOrderBy = targetExample.getOrderByClause();
            String paginationClause;
            
            if (existingOrderBy != null && !existingOrderBy.contains("LIMIT")) {
                paginationClause = existingOrderBy + " LIMIT " + pageSize + " OFFSET " + (pageIndex * pageSize);
            } else {
                paginationClause = "userId ASC LIMIT " + pageSize + " OFFSET " + (pageIndex * pageSize);
            }
            
            targetExample.setOrderByClause(paginationClause);
        }

        /**
         * 设置默认排序规则
         * @param targetExample 目标Example
         */
        public static void addDefaultOrderBy(RectabExample targetExample) {
            if (targetExample != null && targetExample.getOrderByClause() == null) {
                targetExample.setOrderByClause("userId ASC");
            }
        }

        /**
         * 检测Example是否包含有效查询条件
         * @param targetExample 待检测对象
         * @return true表示存在至少一个有效条件
         */
        public static boolean hasValidConditions(RectabExample targetExample) {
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
    }

    /**
     * 具体查询条件实现类
     * <p>继承GeneratedCriteria以构建实际SQL条件</p>
     */
    public static class Criteria extends GeneratedCriteria {
        protected Criteria() {
            super();
        }
    }

    /**
     * SQL条件封装单元
     * <p>存储单个WHERE条件的完整信息</p>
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
         * 构造无值条件（NULL判断）
         * @param condition SQL片段
         */
        protected Criterion(String condition) {
            this.conditionExpr = condition;
            this.typeHandler = null;
            this.noValue = true;
        }

        /**
         * 构造含类型处理器的单值条件
         * @param condition SQL模板
         * @param value 参数值
         * @param handler 类型处理器
         */
        protected Criterion(String condition, Object value, String handler) {
            this.conditionExpr = condition;
            this.parameterValue = value;
            this.typeHandler = handler;
            this.listValue = (value instanceof List<?>);
            this.singleValue = !this.listValue;
        }

        /**
         * 快捷构造单值条件
         * @param condition SQL模板
         * @param value 绑定值
         */
        protected Criterion(String condition, Object value) {
            this(condition, value, null);
        }

        /**
         * 构造双值条件（BETWEEN场景）
         * @param condition SQL模板
         * @param firstVal 首值
         * @param secondVal 尾值
         * @param handler 类型处理器
         */
        protected Criterion(String condition, Object firstVal, Object secondVal, String handler) {
            this.conditionExpr = condition;
            this.parameterValue = firstVal;
            this.secondParameterValue = secondVal;
            this.typeHandler = handler;
            this.betweenValue = true;
        }

        /**
         * 快捷构造双值条件
         * @param condition SQL模板
         * @param firstVal 首值
         * @param secondVal 尾值
         */
        protected Criterion(String condition, Object firstVal, Object secondVal) {
            this(condition, firstVal, secondVal, null);
        }
    }
}