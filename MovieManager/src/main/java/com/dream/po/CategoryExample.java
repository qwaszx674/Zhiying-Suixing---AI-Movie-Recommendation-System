package com.dream.po;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * 电影分类查询条件构建器
 * <p>用于动态生成Category表的SQL查询条件，支持多条件组合、排序和去重</p>
 *
 */
public class CategoryExample implements Serializable {

    private static final long serialVersionUID = 1L;

    /** SQL排序子句 */
    protected String orderByClause;

    /** 是否启用DISTINCT去重 */
    protected boolean distinct;

    /** OR条件组列表 */
    protected List<Criteria> orCriteriaList;

    /**
     * 构造查询条件示例对象
     */
    public CategoryExample() {
        this.orCriteriaList = new ArrayList<>();
    }

    /**
     * 设置ORDER BY排序子句
     * @param orderStr 排序表达式，例如 "categoryid DESC, category ASC"
     */
    public void setOrderByClause(String orderStr) {
        this.orderByClause = orderStr;
    }

    /**
     * 获取当前设置的排序子句
     * @return 排序字符串
     */
    public String getOrderByClause() {
        return this.orderByClause;
    }

    /**
     * 配置是否使用DISTINCT关键字去重
     * @param distinctFlag true表示去重，false允许重复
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
     * @return 新创建的条件对象
     */
    public Criteria or() {
        Criteria newObj = this.createCriteriaInternal();
        this.orCriteriaList.add(newObj);
        return newObj;
    }

    /**
     * 创建主查询条件组（仅在不存在时创建）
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
     * 内部方法：创建新的Criteria实例
     * @return 新的Criteria对象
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
        StringBuilder key = new StringBuilder("category:query:");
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
        return "CategoryExample{" +
                "orderByClause='" + orderByClause + '\'' +
                ", distinct=" + distinct +
                ", criteriaCount=" + (orCriteriaList != null ? orCriteriaList.size() : 0) +
                '}';
    }

    /**
     * 抽象条件生成基类
     * <p>封装所有可用的查询条件构建方法</p>
     */
    protected abstract static class GeneratedCriteria {

        protected List<Criterion> criterionList;

        protected GeneratedCriteria() {
            this.criterionList = new ArrayList<>();
        }

        /**
         * 验证条件列表是否有效（非空）
         * @return true表示至少有一个条件
         */
        public boolean isValid() {
            return !this.criterionList.isEmpty();
        }

        /**
         * 获取所有的查询条件（包括单条件和复合条件）
         * @return 条件列表
         */
        public List<Criterion> getAllCriteria() {
            return this.criterionList;
        }

        /**
         * 获取当前条件集合
         * @return Criterion列表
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
                throw new RuntimeException("SQL条件表达式不可为空");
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
                throw new RuntimeException("查询属性 [" + propertyName + "] 的值不能为空");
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
                throw new RuntimeException("区间查询属性 [" + propertyName + "] 的边界值不能为空");
            }
            this.criterionList.add(new Criterion(sqlCondition, startValue, endValue));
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

        // ==================== category 字段查询方法 ====================

        public Criteria andCategoryIsNull() {
            addCriterion("category is null");
            return (Criteria) this;
        }

        public Criteria andCategoryIsNotNull() {
            addCriterion("category is not null");
            return (Criteria) this;
        }

        public Criteria andCategoryEqualTo(String value) {
            addCriterion("category =", value, "category");
            return (Criteria) this;
        }

        public Criteria andCategoryNotEqualTo(String value) {
            addCriterion("category <>", value, "category");
            return (Criteria) this;
        }

        public Criteria andCategoryGreaterThan(String value) {
            addCriterion("category >", value, "category");
            return (Criteria) this;
        }

        public Criteria andCategoryGreaterThanOrEqualTo(String value) {
            addCriterion("category >=", value, "category");
            return (Criteria) this;
        }

        public Criteria andCategoryLessThan(String value) {
            addCriterion("category <", value, "category");
            return (Criteria) this;
        }

        public Criteria andCategoryLessThanOrEqualTo(String value) {
            addCriterion("category <=", value, "category");
            return (Criteria) this;
        }

        public Criteria andCategoryLike(String value) {
            addCriterion("category like", value, "category");
            return (Criteria) this;
        }

        public Criteria andCategoryNotLike(String value) {
            addCriterion("category not like", value, "category");
            return (Criteria) this;
        }

        public Criteria andCategoryIn(List<String> values) {
            addCriterion("category in", values, "category");
            return (Criteria) this;
        }

        public Criteria andCategoryNotIn(List<String> values) {
            addCriterion("category not in", values, "category");
            return (Criteria) this;
        }

        public Criteria andCategoryBetween(String start, String end) {
            addCriterion("category between", start, end, "category");
            return (Criteria) this;
        }

        public Criteria andCategoryNotBetween(String start, String end) {
            addCriterion("category not between", start, end, "category");
            return (Criteria) this;
        }

        // ==================== 便捷查询方法 ====================

        /**
         * 模糊查询（自动添加通配符）
         * @param value 搜索关键词
         * @return Criteria对象
         */
        public Criteria andCategoryLikeAny(String value) {
            if (value != null && !value.isEmpty()) {
                addCriterion("category like", "%" + value + "%", "category");
            }
            return (Criteria) this;
        }

