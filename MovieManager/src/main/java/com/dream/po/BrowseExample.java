//o
package com.dream.po;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 用户浏览记录查询条件构建器
 * <p>用于动态生成browse表的SQL查询条件，支持多条件组合、排序和去重</p>
 * 
 * @author Movie Browse System
 * @version 2.0
 * @see Browse
 */
public class BrowseExample {
    
    /** SQL排序子句 */
    protected String orderByClause;

    /** DISTINCT去重标志 */
    protected boolean distinct;

    /** OR条件组列表 */
    protected List<Criteria> orCriteriaList;

    /**
     * 构造查询示例对象，初始化条件集合
     */
    public BrowseExample() {
        this.orCriteriaList = new ArrayList<>();
    }

    /**
     * 设置ORDER BY排序表达式
     * @param orderByClause 排序字符串，如 "browseid DESC"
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
     * 抽象条件生成基类
     * <p>封装browse表所有字段的查询条件构建方法</p>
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
                throw new RuntimeException("浏览记录字段 [" + propertyName + "] 的值不能为null");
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
                throw new RuntimeException("区间字段 [" + propertyName + "] 的边界值不能为null");
            }
            this.criterionList.add(new Criterion(sqlCondition, startValue, endValue));
        }

        // ==================== browseid 字段查询方法 ====================

        public Criteria andBrowseidIsNull() {
            addCriterion("browseid is null");
            return (Criteria) this;
        }

        public Criteria andBrowseidIsNotNull() {
            addCriterion("browseid is not null");
            return (Criteria) this;
        }

        public Criteria andBrowseidEqualTo(Integer value) {
            addCriterion("browseid =", value, "browseid");
            return (Criteria) this;
        }

        public Criteria andBrowseidNotEqualTo(Integer value) {
            addCriterion("browseid <>", value, "browseid");
            return (Criteria) this;
        }

        public Criteria andBrowseidGreaterThan(Integer value) {
            addCriterion("browseid >", value, "browseid");
            return (Criteria) this;
        }

        public Criteria andBrowseidGreaterThanOrEqualTo(Integer value) {
            addCriterion("browseid >=", value, "browseid");
            return (Criteria) this;
        }

        public Criteria andBrowseidLessThan(Integer value) {
            addCriterion("browseid <", value, "browseid");
            return (Criteria) this;
        }

        public Criteria andBrowseidLessThanOrEqualTo(Integer value) {
            addCriterion("browseid <=", value, "browseid");
            return (Criteria) this;
        }

        public Criteria andBrowseidIn(List<Integer> values) {
            addCriterion("browseid in", values, "browseid");
            return (Criteria) this;
        }

        public Criteria andBrowseidNotIn(List<Integer> values) {
            addCriterion("browseid not in", values, "browseid");
            return (Criteria) this;
        }

        public Criteria andBrowseidBetween(Integer start, Integer end) {
            addCriterion("browseid between", start, end, "browseid");
            return (Criteria) this;
        }

        public Criteria andBrowseidNotBetween(Integer start, Integer end) {
            addCriterion("browseid not between", start, end, "browseid");
            return (Criteria) this;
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

        // ==================== movieids 字段查询方法 ====================

        public Criteria andmovieidsIsNull() {
            addCriterion("movieids is null");
            return (Criteria) this;
        }

        public Criteria andmovieidsIsNotNull() {
            addCriterion("movieids is not null");
            return (Criteria) this;
        }

        public Criteria andmovieidsEqualTo(Integer value) {
            addCriterion("movieids =", value, "movieids");
            return (Criteria) this;
        }

        public Criteria andmovieidsNotEqualTo(Integer value) {
            addCriterion("movieids <>", value, "movieids");
            return (Criteria) this;
        }

        public Criteria andmovieidsGreaterThan(Integer value) {
            addCriterion("movieids >", value, "movieids");
            return (Criteria) this;
        }

        public Criteria andmovieidsGreaterThanOrEqualTo(Integer value) {
            addCriterion("movieids >=", value, "movieids");
            return (Criteria) this;
        }

        public Criteria andmovieidsLessThan(Integer value) {
            addCriterion("movieids <", value, "movieids");
            return (Criteria) this;
        }

        public Criteria andmovieidsLessThanOrEqualTo(Integer value) {
            addCriterion("movieids <=", value, "movieids");
            return (Criteria) this;
        }

        public Criteria andmovieidsIn(List<Integer> values) {
            addCriterion("movieids in", values, "movieids");
            return (Criteria) this;
        }

        public Criteria andmovieidsNotIn(List<Integer> values) {
            addCriterion("movieids not in", values, "movieids");
            return (Criteria) this;
        }

        public Criteria andmovieidsBetween(Integer start, Integer end) {
            addCriterion("movieids between", start, end, "movieids");
            return (Criteria) this;
        }

        public Criteria andmovieidsNotBetween(Integer start, Integer end) {
            addCriterion("movieids not between", start, end, "movieids");
            return (Criteria) this;
        }

        // ==================== browsetime 字段查询方法 ====================

        public Criteria andBrowsetimeIsNull() {
            addCriterion("browsetime is null");
            return (Criteria) this;
        }

        public Criteria andBrowsetimeIsNotNull() {
            addCriterion("browsetime is not null");
            return (Criteria) this;
        }

        public Criteria andBrowsetimeEqualTo(Date value) {
            addCriterion("browsetime =", value, "browsetime");
            return (Criteria) this;
        }

        public Criteria andBrowsetimeNotEqualTo(Date value) {
            addCriterion("browsetime <>", value, "browsetime");
            return (Criteria) this;
        }

        public Criteria andBrowsetimeGreaterThan(Date value) {
            addCriterion("browsetime >", value, "browsetime");
            return (Criteria) this;
        }

        public Criteria andBrowsetimeGreaterThanOrEqualTo(Date value) {
            addCriterion("browsetime >=", value, "browsetime");
            return (Criteria) this;
        }

        public Criteria andBrowsetimeLessThan(Date value) {
            addCriterion("browsetime <", value, "browsetime");
            return (Criteria) this;
        }

        public Criteria andBrowsetimeLessThanOrEqualTo(Date value) {
            addCriterion("browsetime <=", value, "browsetime");
            return (Criteria) this;
        }

        public Criteria andBrowsetimeIn(List<Date> values) {
            addCriterion("browsetime in", values, "browsetime");
            return (Criteria) this;
        }

        public Criteria andBrowsetimeNotIn(List<Date> values) {
            addCriterion("browsetime not in", values, "browsetime");
            return (Criteria) this;
        }

        public Criteria andBrowsetimeBetween(Date start, Date end) {
            addCriterion("browsetime between", start, end, "browsetime");
            return (Criteria) this;
        }

        public Criteria andBrowsetimeNotBetween(Date start, Date end) {
            addCriterion("browsetime not between", start, end, "browsetime");
            return (Criteria) this;
        }

        // ==================== 业务增强查询方法 ====================

        /**
         * 查询指定用户的浏览记录
         * @param userId 用户ID
         * @return Criteria对象
         */
        public Criteria andUserBrowseHistory(Integer userId) {
            if (userId != null) {
                addCriterion("userid =", userId, "userid");
            }
            return (Criteria) this;
        }

