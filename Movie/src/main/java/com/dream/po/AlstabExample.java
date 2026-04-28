//o
package com.dream.po;

import java.util.ArrayList;
import java.util.List;

public class AlstabExample {
    protected String orderByClause;
    protected boolean distinct;
    protected List<Criteria> oredCriteria;

    public AlstabExample() {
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
        private final String condition;
        private final Object value;
        private final Object secondValue;
        private final boolean noValue;
        private final boolean singleValue;
        private final boolean betweenValue;
        private final boolean listValue;
        private final String typeHandler;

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
            this.value = null;
            this.secondValue = null;
            this.typeHandler = null;
            this.noValue = true;
            this.singleValue = false;
            this.betweenValue = false;
            this.listValue = false;
        }

        protected Criterion(String condition, Object val, String typeHandler) {
            this.condition = condition;
            this.value = val;
            this.secondValue = null;
            this.typeHandler = typeHandler;
            this.noValue = false;
            this.betweenValue = false;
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
            this.noValue = false;
            this.singleValue = false;
            this.betweenValue = true;
            this.listValue = false;
        }

        protected Criterion(String condition, Object val, Object secondVal) {
            this(condition, val, secondVal, null);
        }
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
            criteria.add(new Criterion(condition, val1, val2.toString()));
        }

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

        @SuppressWarnings("unused")
        public Criteria andUseridEqualTo(Integer val) {
            addCriterion("userId =", val, "userid");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andUseridNotEqualTo(Integer val) {
            addCriterion("userId <>", val, "userid");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andUseridGreaterThan(Integer val) {
            addCriterion("userId >", val, "userid");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andUseridGreaterThanOrEqualTo(Integer val) {
            addCriterion("userId >=", val, "userid");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andUseridLessThan(Integer val) {
            addCriterion("userId <", val, "userid");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andUseridLessThanOrEqualTo(Integer val) {
            addCriterion("userId <=", val, "userid");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andUseridIn(List<Integer> valList) {
            addCriterion("userId in", valList, "userid");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andUseridNotIn(List<Integer> valList) {
            addCriterion("userId not in", valList, "userid");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andUseridBetween(Integer val1, Integer val2) {
            addCriterion("userId between", val1, val2, "userid");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andUseridNotBetween(Integer val1, Integer val2) {
            addCriterion("userId not between", val1, val2, "userid");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andMovieidIsNull() {
            addCriterion("movieId is null");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andMovieidIsNotNull() {
            addCriterion("movieId is not null");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andMovieidEqualTo(Integer val) {
            addCriterion("movieId =", val, "movieid");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andMovieidNotEqualTo(Integer val) {
            addCriterion("movieId <>", val, "movieid");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andMovieidGreaterThan(Integer val) {
            addCriterion("movieId >", val, "movieid");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andMovieidGreaterThanOrEqualTo(Integer val) {
            addCriterion("movieId >=", val, "movieid");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andMovieidLessThan(Integer val) {
            addCriterion("movieId <", val, "movieid");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andMovieidLessThanOrEqualTo(Integer val) {
            addCriterion("movieId <=", val, "movieid");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andMovieidIn(List<Integer> valList) {
            addCriterion("movieId in", valList, "movieid");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andMovieidNotIn(List<Integer> valList) {
            addCriterion("movieId not in", valList, "movieid");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andMovieidBetween(Integer val1, Integer val2) {
            addCriterion("movieId between", val1, val2, "movieid");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andMovieidNotBetween(Integer val1, Integer val2) {
            addCriterion("movieId not between", val1, val2, "movieid");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andRatingIsNull() {
            addCriterion("rating is null");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andRatingIsNotNull() {
            addCriterion("rating is not null");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andRatingEqualTo(Double val) {
            addCriterion("rating =", val, "rating");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andRatingNotEqualTo(Double val) {
            addCriterion("rating <>", val, "rating");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andRatingGreaterThan(Double val) {
            addCriterion("rating >", val, "rating");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andRatingGreaterThanOrEqualTo(Double val) {
            addCriterion("rating >=", val, "rating");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andRatingLessThan(Double val) {
            addCriterion("rating <", val, "rating");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andRatingLessThanOrEqualTo(Double val) {
            addCriterion("rating <=", val, "rating");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andRatingIn(List<Double> valList) {
            addCriterion("rating in", valList, "rating");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andRatingNotIn(List<Double> valList) {
            addCriterion("rating not in", valList, "rating");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andRatingBetween(Double val1, Double val2) {
            addCriterion("rating between", val1, val2, "rating");
            return (Criteria) this;
        }

        @SuppressWarnings("unused")
        public Criteria andRatingNotBetween(Double val1, Double val2) {
            addCriterion("rating not between", val1, val2, "rating");
            return (Criteria) this;
        }

        public Criteria andMovieidInWithBatchSize(List<Integer> valList, int batchSize) {
            if (valList != null && !valList.isEmpty()) {
                for (int i = 0; i < valList.size(); i += batchSize) {
                    int end = Math.min(i + batchSize, valList.size());
                    List<Integer> batch = valList.subList(i, end);
                    addCriterion("movieId in", batch, "movieid");
                }
            }
            return (Criteria) this;
        }

        public Criteria andScoreRange(Double minScore, Double maxScore) {
            if (minScore != null && maxScore != null) {
                addCriterion("rating between", minScore, maxScore, "rating");
            } else if (minScore != null) {
                addCriterion("rating >=", minScore, "rating");
            } else if (maxScore != null) {
                addCriterion("rating <=", maxScore, "rating");
            }
            return (Criteria) this;
        }

        public Criteria andHighScoreMovies(Double threshold) {
            double scoreThreshold = (threshold != null) ? threshold : 4.0;
            addCriterion("rating >=", scoreThreshold, "rating");
            return (Criteria) this;
        }

        public Criteria andUserPreference(Integer userId, Double minScore) {
            if (userId != null) {
                addCriterion("userId =", userId, "userid");
            }
            if (minScore != null) {
                addCriterion("rating >=", minScore, "rating");
            }
            return (Criteria) this;
        }

        public Criteria andRecommendationCandidates(Integer userId, Integer excludeMovieId) {
            if (userId != null) {
                addCriterion("userId =", userId, "userid");
            }
            if (excludeMovieId != null) {
                addCriterion("movieId <>", excludeMovieId, "movieid");
            }
            addCriterion("rating >=", 3.5, "rating");
            return (Criteria) this;
        }

        public static void applyPagination(AlstabExample example, int pageNum, int pageSize) {
            if (pageNum < 0) pageNum = 0;
            if (pageSize <= 0) pageSize = 10;
            String currentOrderBy = example.getOrderByClause();
            if (currentOrderBy != null && !currentOrderBy.isEmpty()) {
                example.setOrderByClause(currentOrderBy + " LIMIT " + pageSize + " OFFSET " + (pageNum * pageSize));
            } else {
                example.setOrderByClause("rating DESC LIMIT " + pageSize + " OFFSET " + (pageNum * pageSize));
            }
        }

        public static void addOrderByRatingDesc(AlstabExample example) {
            example.setOrderByClause("rating DESC");
        }

        public static void addOrderByMovieIdAsc(AlstabExample example) {
            example.setOrderByClause("movieId ASC");
        }

        public Criteria andStatusEquals(String status) {
            if (status != null && !status.isEmpty()) {
                addCriterion("status =", status, "status");
            }
            return (Criteria) this;
        }

        public Criteria andPredictedScoreRange(Double min, Double max) {
            if (min != null && max != null) {
                addCriterion("rating between", min, max, "rating");
            } else if (min != null) {
                addCriterion("rating >=", min, "rating");
            } else if (max != null) {
                addCriterion("rating <=", max, "rating");
            }
            return (Criteria) this;
        }

        public static AlstabExample createHighScoreExample(Integer userId, Double minScore) {
            AlstabExample example = new AlstabExample();
            Criteria criteria = example.createCriteria();
            if (userId != null) {
                criteria.andUseridEqualTo(userId);
            }
            double threshold = (minScore != null) ? minScore : 4.0;
            criteria.andRatingGreaterThanOrEqualTo(threshold);
            example.setOrderByClause("rating DESC");
            return example;
        }

        public static AlstabExample createUserHistoryExample(Integer userId, int limit) {
            AlstabExample example = new AlstabExample();
            Criteria criteria = example.createCriteria();
            if (userId != null) {
                criteria.andUseridEqualTo(userId);
            }
            example.setOrderByClause("rating DESC");
            if (limit > 0) {
                applyPagination(example, 0, limit);
            }
            return example;
        }

        // ==================== 业务增强查询方法 ====================

        /**
         * 查询用户对某部电影的评分记录
         * @param userId 用户ID
         * @param movieId 电影ID
         * @return Criteria对象
         */
        public Criteria andUserMovieRating(Integer userId, Integer movieId) {
            if (userId != null) {
                addCriterion("userId =", userId, "userid");
            }
            if (movieId != null) {
                addCriterion("movieId =", movieId, "movieid");
            }
            return (Criteria) this;
        }

        /**
         * 查询用户的高评分电影（用于推荐）
         * @param userId 用户ID
         * @param minRating 最低评分阈值
         * @return Criteria对象
         */
        public Criteria andUserHighRatedMovies(Integer userId, Double minRating) {
            if (userId != null) {
                addCriterion("userId =", userId, "userid");
            }
            double threshold = (minRating != null) ? minRating : 4.0;
            addCriterion("rating >=", threshold, "rating");
            return (Criteria) this;
        }

        /**
         * 查询用户的低评分电影（用于排除）
         * @param userId 用户ID
         * @param maxRating 最高评分阈值
         * @return Criteria对象
         */
        public Criteria andUserLowRatedMovies(Integer userId, Double maxRating) {
            if (userId != null) {
                addCriterion("userId =", userId, "userid");
            }
            double threshold = (maxRating != null) ? maxRating : 2.0;
            addCriterion("rating <", threshold, "rating");
            return (Criteria) this;
        }

        /**
         * 查询指定电影的评分分布
         * @param movieId 电影ID
         * @return Criteria对象
         */
        public Criteria andMovieRatingDistribution(Integer movieId) {
            if (movieId != null) {
                addCriterion("movieId =", movieId, "movieid");
            }
            return (Criteria) this;
        }

        /**
         * 查询评分人数超过阈值的电影
         * @param minCount 最小评分人数
         * @return Criteria对象（需配合GROUP BY和HAVING使用）
         */
        public Criteria andPopularMoviesWithMinRaters(int minCount) {
            addCriterion("movieId in (select movieId from alstab group by movieId having count(distinct userId) >= " + minCount + ")");
            return (Criteria) this;
        }

        /**
         * 查询用户对某类电影的评分（需关联category表）
         * @param userId 用户ID
         * @param categoryId 分类ID
         * @return Criteria对象
         */
        public Criteria andUserCategoryRatings(Integer userId, Integer categoryId) {
            if (userId != null) {
                addCriterion("userId =", userId, "userid");
            }
            return (Criteria) this;
        }

        /**
         * 排除用户已评分的电影
         * @param userId 用户ID
         * @return Criteria对象
         */
        public Criteria andExcludeUserRatedMovies(Integer userId) {
            if (userId != null) {
                addCriterion("movieId not in (select movieId from alstab where userId = " + userId + ")");
            }
            return (Criteria) this;
        }

        /**
         * 查询最近评分的记录
         * @param days 天数范围
         * @return Criteria对象
         */
        public Criteria andRecentRatings(int days) {
            addCriterion("ratingTime >= DATE_SUB(NOW(), INTERVAL " + days + " DAY)");
            return (Criteria) this;
        }

        /**
         * 按评分时间范围查询
         * @param startDate 开始日期
         * @param endDate 结束日期
         * @return Criteria对象
         */
        public Criteria andRatingTimeRange(String startDate, String endDate) {
            if (startDate != null) {
                addCriterion("ratingTime >=", startDate, "ratingTime");
            }
            if (endDate != null) {
                addCriterion("ratingTime <=", endDate, "ratingTime");
            }
            return (Criteria) this;
        }

        /**
         * 查询活跃用户（评分次数超过阈值）
         * @param minRatingCount 最小评分次数
         * @return Criteria对象
         */
        public Criteria andActiveUsers(int minRatingCount) {
            addCriterion("userId in (select userId from alstab group by userId having count(*) >= " + minRatingCount + ")");
            return (Criteria) this;
        }

        /**
         * 批量查询多个用户的评分记录
         * @param userIds 用户ID列表
         * @param batchSize 每批大小
         * @return Criteria对象
         */
        public Criteria andUserIdsInWithBatch(List<Integer> userIds, int batchSize) {
            if (userIds != null && !userIds.isEmpty()) {
                for (int i = 0; i < userIds.size(); i += batchSize) {
                    int end = Math.min(i + batchSize, userIds.size());
                    List<Integer> batch = userIds.subList(i, end);
                    addCriterion("userId in", batch, "userid");
                }
            }
            return (Criteria) this;
        }

        /**
         * 查询评分变化趋势（同一用户同一电影的多次评分）
         * @param userId 用户ID
         * @param movieId 电影ID
         * @return Criteria对象
         */
        public Criteria andRatingTrend(Integer userId, Integer movieId) {
            if (userId != null) {
                addCriterion("userId =", userId, "userid");
            }
            if (movieId != null) {
                addCriterion("movieId =", movieId, "movieid");
            }
            addCriterion("ratingTime is not null");
            return (Criteria) this;
        }

        // ==================== 统计分析方法 ====================

        /**
         * 计算某部电影的平均评分
         * @param movieId 电影ID
         * @return Criteria对象
         */
        public Criteria andMovieAverageRating(Integer movieId) {
            if (movieId != null) {
                addCriterion("movieId =", movieId, "movieid");
            }
            return (Criteria) this;
        }

        /**
         * 统计用户的评分次数
         * @param userId 用户ID
         * @return Criteria对象
         */
        public Criteria andUserRatingCount(Integer userId) {
            if (userId != null) {
                addCriterion("userId =", userId, "userid");
            }
            return (Criteria) this;
        }

        /**
         * 查询评分高于平均水平的记录
         * @return Criteria对象
         */
        public Criteria andAboveAverageRating() {
            addCriterion("rating > (select avg(rating) from alstab)");
            return (Criteria) this;
        }

        /**
         * 按评分等级分组查询
         * @param level1Min 等级1最小值（如0-2）
         * @param level2Min 等级2最小值（如2-4）
         * @param level3Min 等级3最小值（如4-5）
         * @return Criteria对象
         */
        public Criteria andRatingLevelGrouping(Double level1Min, Double level2Min, Double level3Min) {
            double l1 = (level1Min != null) ? level1Min : 2.0;
            double l2 = (level2Min != null) ? level2Min : 4.0;
            addCriterion("(case when rating < " + l1 + " then 'low' when rating < " + l2 + " then 'medium' else 'high' end)");
            return (Criteria) this;
        }

        // ==================== 静态工厂方法 ====================

        /**
         * 创建用户对电影的评分查询
         * @param userId 用户ID
         * @param movieId 电影ID
         * @return AlstabExample实例
         */
        public static AlstabExample createByUserAndMovie(Integer userId, Integer movieId) {
            AlstabExample exampleInstance = new AlstabExample();
            Criteria criteria = exampleInstance.createCriteria();
            criteria.andUserMovieRating(userId, movieId);
            return exampleInstance;
        }

        /**
         * 创建用户高评分电影查询
         * @param userId 用户ID
         * @param minRating 最低评分
         * @return AlstabExample实例
         */
        public static AlstabExample createUserFavorites(Integer userId, Double minRating) {
            AlstabExample exampleInstance = new AlstabExample();
            Criteria criteria = exampleInstance.createCriteria();
            criteria.andUserHighRatedMovies(userId, minRating);
            exampleInstance.setOrderByClause("rating DESC");
            return exampleInstance;
        }

        /**
         * 创建电影评分统计查询
         * @param movieId 电影ID
         * @return AlstabExample实例
         */
        public static AlstabExample createMovieStatsExample(Integer movieId) {
            AlstabExample exampleInstance = new AlstabExample();
            Criteria criteria = exampleInstance.createCriteria();
            criteria.andMovieRatingDistribution(movieId);
            return exampleInstance;
        }

        /**
         * 创建推荐候选集查询（排除已评分）
         * @param userId 用户ID
         * @return AlstabExample实例
         */
        public static AlstabExample createRecommendationCandidates(Integer userId) {
            AlstabExample exampleInstance = new AlstabExample();
            Criteria criteria = exampleInstance.createCriteria();
            criteria.andExcludeUserRatedMovies(userId);
            return exampleInstance;
        }

        /**
         * 创建活跃用户查询
         * @param minRatings 最小评分次数
         * @return AlstabExample实例
         */
        public static AlstabExample createActiveUsersExample(int minRatings) {
            AlstabExample exampleInstance = new AlstabExample();
            Criteria criteria = exampleInstance.createCriteria();
            criteria.andActiveUsers(minRatings);
            return exampleInstance;
        }

        /**
         * 创建最近评分查询
         * @param days 天数范围
         * @param limit 返回数量
         * @return AlstabExample实例
         */
        public static AlstabExample createRecentRatingsExample(int days, int limit) {
            AlstabExample exampleInstance = new AlstabExample();
            Criteria criteria = exampleInstance.createCriteria();
            criteria.andRecentRatings(days);
            exampleInstance.setOrderByClause("ratingTime DESC");
            applyPagination(exampleInstance, 0, limit);
            return exampleInstance;
        }

        /**
         * 创建分页查询示例
         * @param pageNum 页码（从0开始）
         * @param pageSize 每页大小
         * @return AlstabExample实例
         */
        public static AlstabExample createPagedExample(int pageNum, int pageSize) {
            AlstabExample exampleInstance = new AlstabExample();
            exampleInstance.setOrderByClause("rating DESC");
            applyPagination(exampleInstance, pageNum, pageSize);
            return exampleInstance;
        }

        /**
         * 应用默认排序（评分降序）
         * @param targetExample 目标Example
         */
        public static void addDefaultOrderBy(AlstabExample targetExample) {
            if (targetExample != null && targetExample.getOrderByClause() == null) {
                targetExample.setOrderByClause("rating DESC");
            }
        }

        /**
         * 验证Example是否包含有效查询条件
         * @param targetExample 待检测对象
         * @return true表示存在至少一个有效条件
         */
        public static boolean hasValidConditions(AlstabExample targetExample) {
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
         * 生成人类可读的查询描述
         * @param exampleInstance Example实例
         * @return 查询描述字符串
         */
        public static String generateQueryDescription(AlstabExample exampleInstance) {
            if (exampleInstance == null) return "ALS Rating Query: null";

            StringBuilder description = new StringBuilder("ALS Rating Query: ");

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

        /**
         * 生成缓存键（用于Redis等缓存系统）
         * @param exampleInstance Example实例
         * @return 唯一的缓存键字符串
         */
        public static String generateCacheKey(AlstabExample exampleInstance) {
            if (exampleInstance == null) return "als:query:null";

            StringBuilder key = new StringBuilder("als:query:");
            key.append("distinct:").append(exampleInstance.distinct).append(":");
            if (exampleInstance.orderByClause != null) {
                key.append("order:").append(exampleInstance.orderByClause.replaceAll("\\s+", "_")).append(":");
            }
            key.append("criteria:").append(exampleInstance.oredCriteria != null ? exampleInstance.oredCriteria.size() : 0);
            return key.toString();
        }
    }

    /**
     * 重写toString方法
     * @return 字符串表示
     */
    @Override
    public String toString() {
        return "AlstabExample{" +
               "orderByClause='" + orderByClause + '\'' +
               ", distinct=" + distinct +
               ", criteriaCount=" + (oredCriteria != null ? oredCriteria.size() : 0) +
               '}';
    }

}

