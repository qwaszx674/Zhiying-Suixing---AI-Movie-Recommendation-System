package com.dream.po;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * 管理员查询条件构建器
 * <p>用于动态生成admin表的SQL查询条件，支持多条件组合、排序和去重</p>
 * 
 * @author Movie System Team
 * @version 2.0
 * @see Admin
 */
public class AdminExample implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    protected String orderByClause;
    protected boolean distinct;
    protected List<Criteria> oredCriteria;

    public AdminExample() {
        oredCriteria = new ArrayList<>();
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
        if (criteria != null) {
            oredCriteria.add(criteria);
        }
    }

    public Criteria or() {
        Criteria obj = createCriteriaInternal();
        oredCriteria.add(obj);
        return obj;
    }

    public Criteria createCriteria() {
        Criteria obj = createCriteriaInternal();
        if (oredCriteria.isEmpty()) {
            oredCriteria.add(obj);
        }
        return obj;
    }

    protected Criteria createCriteriaInternal() {
        return new Criteria();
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
    public String generateCacheKey() {
        StringBuilder key = new StringBuilder("admin:query:");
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
        return "AdminExample{" +
               "orderByClause='" + orderByClause + '\'' +
               ", distinct=" + distinct +
               ", criteriaCount=" + (oredCriteria != null ? oredCriteria.size() : 0) +
               '}';
    }

    /**
     * 根据管理员ID查询（静态工厂方法）
     * @param adminId 管理员ID
     * @return AdminExample
     */
    public static AdminExample createByAdminId(Integer adminId) {
        AdminExample example = new AdminExample();
        Criteria criteria = example.createCriteria();
        criteria.andAdminidEqualTo(adminId);
        return example;
    }

    /**
     * 根据用户名查询（静态工厂方法）
     * @param username 用户名
     * @return AdminExample
     */
    public static AdminExample createByUsername(String username) {
        AdminExample example = new AdminExample();
        Criteria criteria = example.createCriteria();
        criteria.andAdminnameEqualTo(username);
        return example;
    }

    /**
     * 管理员登录验证查询（静态工厂方法）
     * @param username 用户名
     * @param password 密码
     * @return AdminExample
     */
    public static AdminExample createForLogin(String username, String password) {
        AdminExample example = new AdminExample();
        Criteria criteria = example.createCriteria();
        criteria.andAdminnameEqualTo(username);
        criteria.andAdminpasswordEqualTo(password);
        return example;
    }

    protected abstract static class GeneratedCriteria {
        protected List<Criterion> criteria;

        protected GeneratedCriteria() {
            criteria = new ArrayList<>();
        }

        public boolean isValid() {
            return !criteria.isEmpty();
        }

        public List<Criterion> getAllCriteria() {
            return criteria;
        }

        public List<Criterion> getCriteria() {
            return criteria;
        }

        protected void addCriterion(String condition) {
            if (condition == null) {
                throw new RuntimeException("condition is null");
            }
            criteria.add(new Criterion(condition));
        }

        protected void addCriterion(String condition, Object val, String field) {
            if (val == null) {
                throw new RuntimeException(field + " is null");
            }
            criteria.add(new Criterion(condition, val));
        }

        protected void addCriterion(String condition, Object val1, Object val2, String field) {
            if (val1 == null || val2 == null) {
                throw new RuntimeException(field + " between value is null");
            }
            criteria.add(new Criterion(condition, val1, val2));
        }

        // ==================== adminid 字段查询方法 ====================

        public Criteria andAdminidIsNull() {
            addCriterion("adminid is null");
            return (Criteria) this;
        }

        public Criteria andAdminidIsNotNull() {
            addCriterion("adminid is not null");
            return (Criteria) this;
        }

        public Criteria andAdminidEqualTo(Integer value) {
            addCriterion("adminid =", value, "adminid");
            return (Criteria) this;
        }

        public Criteria andAdminidNotEqualTo(Integer value) {
            addCriterion("adminid <>", value, "adminid");
            return (Criteria) this;
        }

        public Criteria andAdminidGreaterThan(Integer value) {
            addCriterion("adminid >", value, "adminid");
            return (Criteria) this;
        }

        public Criteria andAdminidGreaterThanOrEqualTo(Integer value) {
            addCriterion("adminid >=", value, "adminid");
            return (Criteria) this;
        }

        public Criteria andAdminidLessThan(Integer value) {
            addCriterion("adminid <", value, "adminid");
            return (Criteria) this;
        }

        public Criteria andAdminidLessThanOrEqualTo(Integer value) {
            addCriterion("adminid <=", value, "adminid");
            return (Criteria) this;
        }

        public Criteria andAdminidIn(List<Integer> values) {
            addCriterion("adminid in", values, "adminid");
            return (Criteria) this;
        }

        public Criteria andAdminidNotIn(List<Integer> values) {
            addCriterion("adminid not in", values, "adminid");
            return (Criteria) this;
        }

        public Criteria andAdminidBetween(Integer value1, Integer value2) {
            addCriterion("adminid between", value1, value2, "adminid");
            return (Criteria) this;
        }

        public Criteria andAdminidNotBetween(Integer value1, Integer value2) {
            addCriterion("adminid not between", value1, value2, "adminid");
            return (Criteria) this;
        }

        // ==================== adminname 字段查询方法 ====================

        public Criteria andAdminnameIsNull() {
            addCriterion("adminname is null");
            return (Criteria) this;
        }

        public Criteria andAdminnameIsNotNull() {
            addCriterion("adminname is not null");
            return (Criteria) this;
        }

        public Criteria andAdminnameEqualTo(String value) {
            addCriterion("adminname =", value, "adminname");
            return (Criteria) this;
        }

        public Criteria andAdminnameNotEqualTo(String value) {
            addCriterion("adminname <>", value, "adminname");
            return (Criteria) this;
        }

        public Criteria andAdminnameGreaterThan(String value) {
            addCriterion("adminname >", value, "adminname");
            return (Criteria) this;
        }

        public Criteria andAdminnameGreaterThanOrEqualTo(String value) {
            addCriterion("adminname >=", value, "adminname");
            return (Criteria) this;
        }

        public Criteria andAdminnameLessThan(String value) {
            addCriterion("adminname <", value, "adminname");
            return (Criteria) this;
        }

        public Criteria andAdminnameLessThanOrEqualTo(String value) {
            addCriterion("adminname <=", value, "adminname");
            return (Criteria) this;
        }

        public Criteria andAdminnameLike(String value) {
            addCriterion("adminname like", value, "adminname");
            return (Criteria) this;
        }

        public Criteria andAdminnameNotLike(String value) {
            addCriterion("adminname not like", value, "adminname");
            return (Criteria) this;
        }

        public Criteria andAdminnameIn(List<String> values) {
            addCriterion("adminname in", values, "adminname");
            return (Criteria) this;
        }

        public Criteria andAdminnameNotIn(List<String> values) {
            addCriterion("adminname not in", values, "adminname");
            return (Criteria) this;
        }

        public Criteria andAdminnameBetween(String value1, String value2) {
            addCriterion("adminname between", value1, value2, "adminname");
            return (Criteria) this;
        }

        public Criteria andAdminnameNotBetween(String value1, String value2) {
            addCriterion("adminname not between", value1, value2, "adminname");
            return (Criteria) this;
        }

        // ==================== adminpassword 字段查询方法 ====================

        public Criteria andAdminpasswordIsNull() {
            addCriterion("adminpassword is null");
            return (Criteria) this;
        }

        public Criteria andAdminpasswordIsNotNull() {
            addCriterion("adminpassword is not null");
            return (Criteria) this;
        }

        public Criteria andAdminpasswordEqualTo(String value) {
            addCriterion("adminpassword =", value, "adminpassword");
            return (Criteria) this;
        }

        public Criteria andAdminpasswordNotEqualTo(String value) {
            addCriterion("adminpassword <>", value, "adminpassword");
            return (Criteria) this;
        }

        public Criteria andAdminpasswordGreaterThan(String value) {
            addCriterion("adminpassword >", value, "adminpassword");
            return (Criteria) this;
        }

        public Criteria andAdminpasswordGreaterThanOrEqualTo(String value) {
            addCriterion("adminpassword >=", value, "adminpassword");
            return (Criteria) this;
        }

        public Criteria andAdminpasswordLessThan(String value) {
            addCriterion("adminpassword <", value, "adminpassword");
            return (Criteria) this;
        }

        public Criteria andAdminpasswordLessThanOrEqualTo(String value) {
            addCriterion("adminpassword <=", value, "adminpassword");
            return (Criteria) this;
        }

        public Criteria andAdminpasswordLike(String value) {
            addCriterion("adminpassword like", value, "adminpassword");
            return (Criteria) this;
        }

        public Criteria andAdminpasswordNotLike(String value) {
            addCriterion("adminpassword not like", value, "adminpassword");
            return (Criteria) this;
        }

        public Criteria andAdminpasswordIn(List<String> values) {
            addCriterion("adminpassword in", values, "adminpassword");
            return (Criteria) this;
        }

        public Criteria andAdminpasswordNotIn(List<String> values) {
            addCriterion("adminpassword not in", values, "adminpassword");
            return (Criteria) this;
        }

        public Criteria andAdminpasswordBetween(String value1, String value2) {
            addCriterion("adminpassword between", value1, value2, "adminpassword");
            return (Criteria) this;
        }

        public Criteria andAdminpasswordNotBetween(String value1, String value2) {
            addCriterion("adminpassword not between", value1, value2, "adminpassword");
            return (Criteria) this;
        }

        // ==================== 管理员专用便捷方法 ====================

        /**
         * 模糊搜索管理员用户名
         * @param keyword 关键词
         * @return Criteria对象
         */
        public Criteria andAdminnameLikeAny(String keyword) {
            if (keyword != null && !keyword.isEmpty()) {
                addCriterion("adminname like", "%" + keyword + "%", "adminname");
            }
            return (Criteria) this;
        }

        /**
         * 前缀匹配管理员用户名
         * @param prefix 前缀字符串
         * @return Criteria对象
         */
        public Criteria andAdminnameStartsWith(String prefix) {
            if (prefix != null && !prefix.isEmpty()) {
                addCriterion("adminname like", prefix + "%", "adminname");
            }
            return (Criteria) this;
        }

        /**
         * 忽略大小写的用户名精确匹配
         * @param username 用户名
         * @return Criteria对象
         */
        public Criteria andAdminnameEqualToIgnoreCase(String username) {
            if (username != null) {
                addCriterion("LOWER(adminname) =", username.toLowerCase(), "adminname");
            }
            return (Criteria) this;
        }

        /**
         * 按ID排序（升序）
         * @return Criteria对象
         */
        public Criteria orderByAdminidAsc() {
            addCriterion("adminid ASC");
            return (Criteria) this;
        }

        /**
         * 按ID排序（降序）
         * @return Criteria对象
         */
        public Criteria orderByAdminidDesc() {
            addCriterion("adminid DESC");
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
            this.condition = condition;
            this.typeHandler = null;
            this.noValue = true;
        }

        protected Criterion(String condition, Object value, String typeHandler) {
            this.condition = condition;
            this.value = value;
            this.typeHandler = typeHandler;
            if (value instanceof List<?>) {
                this.listValue = true;
                this.singleValue = false;
            } else {
                this.listValue = false;
                this.singleValue = true;
            }
        }

        protected Criterion(String condition, Object value) {
            this(condition, value, null);
        }

        protected Criterion(String condition, Object value, Object secondValue, String typeHandler) {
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