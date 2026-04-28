package com.dream.mapper;

import com.dream.po.Moviecategory;
import com.dream.po.MoviecategoryExample;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 电影-分类关联数据访问接口
 * <p>提供电影与分类关联表的 CRUD 操作、批量管理、统计分析等功能</p>
 *
 *
 */
public interface MoviecategoryMapper {

    /**
     * 根据动态条件统计关联记录数量
     * @param example 查询条件对象
     * @return 符合条件的关联记录总数
     */
    int countByExample(MoviecategoryExample example);

    /**
     * 根据动态条件删除关联记录
     * @param example 查询条件对象
     * @return 删除的记录数
     */
    int deleteByExample(MoviecategoryExample example);

    /**
     * 根据主键ID删除关联记录
     * @param movcatid 关联记录ID
     * @return 删除的记录数
     */
    int deleteByPrimaryKey(Integer movcatid);

    /**
     * 批量删除关联记录
     * @param ids 关联记录ID列表
     * @return 删除的记录数
     */
    @SuppressWarnings("unused")
    int batchDelete(@Param("ids") List<Integer> ids);

    /**
     * 插入关联记录（全字段）
     * @param record 关联记录对象
     * @return 影响的行数
     */
    int insert(Moviecategory record);

    /**
     * 插入关联记录（选择性字段）
     * @param record 关联记录对象，null字段不插入
     * @return 影响的行数
     */
    int insertSelective(Moviecategory record);

    /**
     * 批量插入关联记录
     * @param relations 关联记录列表
     * @return 影响的行数
     */
    @SuppressWarnings("unused")
    int batchInsert(@Param("relations") List<Moviecategory> relations);

    /**
     * 根据动态条件查询关联记录列表
     * @param example 查询条件对象
     * @return 关联记录列表
     */
    List<Moviecategory> selectByExample(MoviecategoryExample example);

    /**
     * 分页查询关联记录列表(基于 Example)
     * @param example 查询条件对象
     * @param pageNum 页码(从1开始)
     * @param pageSize 每页大小
     * @return 关联记录列表
     */
    @SuppressWarnings("unused")
    List<Moviecategory> selectByExampleWithPagination(@Param("example") MoviecategoryExample example,
                                                      @Param("pageNum") int pageNum,
                                                      @Param("pageSize") int pageSize);

    /**
     * 根据主键ID查询单个关联记录
     * @param movcatid 关联记录ID
     * @return 关联记录对象
     */
    Moviecategory selectByPrimaryKey(Integer movcatid);

    /**
     * 根据条件选择性更新关联记录信息
     * @param record 包含新值的关联记录对象
     * @param example 查询条件对象
     * @return 更新的记录数
     */
    int updateByExampleSelective(@Param("record") Moviecategory record, @Param("example") MoviecategoryExample example);

    /**
     * 根据条件全量更新关联记录信息
     * @param record 包含新值的关联记录对象
     * @param example 查询条件对象
     * @return 更新的记录数
     */
    int updateByExample(@Param("record") Moviecategory record, @Param("example") MoviecategoryExample example);

    /**
     * 根据主键选择性更新关联记录信息
     * @param record 包含新值的关联记录对象
     * @return 更新的记录数
     */
    int updateByPrimaryKeySelective(Moviecategory record);

    /**
     * 根据主键全量更新关联记录信息
     * @param record 包含新值的关联记录对象
     * @return 更新的记录数
     */
    int updateByPrimaryKey(Moviecategory record);

    /**
     * 批量更新关联记录信息
     * @param relations 关联记录列表
     * @return 影响的行数
     */
    @SuppressWarnings("unused")
    int batchUpdate(@Param("relations") List<Moviecategory> relations);

    /**
     * 按电影ID查询所属分类列表
     * @param movieId 电影ID
     * @return 分类关联记录列表
     */
    List<Moviecategory> selectByMovieId(@Param("movieId") Integer movieId);

    /**
     * 按分类ID查询所属电影列表
     * @param categoryId 分类ID
     * @return 电影关联记录列表
     */
    List<Moviecategory> selectByCategoryId(@Param("categoryId") Integer categoryId);

    /**
     * 批量查询多个电影的分类关联
     * @param movieIds 电影ID列表
     * @return 分类关联记录列表
     */
    @SuppressWarnings("unused")
    List<Moviecategory> selectByMovieIds(@Param("movieIds") List<Integer> movieIds);

    /**
     * 批量查询多个分类的电影关联
     * @param categoryIds 分类ID列表
     * @return 电影关联记录列表
     */
    @SuppressWarnings("unused")
    List<Moviecategory> selectByCategoryIds(@Param("categoryIds") List<Integer> categoryIds);