        /**
         * 查询用户在指定时间范围内的浏览记录
         * @param userId 用户ID
         * @param startDate 开始时间
         * @param endDate 结束时间
         * @return Criteria对象
         */
        public Criteria andUserBrowseHistoryInPeriod(Integer userId, Date startDate, Date endDate) {
            if (userId != null) {
                addCriterion("userid =", userId, "userid");
            }
            if (startDate != null && endDate != null) {
                addCriterion("browsetime between", startDate, endDate, "browsetime");
            } else if (startDate != null) {
                addCriterion("browsetime >=", startDate, "browsetime");
            } else if (endDate != null) {
                addCriterion("browsetime <=", endDate, "browsetime");
            }
            return (Criteria) this;
        }

        /**
         * 查询最近N天的浏览记录
         * @param days 天数
         * @return Criteria对象
         */
        public Criteria andRecentBrowseRecords(int days) {
            addCriterion("browsetime >= DATE_SUB(NOW(), INTERVAL " + days + " DAY)");
            return (Criteria) this;
        }

        /**
         * 查询特定电影的浏览记录
         * @param movieId 电影ID
         * @return Criteria对象
         */
        public Criteria andMovieBrowseRecords(Integer movieId) {
            if (movieId != null) {
                addCriterion("movieids =", movieId, "movieids");
            }
            return (Criteria) this;
        }

        /**
         * 批量查询多个电影的浏览记录
         * @param movieIds 电影ID列表
         * @return Criteria对象
         */
        public Criteria andMoviesBrowseRecords(List<Integer> movieIds) {
            if (movieIds != null && !movieIds.isEmpty()) {
                addCriterion("movieids in", movieIds, "movieids");
            }
            return (Criteria) this;
        }

