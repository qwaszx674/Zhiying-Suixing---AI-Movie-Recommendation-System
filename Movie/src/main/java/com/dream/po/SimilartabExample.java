package com.dream.po;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

/**
 * 相似电影关系查询条件构建器
 * <p>用于动态生成similartab表的SQL查询条件，支持多条件组合、排序和去重</p>
 * 
 * @author whk
 * @version 4.0
 * @see Similartab
 */
public class SimilartabExample implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    protected String orderByClause;
    protected boolean distinct;
    protected List<Criteria> oredCriteria;

    public SimilartabExample() {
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

    // ==================== 实用工具方法 ====================

    /**
     * 生成缓存键（用于Redis等缓存系统）
     * @return 唯一的缓存键字符串
     */
    public String generateCacheKey() {
        StringBuilder key = new StringBuilder("similartab:query:");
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
        return "SimilartabExample{" +
               "orderByClause='" + orderByClause + '\'' +
               ", distinct=" + distinct +
               ", criteriaCount=" + (oredCriteria != null ? oredCriteria.size() : 0) +
               '}';
    }

    /**
     * 克隆当前查询对象
     * @return 深拷贝的SimilartabExample
     */
    @SuppressWarnings("unused")
    public SimilartabExample clone() {
        SimilartabExample cloned = new SimilartabExample();
        cloned.setOrderByClause(this.orderByClause);
        cloned.setDistinct(this.distinct);
        return cloned;
    }

    /**
     * 生成查询描述字符串
     * @return 人类可读的查询描述
     */
    @SuppressWarnings("unused")
    public String generateQueryDescription() {
        StringBuilder desc = new StringBuilder("SimilarTab Query: ");
        if (distinct) {
            desc.append("[DISTINCT] ");
        }
        if (orderByClause != null) {
            desc.append("[ORDER: ").append(orderByClause).append("] ");
        }
        desc.append("[Criteria: ").append(oredCriteria.size()).append(" groups]");
        return desc.toString();
    }

    /**
     * 验证查询条件是否有效
     * @return true表示至少有一个条件
     */
    @SuppressWarnings("unused")
    public boolean hasValidConditions() {
        return oredCriteria != null && !oredCriteria.isEmpty() 
               && oredCriteria.stream().anyMatch(Criteria::isValid);
    }

    // ==================== 静态工厂方法 ====================

    /**
     * 查询指定电影的相似记录（静态工厂方法）
     * @param movieId 电影ID
     * @return SimilartabExample
     */
    public static SimilartabExample createByMovieId(Integer movieId) {
        SimilartabExample example = new SimilartabExample();
        Criteria criteria = example.createCriteria();
        criteria.andItemid1EqualTo(movieId);
        return example;
    }

    /**
     * 查询高相似度记录（静态工厂方法）
     * @param minSimilarity 最小相似度阈值
     * @return SimilartabExample
     */
    public static SimilartabExample createByMinSimilarity(Double minSimilarity) {
        SimilartabExample example = new SimilartabExample();
        Criteria criteria = example.createCriteria();
        criteria.andSimilarGreaterThanOrEqualTo(minSimilarity);
        return example;
    }

    /**
     * 查询特定类型的相似度记录（静态工厂方法）
     * @param similarityType 相似度类型
     * @return SimilartabExample
     */
    public static SimilartabExample createBySimilarityType(String similarityType) {
        SimilartabExample example = new SimilartabExample();
        Criteria criteria = example.createCriteria();
        criteria.andSimilarityTypeEqualTo(similarityType);
        return example;
    }

    /**
     * 创建分页查询Example
     * @param pageNum 页码（从0开始）
     * @param pageSize 每页大小
     * @return SimilartabExample实例
     */
    @SuppressWarnings("unused")
    public static SimilartabExample createPagedExample(int pageNum, int pageSize) {
        SimilartabExample example = new SimilartabExample();
        
        if (pageNum < 0) pageNum = 0;
        if (pageSize <= 0 || pageSize > 100) pageSize = 20;
        
        String orderByClause = "similar DESC LIMIT " + pageSize + " OFFSET " + (pageNum * pageSize);
        example.setOrderByClause(orderByClause);
        
        return example;
    }

    /**
     * 创建按权重排序的Example
     * @param limit 返回数量限制
     * @return SimilartabExample实例
     */
    @SuppressWarnings("unused")
    public static SimilartabExample createByWeightDesc(int limit) {
        SimilartabExample example = new SimilartabExample();
        example.setOrderByClause("weight DESC LIMIT " + limit);
        return example;
    }

    /**
     * 创建批量电影ID查询Example
     * @param movieIds 电影ID列表
     * @return SimilartabExample实例
     */
    @SuppressWarnings("unused")
    public static SimilartabExample createByMovieIdList(List<Integer> movieIds) {
        SimilartabExample example = new SimilartabExample();
        if (movieIds != null && !movieIds.isEmpty()) {
            example.createCriteria().andItemid1In(movieIds);
        }
        example.setOrderByClause("similar DESC");
        return example;
    }

    /**
     * 创建获取所有记录的Example
     * @return SimilartabExample实例
     */
    @SuppressWarnings("unused")
    public static SimilartabExample createAllExample() {
        SimilartabExample example = new SimilartabExample();
        example.setOrderByClause("similar DESC");
        return example;
    }

    /**
     * 应用分页参数到已有Example
     * @param targetExample 目标Example对象
     * @param pageNum 页码
     * @param pageSize 每页大小
     */
    @SuppressWarnings("unused")
    public static void applyPagination(SimilartabExample targetExample, int pageNum, int pageSize) {
        if (targetExample == null) return;
        
        if (pageNum < 0) pageNum = 0;
        if (pageSize <= 0 || pageSize > 100) pageSize = 20;
        
        String existingOrderBy = targetExample.getOrderByClause();
        String paginationClause;
        
        if (existingOrderBy != null && !existingOrderBy.contains("LIMIT")) {
            paginationClause = existingOrderBy + " LIMIT " + pageSize + " OFFSET " + (pageNum * pageSize);
        } else {
            paginationClause = "similar DESC LIMIT " + pageSize + " OFFSET " + (pageNum * pageSize);
        }
        
        targetExample.setOrderByClause(paginationClause);
    }

    /**
     * 设置默认排序（相似度降序）
     * @param targetExample 目标Example
     */
    @SuppressWarnings("unused")
    public static void addDefaultOrderBy(SimilartabExample targetExample) {
        if (targetExample != null && targetExample.getOrderByClause() == null) {
            targetExample.setOrderByClause("similar DESC");
        }
    }

    /**
     * 验证Example是否包含有效查询条件
     * @param targetExample 待检测对象
     * @return true表示存在至少一个有效条件
     */
    @SuppressWarnings("unused")
    public static boolean hasValidConditions(SimilartabExample targetExample) {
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
    @SuppressWarnings("unused")
    public static String generateQueryDescription(SimilartabExample exampleInstance) {
        if (exampleInstance == null) return "SimilarTab Query: null";
        
        StringBuilder description = new StringBuilder("SimilarTab Query: ");
        
        if (exampleInstance.distinct) {
            description.append("[DISTINCT] ");
        }
        
        if (exampleInstance.oredCriteria != null) {
            description.append("Conditions: ").append(exampleInstance.oredCriteria.size()).append(" groups");
        }
        
        if (exampleInstance.orderByClause != null) {
            description.append(", Order: ").append(exampleInstance.orderByClause);
        }
        
        return description.toString();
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
                throw new RuntimeException("condition value can not be null");
            }
            criteria.add(new Criterion(condition));
        }

        protected void addCriterion(String condition, Object val, String prop) {
            if (val == null) {
                throw new RuntimeException("Value for " + prop + " can not be null");
            }
            criteria.add(new Criterion(condition, val));
        }

        protected void addCriterion(String condition, Object val1, Object val2, String prop) {
            if (val1 == null || val2 == null) {
                throw new RuntimeException("Between values for " + prop + " can not be null");
            }
            criteria.add(new Criterion(condition, val1, val2));
        }

        // ==================== itemid1 字段查询方法 ====================

        public Criteria andItemid1IsNull() {
            addCriterion("itemid1 is null");
            return (Criteria) this;
        }

        public Criteria andItemid1IsNotNull() {
            addCriterion("itemid1 is not null");
            return (Criteria) this;
        }

        public Criteria andItemid1EqualTo(Integer val) {
            addCriterion("itemid1 =", val, "itemid1");
            return (Criteria) this;
        }

        public Criteria andItemid1NotEqualTo(Integer val) {
            addCriterion("itemid1 <>", val, "itemid1");
            return (Criteria) this;
        }

        public Criteria andItemid1GreaterThan(Integer val) {
            addCriterion("itemid1 >", val, "itemid1");
            return (Criteria) this;
        }

        public Criteria andItemid1GreaterThanOrEqualTo(Integer val) {
            addCriterion("itemid1 >=", val, "itemid1");
            return (Criteria) this;
        }

        public Criteria andItemid1LessThan(Integer val) {
            addCriterion("itemid1 <", val, "itemid1");
            return (Criteria) this;
        }

        public Criteria andItemid1LessThanOrEqualTo(Integer val) {
            addCriterion("itemid1 <=", val, "itemid1");
            return (Criteria) this;
        }

        public Criteria andItemid1In(List<Integer> valList) {
            addCriterion("itemid1 in", valList, "itemid1");
            return (Criteria) this;
        }

        public Criteria andItemid1NotIn(List<Integer> valList) {
            addCriterion("itemid1 not in", valList, "itemid1");
            return (Criteria) this;
        }

        public Criteria andItemid1Between(Integer val1, Integer val2) {
            addCriterion("itemid1 between", val1, val2, "itemid1");
            return (Criteria) this;
        }

        public Criteria andItemid1NotBetween(Integer val1, Integer val2) {
            addCriterion("itemid1 not between", val1, val2, "itemid1");
            return (Criteria) this;
        }

        // ==================== itemid2 字段查询方法 ====================

        public Criteria andItemid2IsNull() {
            addCriterion("itemid2 is null");
            return (Criteria) this;
        }

        public Criteria andItemid2IsNotNull() {
            addCriterion("itemid2 is not null");
            return (Criteria) this;
        }

        public Criteria andItemid2EqualTo(Integer val) {
            addCriterion("itemid2 =", val, "itemid2");
            return (Criteria) this;
        }

        public Criteria andItemid2NotEqualTo(Integer val) {
            addCriterion("itemid2 <>", val, "itemid2");
            return (Criteria) this;
        }

        public Criteria andItemid2GreaterThan(Integer val) {
            addCriterion("itemid2 >", val, "itemid2");
            return (Criteria) this;
        }

        public Criteria andItemid2GreaterThanOrEqualTo(Integer val) {
            addCriterion("itemid2 >=", val, "itemid2");
            return (Criteria) this;
        }

        public Criteria andItemid2LessThan(Integer val) {
            addCriterion("itemid2 <", val, "itemid2");
            return (Criteria) this;
        }

        public Criteria andItemid2LessThanOrEqualTo(Integer val) {
            addCriterion("itemid2 <=", val, "itemid2");
            return (Criteria) this;
        }

        public Criteria andItemid2In(List<Integer> valList) {
            addCriterion("itemid2 in", valList, "itemid2");
            return (Criteria) this;
        }

        public Criteria andItemid2NotIn(List<Integer> valList) {
            addCriterion("itemid2 not in", valList, "itemid2");
            return (Criteria) this;
        }

        public Criteria andItemid2Between(Integer val1, Integer val2) {
            addCriterion("itemid2 between", val1, val2, "itemid2");
            return (Criteria) this;
        }

        public Criteria andItemid2NotBetween(Integer val1, Integer val2) {
            addCriterion("itemid2 not between", val1, val2, "itemid2");
            return (Criteria) this;
        }

        // ==================== similar 字段查询方法 ====================

        public Criteria andSimilarIsNull() {
            addCriterion("similar is null");
            return (Criteria) this;
        }

        public Criteria andSimilarIsNotNull() {
            addCriterion("similar is not null");
            return (Criteria) this;
        }

        public Criteria andSimilarEqualTo(Double val) {
            addCriterion("similar =", val, "similar");
            return (Criteria) this;
        }

        public Criteria andSimilarNotEqualTo(Double val) {
            addCriterion("similar <>", val, "similar");
            return (Criteria) this;
        }

        public Criteria andSimilarGreaterThan(Double val) {
            addCriterion("similar >", val, "similar");
            return (Criteria) this;
        }

        public Criteria andSimilarGreaterThanOrEqualTo(Double val) {
            addCriterion("similar >=", val, "similar");
            return (Criteria) this;
        }

        public Criteria andSimilarLessThan(Double val) {
            addCriterion("similar <", val, "similar");
            return (Criteria) this;
        }

        public Criteria andSimilarLessThanOrEqualTo(Double val) {
            addCriterion("similar <=", val, "similar");
            return (Criteria) this;
        }

        public Criteria andSimilarIn(List<Double> valList) {
            addCriterion("similar in", valList, "similar");
            return (Criteria) this;
        }

        public Criteria andSimilarNotIn(List<Double> valList) {
            addCriterion("similar not in", valList, "similar");
            return (Criteria) this;
        }

        public Criteria andSimilarBetween(Double val1, Double val2) {
            addCriterion("similar between", val1, val2, "similar");
            return (Criteria) this;
        }

        public Criteria andSimilarNotBetween(Double val1, Double val2) {
            addCriterion("similar not between", val1, val2, "similar");
            return (Criteria) this;
        }

        // ==================== similarity_type 字段查询方法 ====================

        public Criteria andSimilarityTypeIsNull() {
            addCriterion("similarity_type is null");
            return (Criteria) this;
        }

        public Criteria andSimilarityTypeIsNotNull() {
            addCriterion("similarity_type is not null");
            return (Criteria) this;
        }

        public Criteria andSimilarityTypeEqualTo(String val) {
            addCriterion("similarity_type =", val, "similarityType");
            return (Criteria) this;
        }

        public Criteria andSimilarityTypeNotEqualTo(String val) {
            addCriterion("similarity_type <>", val, "similarityType");
            return (Criteria) this;
        }

        public Criteria andSimilarityTypeIn(List<String> valList) {
            addCriterion("similarity_type in", valList, "similarityType");
            return (Criteria) this;
        }

        public Criteria andSimilarityTypeNotIn(List<String> valList) {
            addCriterion("similarity_type not in", valList, "similarityType");
            return (Criteria) this;
        }

        public Criteria andSimilarityTypeLike(String val) {
            addCriterion("similarity_type like", val, "similarityType");
            return (Criteria) this;
        }

        public Criteria andSimilarityTypeNotLike(String val) {
            addCriterion("similarity_type not like", val, "similarityType");
            return (Criteria) this;
        }

        // ==================== calculate_time 字段查询方法 ====================

        public Criteria andCalculateTimeIsNull() {
            addCriterion("calculate_time is null");
            return (Criteria) this;
        }

        public Criteria andCalculateTimeIsNotNull() {
            addCriterion("calculate_time is not null");
            return (Criteria) this;
        }

        public Criteria andCalculateTimeEqualTo(Date val) {
            addCriterion("calculate_time =", val, "calculateTime");
            return (Criteria) this;
        }

        public Criteria andCalculateTimeNotEqualTo(Date val) {
            addCriterion("calculate_time <>", val, "calculateTime");
            return (Criteria) this;
        }

        public Criteria andCalculateTimeGreaterThan(Date val) {
            addCriterion("calculate_time >", val, "calculateTime");
            return (Criteria) this;
        }

        public Criteria andCalculateTimeGreaterThanOrEqualTo(Date val) {
            addCriterion("calculate_time >=", val, "calculateTime");
            return (Criteria) this;
        }

        public Criteria andCalculateTimeLessThan(Date val) {
            addCriterion("calculate_time <", val, "calculateTime");
            return (Criteria) this;
        }

        public Criteria andCalculateTimeLessThanOrEqualTo(Date val) {
            addCriterion("calculate_time <=", val, "calculateTime");
            return (Criteria) this;
        }

        public Criteria andCalculateTimeBetween(Date val1, Date val2) {
            addCriterion("calculate_time between", val1, val2, "calculateTime");
            return (Criteria) this;
        }

        public Criteria andCalculateTimeNotBetween(Date val1, Date val2) {
            addCriterion("calculate_time not between", val1, val2, "calculateTime");
            return (Criteria) this;
        }

        // ==================== weight 字段查询方法 ====================

        public Criteria andWeightIsNull() {
            addCriterion("weight is null");
            return (Criteria) this;
        }

        public Criteria andWeightIsNotNull() {
            addCriterion("weight is not null");
            return (Criteria) this;
        }

        public Criteria andWeightEqualTo(Double val) {
            addCriterion("weight =", val, "weight");
            return (Criteria) this;
        }

        public Criteria andWeightNotEqualTo(Double val) {
            addCriterion("weight <>", val, "weight");
            return (Criteria) this;
        }

        public Criteria andWeightGreaterThan(Double val) {
            addCriterion("weight >", val, "weight");
            return (Criteria) this;
        }

        public Criteria andWeightGreaterThanOrEqualTo(Double val) {
            addCriterion("weight >=", val, "weight");
            return (Criteria) this;
        }

        public Criteria andWeightLessThan(Double val) {
            addCriterion("weight <", val, "weight");
            return (Criteria) this;
        }

        public Criteria andWeightLessThanOrEqualTo(Double val) {
            addCriterion("weight <=", val, "weight");
            return (Criteria) this;
        }

        public Criteria andWeightIn(List<Double> valList) {
            addCriterion("weight in", valList, "weight");
            return (Criteria) this;
        }

        public Criteria andWeightNotIn(List<Double> valList) {
            addCriterion("weight not in", valList, "weight");
            return (Criteria) this;
        }

        public Criteria andWeightBetween(Double val1, Double val2) {
            addCriterion("weight between", val1, val2, "weight");
            return (Criteria) this;
        }

        public Criteria andWeightNotBetween(Double val1, Double val2) {
            addCriterion("weight not between", val1, val2, "weight");
            return (Criteria) this;
        }

        // ==================== user_preference_factor 字段查询方法 ====================

        public Criteria andUserPreferenceFactorIsNull() {
            addCriterion("user_preference_factor is null");
            return (Criteria) this;
        }

        public Criteria andUserPreferenceFactorIsNotNull() {
            addCriterion("user_preference_factor is not null");
            return (Criteria) this;
        }

        public Criteria andUserPreferenceFactorEqualTo(Double val) {
            addCriterion("user_preference_factor =", val, "userPreferenceFactor");
            return (Criteria) this;
        }

        public Criteria andUserPreferenceFactorNotEqualTo(Double val) {
            addCriterion("user_preference_factor <>", val, "userPreferenceFactor");
            return (Criteria) this;
        }

        public Criteria andUserPreferenceFactorGreaterThan(Double val) {
            addCriterion("user_preference_factor >", val, "userPreferenceFactor");
            return (Criteria) this;
        }

        public Criteria andUserPreferenceFactorGreaterThanOrEqualTo(Double val) {
            addCriterion("user_preference_factor >=", val, "userPreferenceFactor");
            return (Criteria) this;
        }

        public Criteria andUserPreferenceFactorLessThan(Double val) {
            addCriterion("user_preference_factor <", val, "userPreferenceFactor");
            return (Criteria) this;
        }

        public Criteria andUserPreferenceFactorLessThanOrEqualTo(Double val) {
            addCriterion("user_preference_factor <=", val, "userPreferenceFactor");
            return (Criteria) this;
        }

        public Criteria andUserPreferenceFactorIn(List<Double> valList) {
            addCriterion("user_preference_factor in", valList, "userPreferenceFactor");
            return (Criteria) this;
        }

        public Criteria andUserPreferenceFactorNotIn(List<Double> valList) {
            addCriterion("user_preference_factor not in", valList, "userPreferenceFactor");
            return (Criteria) this;
        }

        public Criteria andUserPreferenceFactorBetween(Double val1, Double val2) {
            addCriterion("user_preference_factor between", val1, val2, "userPreferenceFactor");
            return (Criteria) this;
        }

        public Criteria andUserPreferenceFactorNotBetween(Double val1, Double val2) {
            addCriterion("user_preference_factor not between", val1, val2, "userPreferenceFactor");
            return (Criteria) this;
        }

        // ==================== plot_similarity 字段查询方法 ====================

        public Criteria andPlotSimilarityIsNull() {
            addCriterion("plot_similarity is null");
            return (Criteria) this;
        }

        public Criteria andPlotSimilarityIsNotNull() {
            addCriterion("plot_similarity is not null");
            return (Criteria) this;
        }

        public Criteria andPlotSimilarityEqualTo(Double val) {
            addCriterion("plot_similarity =", val, "plotSimilarity");
            return (Criteria) this;
        }

        public Criteria andPlotSimilarityNotEqualTo(Double val) {
            addCriterion("plot_similarity <>", val, "plotSimilarity");
            return (Criteria) this;
        }

        public Criteria andPlotSimilarityGreaterThan(Double val) {
            addCriterion("plot_similarity >", val, "plotSimilarity");
            return (Criteria) this;
        }

        public Criteria andPlotSimilarityGreaterThanOrEqualTo(Double val) {
            addCriterion("plot_similarity >=", val, "plotSimilarity");
            return (Criteria) this;
        }

        public Criteria andPlotSimilarityLessThan(Double val) {
            addCriterion("plot_similarity <", val, "plotSimilarity");
            return (Criteria) this;
        }

        public Criteria andPlotSimilarityLessThanOrEqualTo(Double val) {
            addCriterion("plot_similarity <=", val, "plotSimilarity");
            return (Criteria) this;
        }

        public Criteria andPlotSimilarityIn(List<Double> valList) {
            addCriterion("plot_similarity in", valList, "plotSimilarity");
            return (Criteria) this;
        }

        public Criteria andPlotSimilarityNotIn(List<Double> valList) {
            addCriterion("plot_similarity not in", valList, "plotSimilarity");
            return (Criteria) this;
        }

        public Criteria andPlotSimilarityBetween(Double val1, Double val2) {
            addCriterion("plot_similarity between", val1, val2, "plotSimilarity");
            return (Criteria) this;
        }

        public Criteria andPlotSimilarityNotBetween(Double val1, Double val2) {
            addCriterion("plot_similarity not between", val1, val2, "plotSimilarity");
            return (Criteria) this;
        }

        // ==================== actor_similarity 字段查询方法 ====================

        public Criteria andActorSimilarityIsNull() {
            addCriterion("actor_similarity is null");
            return (Criteria) this;
        }

        public Criteria andActorSimilarityIsNotNull() {
            addCriterion("actor_similarity is not null");
            return (Criteria) this;
        }

        public Criteria andActorSimilarityEqualTo(Double val) {
            addCriterion("actor_similarity =", val, "actorSimilarity");
            return (Criteria) this;
        }

        public Criteria andActorSimilarityNotEqualTo(Double val) {
            addCriterion("actor_similarity <>", val, "actorSimilarity");
            return (Criteria) this;
        }

        public Criteria andActorSimilarityGreaterThan(Double val) {
            addCriterion("actor_similarity >", val, "actorSimilarity");
            return (Criteria) this;
        }

        public Criteria andActorSimilarityGreaterThanOrEqualTo(Double val) {
            addCriterion("actor_similarity >=", val, "actorSimilarity");
            return (Criteria) this;
        }

        public Criteria andActorSimilarityLessThan(Double val) {
            addCriterion("actor_similarity <", val, "actorSimilarity");
            return (Criteria) this;
        }

        public Criteria andActorSimilarityLessThanOrEqualTo(Double val) {
            addCriterion("actor_similarity <=", val, "actorSimilarity");
            return (Criteria) this;
        }

        public Criteria andActorSimilarityIn(List<Double> valList) {
            addCriterion("actor_similarity in", valList, "actorSimilarity");
            return (Criteria) this;
        }

        public Criteria andActorSimilarityNotIn(List<Double> valList) {
            addCriterion("actor_similarity not in", valList, "actorSimilarity");
            return (Criteria) this;
        }

        public Criteria andActorSimilarityBetween(Double val1, Double val2) {
            addCriterion("actor_similarity between", val1, val2, "actorSimilarity");
            return (Criteria) this;
        }

        public Criteria andActorSimilarityNotBetween(Double val1, Double val2) {
            addCriterion("actor_similarity not between", val1, val2, "actorSimilarity");
            return (Criteria) this;
        }

        // ==================== director_similarity 字段查询方法 ====================

        public Criteria andDirectorSimilarityIsNull() {
            addCriterion("director_similarity is null");
            return (Criteria) this;
        }

        public Criteria andDirectorSimilarityIsNotNull() {
            addCriterion("director_similarity is not null");
            return (Criteria) this;
        }

        public Criteria andDirectorSimilarityEqualTo(Double val) {
            addCriterion("director_similarity =", val, "directorSimilarity");
            return (Criteria) this;
        }

        public Criteria andDirectorSimilarityNotEqualTo(Double val) {
            addCriterion("director_similarity <>", val, "directorSimilarity");
            return (Criteria) this;
        }

        public Criteria andDirectorSimilarityGreaterThan(Double val) {
            addCriterion("director_similarity >", val, "directorSimilarity");
            return (Criteria) this;
        }

        public Criteria andDirectorSimilarityGreaterThanOrEqualTo(Double val) {
            addCriterion("director_similarity >=", val, "directorSimilarity");
            return (Criteria) this;
        }

        public Criteria andDirectorSimilarityLessThan(Double val) {
            addCriterion("director_similarity <", val, "directorSimilarity");
            return (Criteria) this;
        }

        public Criteria andDirectorSimilarityLessThanOrEqualTo(Double val) {
            addCriterion("director_similarity <=", val, "directorSimilarity");
            return (Criteria) this;
        }

        public Criteria andDirectorSimilarityIn(List<Double> valList) {
            addCriterion("director_similarity in", valList, "directorSimilarity");
            return (Criteria) this;
        }

        public Criteria andDirectorSimilarityNotIn(List<Double> valList) {
            addCriterion("director_similarity not in", valList, "directorSimilarity");
            return (Criteria) this;
        }

        public Criteria andDirectorSimilarityBetween(Double val1, Double val2) {
            addCriterion("director_similarity between", val1, val2, "directorSimilarity");
            return (Criteria) this;
        }

        public Criteria andDirectorSimilarityNotBetween(Double val1, Double val2) {
            addCriterion("director_similarity not between", val1, val2, "directorSimilarity");
            return (Criteria) this;
        }

        // ==================== genre_similarity 字段查询方法 ====================

        public Criteria andGenreSimilarityIsNull() {
            addCriterion("genre_similarity is null");
            return (Criteria) this;
        }

        public Criteria andGenreSimilarityIsNotNull() {
            addCriterion("genre_similarity is not null");
            return (Criteria) this;
        }

        public Criteria andGenreSimilarityEqualTo(Double val) {
            addCriterion("genre_similarity =", val, "genreSimilarity");
            return (Criteria) this;
        }

        public Criteria andGenreSimilarityNotEqualTo(Double val) {
            addCriterion("genre_similarity <>", val, "genreSimilarity");
            return (Criteria) this;
        }

        public Criteria andGenreSimilarityGreaterThan(Double val) {
            addCriterion("genre_similarity >", val, "genreSimilarity");
            return (Criteria) this;
        }

        public Criteria andGenreSimilarityGreaterThanOrEqualTo(Double val) {
            addCriterion("genre_similarity >=", val, "genreSimilarity");
            return (Criteria) this;
        }

        public Criteria andGenreSimilarityLessThan(Double val) {
            addCriterion("genre_similarity <", val, "genreSimilarity");
            return (Criteria) this;
        }

        public Criteria andGenreSimilarityLessThanOrEqualTo(Double val) {
            addCriterion("genre_similarity <=", val, "genreSimilarity");
            return (Criteria) this;
        }

        public Criteria andGenreSimilarityIn(List<Double> valList) {
            addCriterion("genre_similarity in", valList, "genreSimilarity");
            return (Criteria) this;
        }

        public Criteria andGenreSimilarityNotIn(List<Double> valList) {
            addCriterion("genre_similarity not in", valList, "genreSimilarity");
            return (Criteria) this;
        }

        public Criteria andGenreSimilarityBetween(Double val1, Double val2) {
            addCriterion("genre_similarity between", val1, val2, "genreSimilarity");
            return (Criteria) this;
        }

        public Criteria andGenreSimilarityNotBetween(Double val1, Double val2) {
            addCriterion("genre_similarity not between", val1, val2, "genreSimilarity");
            return (Criteria) this;
        }

        // ==================== 推荐系统专用便捷方法 ====================

        /**
         * 查询高相似度记录（>= 阈值）
         * @param minSimilarity 最小相似度
         * @return Criteria对象
         */
        public Criteria andSimilarHighThan(Double minSimilarity) {
            if (minSimilarity != null) {
                addCriterion("similar >= ?", minSimilarity, "similar");
            }
            return (Criteria) this;
        }

        /**
         * 查询中等相似度记录（0.5-0.8）
         * @return Criteria对象
         */
        public Criteria andSimilarMediumRange() {
            addCriterion("similar between ? and ?", 0.5, 0.8, "similar");
            return (Criteria) this;
        }

        /**
         * 按相似度类型列表查询
         * @param types 相似度类型列表
         * @return Criteria对象
         */
        public Criteria andSimilarityTypeInAny(List<String> types) {
            if (types != null && !types.isEmpty()) {
                addCriterion("similarity_type in", types, "similarityType");
            }
            return (Criteria) this;
        }

        /**
         * 查询最近计算的相似度记录
         * @param days 天数
         * @return Criteria对象
         */
        public Criteria andCalculateTimeRecentDays(int days) {
            Date date = new Date(System.currentTimeMillis() - days * 24L * 60 * 60 * 1000);
            addCriterion("calculate_time >= ?", date, "calculateTime");
            return (Criteria) this;
        }

        /**
         * 按权重排序（降序）
         * @return Criteria对象
         */
        public Criteria orderByWeightDesc() {
            addCriterion("weight DESC");
            return (Criteria) this;
        }

        /**
         * 按相似度排序（降序）
         * @return Criteria对象
         */
        public Criteria orderBySimilarDesc() {
            addCriterion("similar DESC");
            return (Criteria) this;
        }

        // ==================== 新增便捷方法 ====================

        /**
         * 查询双向相似记录（itemid1=X OR itemid2=X）
         * @param movieId 电影ID
         * @return Criteria对象
         */
        @SuppressWarnings("unused")
        public Criteria andEitherItemidEqualTo(Integer movieId) {
            if (movieId != null) {
                addCriterion("(itemid1 = ? OR itemid2 = ?)", movieId, movieId, "itemid");
            }
            return (Criteria) this;
        }

        /**
         * 排除指定电影ID
         * @param movieId 需排除的电影ID
         * @return Criteria对象
         */
        @SuppressWarnings("unused")
        public Criteria andExcludeMovieId(Integer movieId) {
            if (movieId != null) {
                addCriterion("itemid2 <> ?", movieId, "itemid2");
            }
            return (Criteria) this;
        }

        /**
         * 查询极高相似度记录（>= 0.9）
         * @return Criteria对象
         */
        @SuppressWarnings("unused")
        public Criteria andSimilarVeryHigh() {
            addCriterion("similar >= ?", 0.9, "similar");
            return (Criteria) this;
        }

        /**
         * 查询低相似度记录（< 0.3）
         * @return Criteria对象
         */
        @SuppressWarnings("unused")
        public Criteria andSimilarLow() {
            addCriterion("similar < ?", 0.3, "similar");
            return (Criteria) this;
        }

        /**
         * 按多个维度相似度范围查询
         * @param minPlot 最小剧情相似度
         * @param minActor 最小演员相似度
         * @param minDirector 最小导演相似度
         * @return Criteria对象
         */
        @SuppressWarnings("unused")
        public Criteria andMultiDimensionalSimilarity(Double minPlot, Double minActor, Double minDirector) {
            if (minPlot != null) {
                addCriterion("plot_similarity >= ?", minPlot, "plotSimilarity");
            }
            if (minActor != null) {
                addCriterion("actor_similarity >= ?", minActor, "actorSimilarity");
            }
            if (minDirector != null) {
                addCriterion("director_similarity >= ?", minDirector, "directorSimilarity");
            }
            return (Criteria) this;
        }

        /**
         * 按综合相似度排序（降序）
         * @return Criteria对象
         */
        @SuppressWarnings("unused")
        public Criteria orderByComprehensiveSimilarity() {
            addCriterion("(similar * 0.4 + weight * 0.3 + user_preference_factor * 0.3) DESC");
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
            this.listValue = val instanceof List<?>;
            this.singleValue = !listValue;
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