    /**
     * 统计电影的分类数量
     * @param movieId 电影ID
     * @return 分类数量
     */
    int countByMovieId(@Param("movieId") Integer movieId);

    /**
     * 统计分类下的电影数量
     * @param categoryId 分类ID
     * @return 电影数量
     */
    int countByCategoryId(@Param("categoryId") Integer categoryId);

    /**
     * 统计多个分类的电影总数
     * @param categoryIds 分类ID列表
     * @return 电影总数
     */
    @SuppressWarnings("unused")
    int countMoviesInCategories(@Param("categoryIds") List<Integer> categoryIds);

    /**
     * 删除电影的所有分类关联
     * @param movieId 电影ID
     * @return 删除的记录数
     */
    int deleteByMovieId(@Param("movieId") Integer movieId);

    /**
     * 删除分类的所有电影关联
     * @param categoryId 分类ID
     * @return 删除的记录数
     */
    int deleteByCategoryId(@Param("categoryId") Integer categoryId);

    /**
     * 检查电影是否在指定分类中
     * @param movieId 电影ID
     * @param categoryId 分类ID
     * @return 存在返回1，不存在返回0
     */
    int existsByMovieAndCategory(@Param("movieId") Integer movieId, @Param("categoryId") Integer categoryId);

    /**
     * 为电影批量添加分类关联
     * @param movieId 电影ID
     * @param categoryIds 分类ID列表
     * @return 插入的记录数
     */
    @SuppressWarnings("unused")
    int insertBatchForMovie(@Param("movieId") Integer movieId, @Param("categoryIds") List<Integer> categoryIds);

    /**
     * 为分类批量添加电影关联
     * @param categoryId 分类ID
     * @param movieIds 电影ID列表
     * @return 插入的记录数
     */
    @SuppressWarnings("unused")
    int insertBatchForCategory(@Param("categoryId") Integer categoryId, @Param("movieIds") List<Integer> movieIds);

    /**
     * 获取所有分类及其电影数量统计
     * @return 分类ID和电影数量的映射列表
     */
    List<Map<String, Object>> getCategoryMovieCount();

    /**
     * 查询没有分类关联的电影
     * @param limit 返回数量限制
     * @return 电影ID列表
     */
    @SuppressWarnings("unused")
    List<Integer> selectMoviesWithoutCategory(@Param("limit") int limit);

    /**
     * 查询热门分类(按电影数量排序)
     * @param topN 返回前N个分类
     * @return 分类信息和电影数量列表
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> selectPopularCategories(@Param("topN") int topN);

    /**
     * 批量检查多个电影是否在指定分类中
     * @param movieIds 电影ID列表
     * @param categoryId 分类ID
     * @return 存在的电影ID列表
     */
    @SuppressWarnings("unused")
    List<Integer> checkMoviesInCategory(@Param("movieIds") List<Integer> movieIds,
                                        @Param("categoryId") Integer categoryId);

    /**
     * 获取电影的主要分类（第一个分类）
     * @param movieId 电影ID
     * @return 主要分类ID
     */
    Integer getPrimaryCategoryByMovieId(@Param("movieId") Integer movieId);

    /**
     * 复制电影的分类关联到另一个电影
     * @param sourceMovieId 源电影ID
     * @param targetMovieId 目标电影ID
     * @return 插入的记录数
     */
    @SuppressWarnings("unused")
    int copyCategoryFromMovie(@Param("sourceMovieId") Integer sourceMovieId,
                              @Param("targetMovieId") Integer targetMovieId);

    // ==================== 高级查询方法 ====================

    /**
     * 查询电影的详细分类信息(包含分类名称)
     * @param movieId 电影ID
     * @return 分类详情列表
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> selectMovieCategoriesWithDetails(@Param("movieId") Integer movieId);

    /**
     * 查询分类下的热门电影(按评分或浏览量排序)
     * @param categoryId 分类ID
     * @param limit 返回数量限制
     * @return 电影和分类信息
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> selectPopularMoviesInCategory(@Param("categoryId") Integer categoryId,
                                                             @Param("limit") Integer limit);

    /**
     * 查询多个电影的分类信息(优化查询)
     * @param movieIds 电影ID列表
     * @return 电影ID到分类列表的映射
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> selectCategoriesForMovies(@Param("movieIds") List<Integer> movieIds);

    /**
     * 按分类类型查询电影(支持主分类/副分类区分)
     * @param categoryId 分类ID
     * @param isPrimary 是否主分类
     * @param limit 返回数量限制
     * @return 电影列表
     */
    @SuppressWarnings("unused")
    List<Moviecategory> selectByCategoryWithType(@Param("categoryId") Integer categoryId,
                                                  @Param("isPrimary") Boolean isPrimary,
                                                  @Param("limit") Integer limit);