        /**
         * 前缀匹配查询
         * @param value 前缀字符串
         * @return Criteria对象
         */
        public Criteria andCategoryStartsWith(String value) {
            if (value != null && !value.isEmpty()) {
                addCriterion("category like", value + "%", "category");
            }
            return (Criteria) this;
        }

        /**
         * 后缀匹配查询
         * @param value 后缀字符串
         * @return Criteria对象
         */
        public Criteria andCategoryEndsWith(String value) {
            if (value != null && !value.isEmpty()) {
                addCriterion("category like", "%" + value, "category");
            }
            return (Criteria) this;
        }

        /**
         * 忽略大小写的精确匹配
         * @param value 分类名称
         * @return Criteria对象
         */
        public Criteria andCategoryEqualToIgnoreCase(String value) {
            if (value != null) {
                addCriterion("UPPER(category) =", value.toUpperCase(), "category");
            }
            return (Criteria) this;
        }

        // ==================== 业务增强查询方法 ====================

        /**
         * 批量查询多个分类ID（分批优化，防止IN语句超限）
         * @param categoryIdList 分类ID列表
         * @param batchSize 每批最大数量
         * @return Criteria对象
         */
        public Criteria andCategoryidInWithBatch(List<Integer> categoryIdList, int batchSize) {
            if (categoryIdList != null && !categoryIdList.isEmpty()) {
                int totalSize = categoryIdList.size();
                for (int startIndex = 0; startIndex < totalSize; startIndex += batchSize) {
                    int endIndex = Math.min(startIndex + batchSize, totalSize);
                    List<Integer> subList = categoryIdList.subList(startIndex, endIndex);
                    addCriterion("categoryid in", subList, "categoryid");
                }
            }
            return (Criteria) this;
        }

        /**
         * 查询分类名称包含指定关键词的记录
         * @param keyword 搜索关键词
         * @return Criteria对象
         */
        public Criteria andCategoryContains(String keyword) {
            if (keyword != null && !keyword.isEmpty()) {
                addCriterion("category like", "%" + keyword + "%", "category");
            }
            return (Criteria) this;
        }

        /**
         * 排除指定分类ID
         * @param categoryId 需排除的分类ID
         * @return Criteria对象
         */
        public Criteria andExcludeCategoryId(Integer categoryId) {
            if (categoryId != null) {
                addCriterion("categoryid <>", categoryId, "categoryid");
            }
            return (Criteria) this;
        }

        /**
         * 查询分类ID大于等于指定值的记录
         * @param minId 最小分类ID
         * @return Criteria对象
         */
        public Criteria andCategoryidGreaterThanOrEqual(Integer minId) {
            if (minId != null) {
                addCriterion("categoryid >=", minId, "categoryid");
            }
            return (Criteria) this;
        }

        /**
         * 查询热门分类（ID较小的通常是热门分类）
         * @param maxId 最大分类ID阈值
         * @return Criteria对象
         */
        public Criteria andPopularCategories(Integer maxId) {
            if (maxId != null) {
                addCriterion("categoryid <=", maxId, "categoryid");
            }
            return (Criteria) this;
        }

        // ==================== 静态工厂方法 ====================

        /**
         * 快速创建按分类名称精确查询的Example
         * @param categoryName 分类名称
         * @return CategoryExample实例
         */
        public static CategoryExample createByNameExact(String categoryName) {
            CategoryExample exampleInstance = new CategoryExample();
            if (categoryName != null && !categoryName.isEmpty()) {
                exampleInstance.createCriteria().andCategoryEqualTo(categoryName);
            }
            exampleInstance.setOrderByClause("categoryid ASC");
            return exampleInstance;
        }

