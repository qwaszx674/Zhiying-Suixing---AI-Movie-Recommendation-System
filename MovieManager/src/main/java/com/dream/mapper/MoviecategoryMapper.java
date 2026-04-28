package com.dream.mapper;

import com.dream.po.Moviecategory;
import com.dream.po.MoviecategoryExample;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 电影分类关联表数据访问接口（增强版）
 * <p>提供电影与分类多对多关系的 CRUD 操作、批量处理、统计分析及高级查询功能</p>
 *
 *
 */
public interface MoviecategoryMapper {

    /**
     * 根据动态条件统计电影分类关联数量
     * @param example 查询条件对象
     * @return 符合条件的记录总数
     */
    int countByExample(MoviecategoryExample example);

    /**
     * 根据动态条件删除电影分类关联
     * @param example 查询条件对象
     * @return 删除的记录数
     */
    int deleteByExample(MoviecategoryExample example);

    /**
     * 根据主键 ID 删除电影分类关联
     * @param movieCategoryId 关联记录 ID
     * @return 删除的记录数
     */
    int deleteByPrimaryKey(Integer movieCategoryId);

    /**
     * 插入电影分类关联记录（全字段）
     * @param record 电影分类关联对象
     * @return 影响的行数
     */
    int insert(Moviecategory record);

    /**
     * 插入电影分类关联记录（选择性字段）
     * @param record 电影分类关联对象，null 字段不插入
     * @return 影响的行数
     */
    int insertSelective(Moviecategory record);

    /**
     * 根据动态条件查询电影分类关联列表
     * @param example 查询条件对象
     * @return 电影分类关联列表
     */
    List<Moviecategory> selectByExample(MoviecategoryExample example);

    /**
     * 根据主键 ID 查询单个电影分类关联
     * @param movieCategoryId 关联记录 ID
     * @return 电影分类关联对象
     */
    Moviecategory selectByPrimaryKey(Integer movieCategoryId);

    /**
     * 根据条件选择性更新电影分类关联
     * @param record 包含新值的电影分类关联对象
     * @param example 查询条件对象
     * @return 更新的记录数
     */
    int updateByExampleSelective(@Param("record") Moviecategory record, @Param("example") MoviecategoryExample example);

    /**
     * 根据条件全量更新电影分类关联
     * @param record 包含新值的电影分类关联对象
     * @param example 查询条件对象
     * @return 更新的记录数
     */
    int updateByExample(@Param("record") Moviecategory record, @Param("example") MoviecategoryExample example);

    /**
     * 根据主键选择性更新电影分类关联
     * @param record 包含新值的电影分类关联对象
     * @return 更新的记录数
     */
    int updateByPrimaryKeySelective(Moviecategory record);

    /**
     * 根据主键全量更新电影分类关联
     * @param record 包含新值的电影分类关联对象
     * @return 更新的记录数
     */
    int updateByPrimaryKey(Moviecategory record);

    /**
     * 按电影ID查询分类关联
     * @param movieId 电影ID
     * @return 分类关联列表
     */
    List<Moviecategory> selectByMovieId(@Param("movieId") Integer movieId);

    /**
     * 删除电影的所有分类关联
     * @param movieId 电影ID
     * @return 删除的记录数
     */
    int deleteByMovieId(@Param("movieId") Integer movieId);

    // ========== 以下为新增的增强功能 ==========

    /**
     * 按分类ID查询关联的电影ID列表
     * @param categoryId 分类ID
     * @return 电影ID列表
     */
    List<Integer> selectMovieIdsByCategoryId(@Param("categoryId") Integer categoryId);

    /**
     * 批量插入电影分类关联（支持忽略重复）
     * @param records 关联记录列表
     * @return 插入的记录数
     */
    int batchInsertIgnoreDuplicate(@Param("records") List<Moviecategory> records);

    /**
     * 批量删除指定电影的指定分类关联
     * @param movieId 电影ID
     * @param categoryIds 分类ID列表
     * @return 删除的记录数
     */
    int deleteByMovieIdAndCategoryIds(@Param("movieId") Integer movieId, @Param("categoryIds") List<Integer> categoryIds);

    /**
     * 统计各分类的电影数量
     * @return Map<分类ID, 电影数量>
     */
    List<Map<String, Object>> countMoviesByCategory();

    /**
     * 获取热门标签（电影数量最多的前N个分类）
     * @param limit 限制数量
     * @return Map<分类ID, 电影数量> 列表
     */
    List<Map<String, Object>> selectHotCategories(@Param("limit") Integer limit);

    /**
     * 检查电影是否已关联指定分类
     * @param movieId 电影ID
     * @param categoryId 分类ID
     * @return true-已关联, false-未关联
     */
    boolean existsByMovieIdAndCategoryId(@Param("movieId") Integer movieId, @Param("categoryId") Integer categoryId);

    /**
     * 查询同时属于多个分类的电影ID（交集）
     * @param categoryIds 分类ID列表
     * @return 电影ID列表
     */
    List<Integer> selectMovieIdsByCategoryIntersection(@Param("categoryIds") List<Integer> categoryIds);

    /**
     * 查询属于任意指定分类的电影ID（并集）
     * @param categoryIds 分类ID列表
     * @return 电影ID列表
     */
    List<Integer> selectMovieIdsByCategoryUnion(@Param("categoryIds") List<Integer> categoryIds);

    /**
     * 查询排除指定分类的电影ID
     * @param excludeCategoryIds 需排除的分类ID列表
     * @return 电影ID列表
     */
    List<Integer> selectMovieIdsExcludingCategories(@Param("excludeCategoryIds") List<Integer> excludeCategoryIds);

    /**
     * 更新电影的主分类
     * @param movieId 电影ID
     * @param primaryCategoryId 主分类ID
     * @return 影响的行数
     */
    int updatePrimaryCategory(@Param("movieId") Integer movieId, @Param("primaryCategoryId") Integer primaryCategoryId);

    /**
     * 获取电影的主分类ID
     * @param movieId 电影ID
     * @return 主分类ID
     */
    Integer selectPrimaryCategoryId(@Param("movieId") Integer movieId);

    /**
     * 清理孤立关联（关联的分类或电影已删除）
     * @return 清理的记录数
     */
    int cleanOrphanRelations();
}