    /**
     * 分页查询分类下的电影
     * @param categoryId 分类ID
     * @param pageNum 页码
     * @param pageSize 每页大小
     * @return 电影关联记录列表
     */
    @SuppressWarnings("unused")
    List<Moviecategory> selectMoviesInCategoryWithPage(@Param("categoryId") Integer categoryId,
                                                        @Param("pageNum") int pageNum,
                                                        @Param("pageSize") int pageSize);

    // ==================== 分类权重管理 ====================

    /**
     * 设置电影分类的权重(用于排序)
     * @param movieId 电影ID
     * @param categoryId 分类ID
     * @param weight 权重值(越大越重要)
     * @return 更新的记录数
     */
    @SuppressWarnings("unused")
    int updateCategoryWeight(@Param("movieId") Integer movieId,
                              @Param("categoryId") Integer categoryId,
                              @Param("weight") Double weight);

    /**
     * 获取电影分类的权重
     * @param movieId 电影ID
     * @param categoryId 分类ID
     * @return 权重值
     */
    @SuppressWarnings("unused")
    Double getCategoryWeight(@Param("movieId") Integer movieId,
                             @Param("categoryId") Integer categoryId);

    /**
     * 按权重排序获取电影分类
     * @param movieId 电影ID
     * @return 分类列表(按权重降序)
     */
    @SuppressWarnings("unused")
    List<Moviecategory> selectCategoriesByWeight(@Param("movieId") Integer movieId);

    // ==================== 智能推荐相关 ====================

    /**
     * 根据用户喜欢的分类推荐电影
     * @param categoryIds 用户喜欢的分类ID列表
     * @param excludeMovieIds 排除的电影ID列表
     * @param limit 推荐数量
     * @return 推荐电影列表
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> recommendMoviesByCategories(@Param("categoryIds") List<Integer> categoryIds,
                                                           @Param("excludeMovieIds") List<Integer> excludeMovieIds,
                                                           @Param("limit") Integer limit);

    /**
     * 查找相似分类的电影(协同过滤)
     * @param movieId 电影ID
     * @param limit 返回数量
     * @return 相似分类电影列表
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> findSimilarCategoryMovies(@Param("movieId") Integer movieId,
                                                         @Param("limit") Integer limit);

    /**
     * 获取分类的共现关系(经常一起出现的分类对)
     * @param categoryId 分类ID
     * @param topN 返回前N个相关分类
     * @return 相关分类列表及共现次数
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> getCoOccurringCategories(@Param("categoryId") Integer categoryId,
                                                        @Param("topN") Integer topN);

    // ==================== 批量操作增强 ====================

    /**
     * 批量更新电影分类(删除旧的,插入新的)
     * @param movieId 电影ID
     * @param newCategoryIds 新分类ID列表
     * @return 影响的行数
     */
    @SuppressWarnings("unused")
    int syncMovieCategories(@Param("movieId") Integer movieId,
                             @Param("newCategoryIds") List<Integer> newCategoryIds);

    /**
     * 批量移动电影到另一个分类
     * @param fromCategoryId 源分类ID
     * @param toCategoryId 目标分类ID
     * @return 更新的记录数
     */
    @SuppressWarnings("unused")
    int moveMoviesToCategory(@Param("fromCategoryId") Integer fromCategoryId,
                              @Param("toCategoryId") Integer toCategoryId);

    /**
     * 批量合并分类(将多个分类合并为一个)
     * @param sourceCategoryIds 源分类ID列表
     * @param targetCategoryId 目标分类ID
     * @return 更新的记录数
     */
    @SuppressWarnings("unused")
    int mergeCategories(@Param("sourceCategoryIds") List<Integer> sourceCategoryIds,
                        @Param("targetCategoryId") Integer targetCategoryId);

    /**
     * 为分类下的所有电影添加标签
     * @param categoryId 分类ID
     * @param tag 标签名称
     * @return 影响的行数
     */
    int addTagToMoviesInCategory(@Param("categoryId") Integer categoryId,
                                  @Param("tag") String tag);

    // ==================== 统计分析增强 ====================

    /**
     * 统计每个分类的平均评分
     * @return 分类ID和平均评分的映射
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> getCategoryAverageRatings();

    /**
     * 统计分类的增长趋势(每月新增电影数)
     * @param categoryId 分类ID
     * @param months 统计月数
     * @return 月度统计数据
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> getCategoryGrowthTrend(@Param("categoryId") Integer categoryId,
                                                      @Param("months") Integer months);

    /**
     * 获取分类的电影分布统计(按年份、评分等)
     * @param categoryId 分类ID
     * @return 分布统计数据
     */
    @SuppressWarnings("unused")
    Map<String, Object> getCategoryDistribution(@Param("categoryId") Integer categoryId);