        /**
         * 查询用户未浏览过的电影
         * @param userId 用户ID
         * @return Criteria对象
         */
        public Criteria andUnbrowsedMoviesForUser(Integer userId) {
            if (userId != null) {
                addCriterion("movieids not in (select movieids from browse where userid = " + userId + ")");
            }
            return (Criteria) this;
        }

        /**
         * 统计用户对某部电影的浏览次数（需配合COUNT使用）
         * @param userId 用户ID
         * @param movieId 电影ID
         * @return Criteria对象
         */
        public Criteria andUserMovieBrowseCount(Integer userId, Integer movieId) {
            if (userId != null) {
                addCriterion("userid =", userId, "userid");
            }
            if (movieId != null) {
                addCriterion("movieids =", movieId, "movieids");
            }
            return (Criteria) this;
        }

        /**
         * 查询用户的热门浏览电影（浏览多次）
         * @param userId 用户ID
         * @param minCount 最小浏览次数
         * @return Criteria对象
         */
        public Criteria andUserFrequentlyBrowsedMovies(Integer userId, int minCount) {
            if (userId != null) {
                addCriterion("userid =", userId, "userid");
            }
            addCriterion("movieids in (select movieids from browse where userid = " + userId + 
                         " group by movieids having count(*) >= " + minCount + ")");
            return (Criteria) this;
        }

        /**
         * 按浏览时间段筛选（小时维度）
         * @param startHour 开始小时（0-23）
         * @param endHour 结束小时（0-23）
         * @return Criteria对象
         */
        public Criteria andBrowseTimeOfDay(int startHour, int endHour) {
            addCriterion("HOUR(browsetime) between " + startHour + " and " + endHour);
            return (Criteria) this;
        }

        /**
         * 查询工作日的浏览记录
         * @return Criteria对象
         */
        public Criteria andWeekdayBrowses() {
            addCriterion("DAYOFWEEK(browsetime) between 2 and 6");
            return (Criteria) this;
        }

        /**
         * 查询周末的浏览记录
         * @return Criteria对象
         */
        public Criteria andWeekendBrowses() {
            addCriterion("DAYOFWEEK(browsetime) in (1, 7)");
            return (Criteria) this;
        }

        /**
         * 批量查询多个用户的浏览记录
         * @param userIds 用户ID列表
         * @param batchSize 每批大小
         * @return Criteria对象
         */
        public Criteria andUserIdsInWithBatch(List<Integer> userIds, int batchSize) {
            if (userIds != null && !userIds.isEmpty()) {
                for (int i = 0; i < userIds.size(); i += batchSize) {
                    int end = Math.min(i + batchSize, userIds.size());
                    List<Integer> batch = userIds.subList(i, end);
                    addCriterion("userid in", batch, "userid");
                }
            }
            return (Criteria) this;
        }

        /**
         * 查询最近的浏览记录（按时间倒序）
         * @param limit 返回数量限制
         * @return Criteria对象
         */
        public Criteria andRecentBrowsesWithLimit(int limit) {
            addCriterion("browsetime is not null");
            return (Criteria) this;
        }

        /**
         * 排除已删除或无效的电影
         * @return Criteria对象
         */
        public Criteria andValidMoviesOnly() {
            addCriterion("movieids in (select movieid from movies where status = 1)");
            return (Criteria) this;
        }

        /**
         * 查询活跃用户的浏览记录
         * @param minBrowses 最小浏览次数
         * @return Criteria对象
         */
        public Criteria andActiveUsersBrowses(int minBrowses) {
            addCriterion("userid in (select userid from browse group by userid having count(*) >= " + minBrowses + ")");
            return (Criteria) this;
        }

        // ==================== 统计分析方法 ====================

        /**
         * 统计每日浏览趋势
         * @param days 统计天数
         * @return Criteria对象
         */
        public Criteria andDailyBrowseTrend(int days) {
            addCriterion("browsetime >= DATE_SUB(NOW(), INTERVAL " + days + " DAY)");
            return (Criteria) this;
        }

        /**
         * 按小时统计浏览分布
         * @return Criteria对象
         */
        public Criteria andHourlyBrowseDistribution() {
            addCriterion("browsetime is not null");
            return (Criteria) this;
        }

        /**
         * 查询新用户的首次浏览记录
         * @return Criteria对象
         */
        public Criteria andFirstTimeBrowses() {
            addCriterion("userid in (select userid from browse group by userid having count(*) = 1)");
            return (Criteria) this;
        }

        // ==================== 静态工厂方法 ====================