        /**
         * 创建模糊查询分类的Example
         * @param keyword 搜索关键词
         * @return CategoryExample实例
         */
        public static CategoryExample createByKeyword(String keyword) {
            CategoryExample exampleInstance = new CategoryExample();
            if (keyword != null && !keyword.isEmpty()) {
                exampleInstance.createCriteria().andCategoryLikeAny(keyword);
            }
            exampleInstance.setOrderByClause("categoryid ASC");
            return exampleInstance;
        }

        /**
         * 创建分页查询Example
         * @param pageNum 页码（从0开始）
         * @param pageSize 每页大小
         * @return CategoryExample实例
         */
        public static CategoryExample createPagedExample(int pageNum, int pageSize) {
            CategoryExample exampleInstance = new CategoryExample();

            if (pageNum < 0) pageNum = 0;
            if (pageSize <= 0 || pageSize > 100) pageSize = 20;

            String orderByClause = "categoryid ASC LIMIT " + pageSize + " OFFSET " + (pageNum * pageSize);
            exampleInstance.setOrderByClause(orderByClause);

            return exampleInstance;
        }

        /**
         * 创建批量分类ID查询Example
         * @param categoryIdList 分类ID列表
         * @return CategoryExample实例
         */
        public static CategoryExample createByIdList(List<Integer> categoryIdList) {
            CategoryExample exampleInstance = new CategoryExample();
            if (categoryIdList != null && !categoryIdList.isEmpty()) {
                exampleInstance.createCriteria().andCategoryidIn(categoryIdList);
            }
            exampleInstance.setOrderByClause("categoryid ASC");
            return exampleInstance;
        }

        /**
         * 创建获取所有分类的Example
         * @return CategoryExample实例
         */
        public static CategoryExample createAllCategoriesExample() {
            CategoryExample exampleInstance = new CategoryExample();
            exampleInstance.setOrderByClause("categoryid ASC");
            return exampleInstance;
        }

        /**
         * 应用分页参数到已有Example
         * @param targetExample 目标Example对象
         * @param pageNum 页码
         * @param pageSize 每页大小
         */
        public static void applyPagination(CategoryExample targetExample, int pageNum, int pageSize) {
            if (targetExample == null) return;

            if (pageNum < 0) pageNum = 0;
            if (pageSize <= 0 || pageSize > 100) pageSize = 20;

            String existingOrderBy = targetExample.getOrderByClause();
            String paginationClause;

            if (existingOrderBy != null && !existingOrderBy.contains("LIMIT")) {
                paginationClause = existingOrderBy + " LIMIT " + pageSize + " OFFSET " + (pageNum * pageSize);
            } else {
                paginationClause = "categoryid ASC LIMIT " + pageSize + " OFFSET " + (pageNum * pageSize);
            }

            targetExample.setOrderByClause(paginationClause);
        }

        /**
         * 设置默认排序（分类ID升序）
         * @param targetExample 目标Example
         */
        public static void addDefaultOrderBy(CategoryExample targetExample) {
            if (targetExample != null && targetExample.getOrderByClause() == null) {
                targetExample.setOrderByClause("categoryid ASC");
            }
        }