    /**
     * 比较多个分类的热度指标
     * @param categoryIds 分类ID列表
     * @param days 统计天数
     * @return 热度对比数据
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> compareCategoryPopularity(@Param("categoryIds") List<Integer> categoryIds,
                                                         @Param("days") Integer days);

    /**
     * 获取分类的词云数据(基于电影标题关键词)
     * @param categoryId 分类ID
     * @param topN 返回前N个关键词
     * @return 关键词及频率
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> getCategoryWordCloud(@Param("categoryId") Integer categoryId,
                                                    @Param("topN") Integer topN);

    // ==================== 缓存优化方法 ====================

    /**
     * 预加载热门分类数据到缓存
     * @param cacheKey 缓存键
     * @param topN 加载前N个分类
     * @return 加载的记录数
     */
    @SuppressWarnings("unused")
    int preloadPopularCategories(@Param("cacheKey") String cacheKey,
                                  @Param("topN") Integer topN);

    /**
     * 刷新分类缓存
     * @param categoryId 分类ID
     * @return 是否成功
     */
    @SuppressWarnings("unused")
    boolean refreshCategoryCache(@Param("categoryId") Integer categoryId);

    /**
     * 清理过期的分类关联数据
     * @return 清理的记录数
     */
    @SuppressWarnings("unused")
    int cleanupExpiredRelations();

    // ==================== 导入导出方法 ====================

    /**
     * 导出分类关联数据
     * @param format 导出格式(JSON/CSV)
     * @return 导出的数据字符串
     */
    @SuppressWarnings("unused")
    String exportCategoryRelations(@Param("format") String format);

    /**
     * 从外部数据导入分类关联
     * @param relationsData 关联数据列表
     * @return 导入的记录数
     */
    @SuppressWarnings("unused")
    int importCategoryRelations(@Param("relationsData") List<Map<String, Object>> relationsData);

    // ==================== 数据验证方法 ====================

    /**
     * 检测孤立的分类(没有电影的分类)
     * @return 孤立分类列表
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> findOrphanedCategories();

    /**
     * 检测重复的分类关联
     * @return 重复记录列表
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> findDuplicateRelations();

    /**
     * 验证分类关联的完整性
     * @return 完整性检查结果
     */
    @SuppressWarnings("unused")
    Map<String, Object> validateRelationIntegrity();

    /**
     * 修复损坏的分类关联(引用不存在的电影或分类)
     * @return 修复的记录数
     */
    @SuppressWarnings("unused")
    int repairBrokenRelations();

    // ==================== 搜索优化方法 ====================

    /**
     * 按分类和关键词搜索电影
     * @param categoryId 分类ID
     * @param keyword 搜索关键词
     * @param pageNum 页码
     * @param pageSize 每页大小
     * @return 搜索结果
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> searchMoviesByCategoryAndKeyword(@Param("categoryId") Integer categoryId,
                                                                @Param("keyword") String keyword,
                                                                @Param("pageNum") int pageNum,
                                                                @Param("pageSize") int pageSize);

    /**
     * 获取分类的搜索热度统计
     * @param days 统计天数
     * @return 分类搜索热度
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> getCategorySearchTrending(@Param("days") Integer days);

    // ==================== 多维度分析 ====================

    /**
     * 分析分类的时间模式(哪些时间段该分类更受欢迎)
     * @param categoryId 分类ID
     * @param days 分析天数
     * @return 时间模式数据
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> analyzeCategoryTimePattern(@Param("categoryId") Integer categoryId,
                                                          @Param("days") Integer days);

    /**
     * 获取分类的用户画像(基于观看用户特征)
     * @param categoryId 分类ID
     * @return 用户画像数据
     */
    @SuppressWarnings("unused")
    Map<String, Object> getCategoryUserProfile(@Param("categoryId") Integer categoryId);

    /**
     * 分析分类间的转换路径(用户看完A分类后看B分类)
     * @param fromCategoryId 源分类ID
     * @param toCategoryId 目标分类ID
     * @param days 分析天数
     * @return 转换路径统计
     */
    @SuppressWarnings("unused")
    List<Map<String, Object>> analyzeCategoryTransition(@Param("fromCategoryId") Integer fromCategoryId,
                                                         @Param("toCategoryId") Integer toCategoryId,
                                                         @Param("days") Integer days);
}
