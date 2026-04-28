//o
package com.dream.po;

import java.util.ArrayList;
import java.util.List;

public class MoviecategoryExample {
    protected String orderByClause;
    protected boolean distinct;
    protected List<Criteria> oredCriteria;

    public MoviecategoryExample() {
        oredCriteria = new ArrayList<>();
    }

    public void setOrderByClause(String orderStr) {
        this.orderByClause = orderStr;
    }

    public String getOrderByClause() {
        return orderByClause;
    }

    public void setDistinct(boolean distinctFlag) {
        this.distinct = distinctFlag;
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
        Criteria criteriaObj = createCriteriaInternal();
        oredCriteria.add(criteriaObj);
        return criteriaObj;
    }

    public Criteria createCriteria() {
        Criteria criteriaObj = createCriteriaInternal();
        if (oredCriteria.isEmpty()) {
            oredCriteria.add(criteriaObj);
        }
        return criteriaObj;
    }

    protected Criteria createCriteriaInternal() {
        return new Criteria();
    }

    public void clear() {
        oredCriteria.clear();
        orderByClause = null;
        distinct = false;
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
                throw new RuntimeException("Condition value is not allowed to be null");
            }
            criteria.add(new Criterion(condition));
        }

        protected void addCriterion(String condition, Object val, String field) {
            if (val == null) {
                throw new RuntimeException("Value for " + field + " is not allowed to be null");
            }
            criteria.add(new Criterion(condition, val));
        }

        protected void addCriterion(String condition, Object val1, Object val2, String field) {
            if (val1 == null || val2 == null) {
                throw new RuntimeException("Between values for " + field + " is not allowed to be null");
            }
            criteria.add(new Criterion(condition, val1, val2));
        }

        public Criteria andMovcatidIsNull() {
            addCriterion("movcatid is null");
            return (Criteria) this;
        }

        public Criteria andMovcatidIsNotNull() {
            addCriterion("movcatid is not null");
            return (Criteria) this;
        }

        public Criteria andMovcatidEqualTo(Integer val) {
            addCriterion("movcatid =", val, "movcatid");
            return (Criteria) this;
        }

        public Criteria andMovcatidNotEqualTo(Integer val) {
            addCriterion("movcatid <>", val, "movcatid");
            return (Criteria) this;
        }

        public Criteria andMovcatidGreaterThan(Integer val) {
            addCriterion("movcatid >", val, "movcatid");
            return (Criteria) this;
        }

        public Criteria andMovcatidGreaterThanOrEqualTo(Integer val) {
            addCriterion("movcatid >=", val, "movcatid");
            return (Criteria) this;
        }

        public Criteria andMovcatidLessThan(Integer val) {
            addCriterion("movcatid <", val, "movcatid");
            return (Criteria) this;
        }

        public Criteria andMovcatidLessThanOrEqualTo(Integer val) {
            addCriterion("movcatid <=", val, "movcatid");
            return (Criteria) this;
        }

        public Criteria andMovcatidIn(List<Integer> valList) {
            addCriterion("movcatid in", valList, "movcatid");
            return (Criteria) this;
        }

        public Criteria andMovcatidNotIn(List<Integer> valList) {
            addCriterion("movcatid not in", valList, "movcatid");
            return (Criteria) this;
        }

        public Criteria andMovcatidBetween(Integer val1, Integer val2) {
            addCriterion("movcatid between", val1, val2, "movcatid");
            return (Criteria) this;
        }

        public Criteria andMovcatidNotBetween(Integer val1, Integer val2) {
            addCriterion("movcatid not between", val1, val2, "movcatid");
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

        public Criteria andMovieidEqualTo(Integer val) {
            addCriterion("movieid =", val, "movieid");
            return (Criteria) this;
        }

        public Criteria andMovieidNotEqualTo(Integer val) {
            addCriterion("movieid <>", val, "movieid");
            return (Criteria) this;
        }

        public Criteria andMovieidGreaterThan(Integer val) {
            addCriterion("movieid >", val, "movieid");
            return (Criteria) this;
        }

        public Criteria andMovieidGreaterThanOrEqualTo(Integer val) {
            addCriterion("movieid >=", val, "movieid");
            return (Criteria) this;
        }

        public Criteria andMovieidLessThan(Integer val) {
            addCriterion("movieid <", val, "movieid");
            return (Criteria) this;
        }

        public Criteria andMovieidLessThanOrEqualTo(Integer val) {
            addCriterion("movieid <=", val, "movieid");
            return (Criteria) this;
        }

        public Criteria andMovieidIn(List<Integer> valList) {
            addCriterion("movieid in", valList, "movieid");
            return (Criteria) this;
        }

        public Criteria andMovieidNotIn(List<Integer> valList) {
            addCriterion("movieid not in", valList, "movieid");
            return (Criteria) this;
        }

        public Criteria andMovieidBetween(Integer val1, Integer val2) {
            addCriterion("movieid between", val1, val2, "movieid");
            return (Criteria) this;
        }

        public Criteria andMovieidNotBetween(Integer val1, Integer val2) {
            addCriterion("movieid not between", val1, val2, "movieid");
            return (Criteria) this;
        }

        public Criteria andCategoryidIsNull() {
            addCriterion("categoryid is null");
            return (Criteria) this;
        }

        public Criteria andCategoryidIsNotNull() {
            addCriterion("categoryid is not null");
            return (Criteria) this;
        }

        public Criteria andCategoryidEqualTo(Integer val) {
            addCriterion("categoryid =", val, "categoryid");
            return (Criteria) this;
        }

        public Criteria andCategoryidNotEqualTo(Integer val) {
            addCriterion("categoryid <>", val, "categoryid");
            return (Criteria) this;
        }

        public Criteria andCategoryidGreaterThan(Integer val) {
            addCriterion("categoryid >", val, "categoryid");
            return (Criteria) this;
        }

        public Criteria andCategoryidGreaterThanOrEqualTo(Integer val) {
            addCriterion("categoryid >=", val, "categoryid");
            return (Criteria) this;
        }

        public Criteria andCategoryidLessThan(Integer val) {
            addCriterion("categoryid <", val, "categoryid");
            return (Criteria) this;
        }

        public Criteria andCategoryidLessThanOrEqualTo(Integer val) {
            addCriterion("categoryid <=", val, "categoryid");
            return (Criteria) this;
        }

        public Criteria andCategoryidIn(List<Integer> valList) {
            addCriterion("categoryid in", valList, "categoryid");
            return (Criteria) this;
        }

        public Criteria andCategoryidNotIn(List<Integer> valList) {
            addCriterion("categoryid not in", valList, "categoryid");
            return (Criteria) this;
        }

        public Criteria andCategoryidBetween(Integer val1, Integer val2) {
            addCriterion("categoryid between", val1, val2, "categoryid");
            return (Criteria) this;
        }

        public Criteria andCategoryidNotBetween(Integer val1, Integer val2) {
            addCriterion("categoryid not between", val1, val2, "categoryid");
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

        protected Criterion(String condition, Object val, String typeHandler) {
            this.condition = condition;
            this.value = val;
            this.typeHandler = typeHandler;
            if (val instanceof List<?>) {
                this.listValue = true;
                this.singleValue = false;
            } else {
                this.listValue = false;
                this.singleValue = true;
            }
        }

        protected Criterion(String condition, Object val) {
            this(condition, val, null);
        }

        protected Criterion(String condition, Object val, Object secondVal, String typeHandler) {
            this.condition = condition;
            this.value = val;
            this.secondValue = secondVal;
            this.typeHandler = typeHandler;
            this.betweenValue = true;
        }

        protected Criterion(String condition, Object val, Object secondVal) {
            this(condition, val, secondVal, null);
        }
    }
}