//o
package com.dream.po;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 用户信息查询条件构建器
 * <p>用于动态生成user表的SQL查询条件，支持多条件组合、排序、去重和分页</p>
 * 
 * @author User Management System
 * @version 2.0
 * @see User
 */
public class UserExample {

    /** 每页记录数（分页参数） */
    protected Integer size;
    
    /** 起始行号（分页参数） */
    protected Integer startRow;

    /** SQL排序子句 */
    protected String orderByClause;
    
    /** DISTINCT去重标志 */
    protected boolean distinct;
    
    /** OR条件组列表 */
    protected List<Criteria> orCriteriaList;

    /**
     * 获取每页记录数
     * @return 分页大小
     */
    public Integer getSize() {
        return this.size;
    }

    /**
     * 设置每页记录数
     * @param size 分页大小
     */
    public void setSize(Integer size) {
        this.size = size;
    }

    /**
     * 获取起始行号
     * @return 起始行索引
     */
    public Integer getStartRow() {
        return this.startRow;
    }

    /**
     * 设置起始行号
     * @param startRow 起始行索引
     */
    public void setStartRow(Integer startRow) {
        this.startRow = startRow;
    }

    /**
     * 构造查询示例对象，初始化条件集合
     */
    public UserExample() {
        this.orCriteriaList = new ArrayList<>();
    }