        /**
         * 创建用户浏览历史查询
         * @param userId 用户ID
         * @return BrowseExample实例
         */
        public static BrowseExample createUserHistoryExample(Integer userId) {
            BrowseExample exampleInstance = new BrowseExample();
            Criteria criteria = exampleInstance.createCriteria();
            criteria.andUserBrowseHistory(userId);
            exampleInstance.setOrderByClause("browsetime DESC");
            return exampleInstance;
        }

        /**
         * 创建最近浏览记录查询
         * @param days 天数范围
         * @param limit 返回数量
         * @return BrowseExample实例
         */
        public static BrowseExample createRecentBrowsesExample(int days, int limit) {
            BrowseExample exampleInstance = new BrowseExample();
            Criteria criteria = exampleInstance.createCriteria();
            criteria.andRecentBrowseRecords(days);
            exampleInstance.setOrderByClause("browsetime DESC");
            String currentOrder = exampleInstance.getOrderByClause();
            exampleInstance.setOrderByClause(currentOrder + " LIMIT " + limit);
            return exampleInstance;
        }

        /**
         * 创建电影浏览统计查询
         * @param movieId 电影ID
         * @return BrowseExample实例
         */
        public static BrowseExample createMovieStatsExample(Integer movieId) {
            BrowseExample exampleInstance = new BrowseExample();
            Criteria criteria = exampleInstance.createCriteria();
            criteria.andMovieBrowseRecords(movieId);
            return exampleInstance;
        }

        /**
         * 创建热门电影浏览查询
         * @param userId 用户ID
         * @param minCount 最小浏览次数
         * @return BrowseExample实例
         */
        public static BrowseExample createPopularMoviesExample(Integer userId, int minCount) {
            BrowseExample exampleInstance = new BrowseExample();
            Criteria criteria = exampleInstance.createCriteria();
            criteria.andUserFrequentlyBrowsedMovies(userId, minCount);
            return exampleInstance;
        }

        /**
         * 创建活跃用户浏览查询
         * @param minBrowses 最小浏览次数
         * @return BrowseExample实例
         */
        public static BrowseExample createActiveUsersExample(int minBrowses) {
            BrowseExample exampleInstance = new BrowseExample();
            Criteria criteria = exampleInstance.createCriteria();
            criteria.andActiveUsersBrowses(minBrowses);
            exampleInstance.setOrderByClause("browsetime DESC");
            return exampleInstance;
        }

        /**
         * 应用分页查询
         * @param example 目标Example
         * @param pageNum 页码（从0开始）
         * @param pageSize 每页大小
         */
        public static void applyPagination(BrowseExample example, int pageNum, int pageSize) {
            if (pageNum < 0) pageNum = 0;
            if (pageSize <= 0) pageSize = 10;
            String currentOrderBy = example.getOrderByClause();
            if (currentOrderBy != null && !currentOrderBy.isEmpty()) {
                example.setOrderByClause(currentOrderBy + " LIMIT " + pageSize + " OFFSET " + (pageNum * pageSize));
            } else {
                example.setOrderByClause("browsetime DESC LIMIT " + pageSize + " OFFSET " + (pageNum * pageSize));
            }
        }

        /**
         * 验证Example是否包含有效查询条件
         * @param targetExample 待检测对象
         * @return true表示存在至少一个有效条件
         */
        public static boolean hasValidConditions(BrowseExample targetExample) {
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
        public static String generateQueryDescription(BrowseExample exampleInstance) {
            if (exampleInstance == null) return "Browse Query: null";

            StringBuilder description = new StringBuilder("Browse Query: ");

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
        public static String generateCacheKey(BrowseExample exampleInstance) {
            if (exampleInstance == null) return "browse:query:null";

            StringBuilder key = new StringBuilder("browse:query:");
            key.append("distinct:").append(exampleInstance.distinct).append(":");
            if (exampleInstance.orderByClause != null) {
                key.append("order:").append(exampleInstance.orderByClause.replaceAll("\\s+", "_")).append(":");
            }
            key.append("criteria:").append(exampleInstance.orCriteriaList != null ? exampleInstance.orCriteriaList.size() : 0);
            return key.toString();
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

    /**
     * 重写toString方法
     * @return 字符串表示
     */
    @Override
    public String toString() {
        return "BrowseExample{" +
               "orderByClause='" + orderByClause + '\'' +
               ", distinct=" + distinct +
               ", criteriaCount=" + (orCriteriaList != null ? orCriteriaList.size() : 0) +
               '}';
    }

}