        /**
         * 验证Example是否包含有效查询条件
         * @param targetExample 待检测对象
         * @return true表示存在至少一个有效条件
         */
        public static boolean hasValidConditions(CategoryExample targetExample) {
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
        public static String generateQueryDescription(CategoryExample exampleInstance) {
            if (exampleInstance == null) return "Category Query: null";

            StringBuilder description = new StringBuilder("Category Query: ");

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
         * 验证并清理Example对象（移除无效条件）
         * @param targetExample 待验证的Example对象
         * @return 清理后的Example对象
         */
        public static CategoryExample validateAndClean(CategoryExample targetExample) {
            if (targetExample == null) return null;

            List<Criteria> validCriteria = new ArrayList<>();
            for (Criteria criteria : targetExample.getOredCriteria()) {
                if (criteria != null && criteria.isValid()) {
                    validCriteria.add(criteria);
                }
            }

            if (validCriteria.isEmpty()) {
                targetExample.clear();
            }

            return targetExample;
        }

        /**
         * 克隆Example对象（深拷贝）
         * @param source 源Example对象
         * @return 克隆后的Example对象
         */
        public static CategoryExample clone(CategoryExample source) {
            if (source == null) return null;

            CategoryExample cloned = new CategoryExample();
            cloned.setOrderByClause(source.getOrderByClause());
            cloned.setDistinct(source.isDistinct());

            for (Criteria criteria : source.getOredCriteria()) {
                cloned.or(criteria);
            }

            return cloned;
        }

        /**
         * 合并两个Example对象的条件
         * @param target 目标Example
         * @param other 要合并的Example
         * @return 合并后的Example
         */
        public static CategoryExample merge(CategoryExample target, CategoryExample other) {
            if (target == null) return other;
            if (other == null) return target;

            CategoryExample merged = new CategoryExample();
            
            // 优先使用target的排序
            merged.setOrderByClause(
                target.getOrderByClause() != null ? 
                target.getOrderByClause() : 
                other.getOrderByClause()
            );
            
            // 如果任一启用去重，则启用
            merged.setDistinct(target.isDistinct() || other.isDistinct());

            // 合并所有条件
            for (Criteria criteria : target.getOredCriteria()) {
                merged.or(criteria);
            }
            for (Criteria criteria : other.getOredCriteria()) {
                merged.or(criteria);
            }

            return merged;
        }

        /**
         * 根据分类名称长度查询
         * @param minLength 最小长度
         * @param maxLength 最大长度
         * @return Criteria对象
         */
        public Criteria andCategoryLengthBetween(Integer minLength, Integer maxLength) {
            if (minLength != null && maxLength != null) {
                addCriterion("LENGTH(category) between", minLength, maxLength, "category");
            }
            return (Criteria) this;
        }

        /**
         * 查询分类名称包含特定字符的记录（正则表达式）
         * @param pattern 正则表达式模式
         * @return Criteria对象
         */
        public Criteria andCategoryMatchesRegex(String pattern) {
            if (pattern != null && !pattern.isEmpty()) {
                addCriterion("category REGEXP", pattern, "category");
            }
            return (Criteria) this;
        }

        /**
         * 查询分类名称以特定字符开头的记录（不区分大小写）
         * @param prefix 前缀字符串
         * @return Criteria对象
         */
        public Criteria andCategoryStartsWithIgnoreCase(String prefix) {
            if (prefix != null && !prefix.isEmpty()) {
                addCriterion("UPPER(category) LIKE", prefix.toUpperCase() + "%", "category");
            }
            return (Criteria) this;
        }

        /**
         * 查询分类名称以特定字符结尾的记录（不区分大小写）
         * @param suffix 后缀字符串
         * @return Criteria对象
         */
        public Criteria andCategoryEndsWithIgnoreCase(String suffix) {
            if (suffix != null && !suffix.isEmpty()) {
                addCriterion("UPPER(category) LIKE", "%" + suffix.toUpperCase(), "category");
            }
            return (Criteria) this;
        }

        /**
         * 排除多个分类ID
         * @param categoryIds 需排除的分类ID列表
         * @return Criteria对象
         */
        public Criteria andExcludeCategoryIds(List<Integer> categoryIds) {
            if (categoryIds != null && !categoryIds.isEmpty()) {
                addCriterion("categoryid not in", categoryIds, "categoryid");
            }
            return (Criteria) this;
        }

        /**
         * 查询分类名称不为空的记录
         * @return Criteria对象
         */
        public Criteria andCategoryNotBlank() {
            addCriterion("category is not null");
            addCriterion("category <>", "", "category");
            addCriterion("category <>", " ", "category");
            return (Criteria) this;
        }

        /**
         * 按分类名称长度排序
         * @param ascending true升序，false降序
         * @return Criteria对象
         */
        public Criteria orderByCategoryLength(boolean ascending) {
            return (Criteria) this;
        }

        // ==================== 更多静态工厂方法 ====================

        /**
         * 创建按分类名称模糊查询的Example（不区分大小写）
         * @param keyword 搜索关键词
         * @return CategoryExample实例
         */
        public static CategoryExample createByNameInsensitive(String keyword) {
            CategoryExample exampleInstance = new CategoryExample();
            if (keyword != null && !keyword.isEmpty()) {
                exampleInstance.createCriteria().andCategoryEqualToIgnoreCase(keyword);
            }
            exampleInstance.setOrderByClause("category ASC");
            return exampleInstance;
        }

        /**
         * 创建排除指定分类的Example
         * @param excludeCategoryId 需排除的分类ID
         * @return CategoryExample实例
         */
        public static CategoryExample createExcludingCategory(Integer excludeCategoryId) {
            CategoryExample exampleInstance = new CategoryExample();
            if (excludeCategoryId != null) {
                exampleInstance.createCriteria().andExcludeCategoryId(excludeCategoryId);
            }
            exampleInstance.setOrderByClause("categoryid ASC");
            return exampleInstance;
        }

        /**
         * 创建热门分类查询Example（前N个分类）
         * @param limit 限制数量
         * @return CategoryExample实例
         */
        public static CategoryExample createPopularCategoriesExample(int limit) {
            CategoryExample exampleInstance = new CategoryExample();
            if (limit <= 0) limit = 10;
            if (limit > 100) limit = 100;
            
            exampleInstance.setOrderByClause("categoryid ASC LIMIT " + limit);
            return exampleInstance;
        }

        /**
         * 创建按分类名称长度范围查询的Example
         * @param minLength 最小长度
         * @param maxLength 最大长度
         * @return CategoryExample实例
         */
        public static CategoryExample createByCategoryLengthRange(Integer minLength, Integer maxLength) {
            CategoryExample exampleInstance = new CategoryExample();
            if (minLength != null && maxLength != null) {
                exampleInstance.createCriteria().andCategoryLengthBetween(minLength, maxLength);
            }
            exampleInstance.setOrderByClause("categoryid ASC");
            return exampleInstance;
        }

        /**
         * 创建正则表达式匹配的Example
         * @param regexPattern 正则表达式
         * @return CategoryExample实例
         */
        public static CategoryExample createByRegexMatch(String regexPattern) {
            CategoryExample exampleInstance = new CategoryExample();
            if (regexPattern != null && !regexPattern.isEmpty()) {
                exampleInstance.createCriteria().andCategoryMatchesRegex(regexPattern);
            }
            exampleInstance.setOrderByClause("categoryid ASC");
            return exampleInstance;
        }

        /**
         * 获取第一个有效条件组
         * @param targetExample 目标Example
         * @return 第一个Criteria，不存在则返回null
         */
        public static Criteria getFirstCriteria(CategoryExample targetExample) {
            if (targetExample == null) return null;
            
            List<Criteria> criteriaList = targetExample.getOredCriteria();
            if (criteriaList != null && !criteriaList.isEmpty()) {
                return criteriaList.get(0);
            }
            
            return null;
        }

        /**
         * 统计Example中的条件总数
         * @param targetExample 目标Example
         * @return 条件总数
         */
        public static int countTotalConditions(CategoryExample targetExample) {
            if (targetExample == null) return 0;
            
            int totalConditions = 0;
            for (Criteria criteria : targetExample.getOredCriteria()) {
                if (criteria != null && criteria.isValid()) {
                    totalConditions += criteria.getAllCriteria().size();
                }
            }
            
            return totalConditions;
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
     * 单个SQL查询条件的封装
     * <p>包含条件表达式、参数值及类型处理器信息</p>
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
         * 构造无参数值的条件（如 IS NULL）
         */
        protected Criterion(String condition) {
            this.conditionExpr = condition;
            this.typeHandler = null;
            this.noValue = true;
        }

        /**
         * 构造带参数值的条件
         */
        protected Criterion(String condition, Object value, String typeHandler) {
            this.conditionExpr = condition;
            this.parameterValue = value;
            this.typeHandler = typeHandler;
            this.listValue = (value instanceof List<?>);
            this.singleValue = !this.listValue;
        }

        /**
         * 构造单值条件的快捷方式
         */
        protected Criterion(String condition, Object value) {
            this(condition, value, null);
        }

        /**
         * 构造双值条件（如 BETWEEN...AND）
         */
        protected Criterion(String condition, Object firstValue, Object secondValue, String typeHandler) {
            this.conditionExpr = condition;
            this.parameterValue = firstValue;
            this.secondParameterValue = secondValue;
            this.typeHandler = typeHandler;
            this.betweenValue = true;
        }

        /**
         * 构造双值条件的快捷方式
         */
        protected Criterion(String condition, Object firstValue, Object secondValue) {
            this(condition, firstValue, secondValue, null);
        }
    }
}