    /**
     * 设置ORDER BY排序表达式
     * @param orderStr 排序字符串，如 "userid DESC"
     */
    public void setOrderByClause(String orderStr) {
        this.orderByClause = orderStr;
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
     * @param distinctFlag true表示启用去重
     */
    public void setDistinct(boolean distinctFlag) {
        this.distinct = distinctFlag;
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
     * 抽象条件生成基类
     * <p>封装user表所有字段的查询条件构建方法</p>
     */
    protected abstract static class GeneratedCriteria {
        
        protected List<Criterion> criterionList;

        protected GeneratedCriteria() {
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
         * @param fieldName 字段名称（用于错误提示）
         */
        protected void addCriterion(String sqlCondition, Object paramValue, String fieldName) {
            if (paramValue == null) {
                throw new RuntimeException("用户字段 [" + fieldName + "] 的值不能为null");
            }
            this.criterionList.add(new Criterion(sqlCondition, paramValue));
        }

        /**
         * 添加区间查询条件（BETWEEN...AND）
         * @param sqlCondition SQL条件表达式
         * @param startValue 起始值
         * @param endValue 结束值
         * @param fieldName 字段名称
         */
        protected void addCriterion(String sqlCondition, Object startValue, Object endValue, String fieldName) {
            if (startValue == null || endValue == null) {
                throw new RuntimeException("区间字段 [" + fieldName + "] 的边界值不能为null");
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

        // ==================== username 字段查询方法 ====================

        public Criteria andUsernameIsNull() {
            addCriterion("username is null");
            return (Criteria) this;
        }

        public Criteria andUsernameIsNotNull() {
            addCriterion("username is not null");
            return (Criteria) this;
        }

        public Criteria andUsernameEqualTo(String value) {
            addCriterion("username =", value, "username");
            return (Criteria) this;
        }

        public Criteria andUsernameNotEqualTo(String value) {
            addCriterion("username <>", value, "username");
            return (Criteria) this;
        }

        public Criteria andUsernameGreaterThan(String value) {
            addCriterion("username >", value, "username");
            return (Criteria) this;
        }

        public Criteria andUsernameGreaterThanOrEqualTo(String value) {
            addCriterion("username >=", value, "username");
            return (Criteria) this;
        }

        public Criteria andUsernameLessThan(String value) {
            addCriterion("username <", value, "username");
            return (Criteria) this;
        }

        public Criteria andUsernameLessThanOrEqualTo(String value) {
            addCriterion("username <=", value, "username");
            return (Criteria) this;
        }

        public Criteria andUsernameLike(String value) {
            addCriterion("username like", value, "username");
            return (Criteria) this;
        }

        public Criteria andUsernameNotLike(String value) {
            addCriterion("username not like", value, "username");
            return (Criteria) this;
        }

        public Criteria andUsernameIn(List<String> values) {
            addCriterion("username in", values, "username");
            return (Criteria) this;
        }

        public Criteria andUsernameNotIn(List<String> values) {
            addCriterion("username not in", values, "username");
            return (Criteria) this;
        }

        public Criteria andUsernameBetween(String start, String end) {
            addCriterion("username between", start, end, "username");
            return (Criteria) this;
        }

        public Criteria andUsernameNotBetween(String start, String end) {
            addCriterion("username not between", start, end, "username");
            return (Criteria) this;
        }

        // ==================== password 字段查询方法 ====================

        public Criteria andPasswordIsNull() {
            addCriterion("password is null");
            return (Criteria) this;
        }

        public Criteria andPasswordIsNotNull() {
            addCriterion("password is not null");
            return (Criteria) this;
        }

        public Criteria andPasswordEqualTo(String value) {
            addCriterion("password =", value, "password");
            return (Criteria) this;
        }

        public Criteria andPasswordNotEqualTo(String value) {
            addCriterion("password <>", value, "password");
            return (Criteria) this;
        }

        public Criteria andPasswordGreaterThan(String value) {
            addCriterion("password >", value, "password");
            return (Criteria) this;
        }

        public Criteria andPasswordGreaterThanOrEqualTo(String value) {
            addCriterion("password >=", value, "password");
            return (Criteria) this;
        }

        public Criteria andPasswordLessThan(String value) {
            addCriterion("password <", value, "password");
            return (Criteria) this;
        }

        public Criteria andPasswordLessThanOrEqualTo(String value) {
            addCriterion("password <=", value, "password");
            return (Criteria) this;
        }

        public Criteria andPasswordLike(String value) {
            addCriterion("password like", value, "password");
            return (Criteria) this;
        }

        public Criteria andPasswordNotLike(String value) {
            addCriterion("password not like", value, "password");
            return (Criteria) this;
        }

        public Criteria andPasswordIn(List<String> values) {
            addCriterion("password in", values, "password");
            return (Criteria) this;
        }

        public Criteria andPasswordNotIn(List<String> values) {
            addCriterion("password not in", values, "password");
            return (Criteria) this;
        }

        public Criteria andPasswordBetween(String start, String end) {
            addCriterion("password between", start, end, "password");
            return (Criteria) this;
        }

        public Criteria andPasswordNotBetween(String start, String end) {
            addCriterion("password not between", start, end, "password");
            return (Criteria) this;
        }

        // ==================== registertime 字段查询方法 ====================

        public Criteria andRegistertimeIsNull() {
            addCriterion("registertime is null");
            return (Criteria) this;
        }

        public Criteria andRegistertimeIsNotNull() {
            addCriterion("registertime is not null");
            return (Criteria) this;
        }

        public Criteria andRegistertimeEqualTo(Date value) {
            addCriterion("registertime =", value, "registertime");
            return (Criteria) this;
        }

        public Criteria andRegistertimeNotEqualTo(Date value) {
            addCriterion("registertime <>", value, "registertime");
            return (Criteria) this;
        }

        public Criteria andRegistertimeGreaterThan(Date value) {
            addCriterion("registertime >", value, "registertime");
            return (Criteria) this;
        }

        public Criteria andRegistertimeGreaterThanOrEqualTo(Date value) {
            addCriterion("registertime >=", value, "registertime");
            return (Criteria) this;
        }

        public Criteria andRegistertimeLessThan(Date value) {
            addCriterion("registertime <", value, "registertime");
            return (Criteria) this;
        }

        public Criteria andRegistertimeLessThanOrEqualTo(Date value) {
            addCriterion("registertime <=", value, "registertime");
            return (Criteria) this;
        }

        public Criteria andRegistertimeIn(List<Date> values) {
            addCriterion("registertime in", values, "registertime");
            return (Criteria) this;
        }

        public Criteria andRegistertimeNotIn(List<Date> values) {
            addCriterion("registertime not in", values, "registertime");
            return (Criteria) this;
        }

        public Criteria andRegistertimeBetween(Date start, Date end) {
            addCriterion("registertime between", start, end, "registertime");
            return (Criteria) this;
        }

        public Criteria andRegistertimeNotBetween(Date start, Date end) {
            addCriterion("registertime not between", start, end, "registertime");
            return (Criteria) this;
        }

        // ==================== lastlogintime 字段查询方法 ====================

        public Criteria andLastlogintimeIsNull() {
            addCriterion("lastlogintime is null");
            return (Criteria) this;
        }

        public Criteria andLastlogintimeIsNotNull() {
            addCriterion("lastlogintime is not null");
            return (Criteria) this;
        }

        public Criteria andLastlogintimeEqualTo(Date value) {
            addCriterion("lastlogintime =", value, "lastlogintime");
            return (Criteria) this;
        }

        public Criteria andLastlogintimeNotEqualTo(Date value) {
            addCriterion("lastlogintime <>", value, "lastlogintime");
            return (Criteria) this;
        }

        public Criteria andLastlogintimeGreaterThan(Date value) {
            addCriterion("lastlogintime >", value, "lastlogintime");
            return (Criteria) this;
        }

        public Criteria andLastlogintimeGreaterThanOrEqualTo(Date value) {
            addCriterion("lastlogintime >=", value, "lastlogintime");
            return (Criteria) this;
        }

        public Criteria andLastlogintimeLessThan(Date value) {
            addCriterion("lastlogintime <", value, "lastlogintime");
            return (Criteria) this;
        }

        public Criteria andLastlogintimeLessThanOrEqualTo(Date value) {
            addCriterion("lastlogintime <=", value, "lastlogintime");
            return (Criteria) this;
        }

        public Criteria andLastlogintimeIn(List<Date> values) {
            addCriterion("lastlogintime in", values, "lastlogintime");
            return (Criteria) this;
        }

        public Criteria andLastlogintimeNotIn(List<Date> values) {
            addCriterion("lastlogintime not in", values, "lastlogintime");
            return (Criteria) this;
        }

        public Criteria andLastlogintimeBetween(Date start, Date end) {
            addCriterion("lastlogintime between", start, end, "lastlogintime");
            return (Criteria) this;
        }

        public Criteria andLastlogintimeNotBetween(Date start, Date end) {
            addCriterion("lastlogintime not between", start, end, "lastlogintime");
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