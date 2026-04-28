package com.dream.mapper;

import com.dream.po.Category;
import com.dream.po.CategoryExample;
import com.dream.po.Moviecategory;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 分类数据访问接口
 * <p>提供电影分类表的 CRUD 操作、统计分析、热门查询等功能</p>
 *
 * @author whk
 * @version 3.0
 */
public interface CategoryMapper {

    /**
     * 根据动态条件统计分类数量
     * @param example 查询条件对象
     * @return 符合条件的分类总数
     */
    int countByExample(CategoryExample example);

    /**
     * 根据动态条件删除分类
     * @param example 查询条件对象
     * @return 删除的记录数
     */
    int deleteByExample(CategoryExample example);

    /**
     * 根据主键ID删除分类
     * @param categoryid 分类ID
     * @return 删除的记录数
     */
    int deleteByPrimaryKey(Integer categoryid);

    /**
     * 批量删除分类记录
     * @param categoryIds 分类ID列表
     * @return 删除的记录数
     */
    int batchDelete(@Param("categoryIds") List<Integer> categoryIds);

    /**
     * 插入分类记录（全字段）
     * @param record 分类对象
     * @return 影响的行数
     */
    int insert(Category record);

    /**
     * 插入分类记录（选择性字段）
     * @param record 分类对象，null字段不插入
     * @return 影响的行数
     */
    int insertSelective(Category record);

    /**
     * 批量插入分类记录
     * @param categories 分类列表
     * @return 影响的行数
     */
    int batchInsert(@Param("categories") List<Category> categories);

    /**
     * 根据动态条件查询分类列表
     * @param example 查询条件对象
     * @return 分类列表
     */
    List<Category> selectByExample(CategoryExample example);

    /**
     * 根据主键ID查询单个分类
     * @param categoryid 分类ID
     * @return 分类对象
     */
    Category selectByPrimaryKey(Integer categoryid);

    /**
     * 根据条件选择性更新分类信息
     * @param record 包含新值的分类对象
     * @param example 查询条件对象
     * @return 更新的记录数
     */
    int updateByExampleSelective(@Param("record") Category record, @Param("example") CategoryExample example);

    /**
     * 根据条件全量更新分类信息
     * @param record 包含新值的分类对象
     * @param example 查询条件对象
     * @return 更新的记录数
     */
    int updateByExample(@Param("record") Category record, @Param("example") CategoryExample example);

    /**
     * 根据主键选择性更新分类信息
     * @param record 包含新值的分类对象
     * @return 更新的记录数
     */
    int updateByPrimaryKeySelective(Category record);

    /**
     * 根据主键全量更新分类信息
     * @param record 包含新值的分类对象
     * @return 更新的记录数
     */
    int updateByPrimaryKey(Category record);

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

    /**
     * 获取所有分类及其电影数量统计
     * @return 分类ID和电影数量的映射列表
     */
    List<Map<String, Object>> getCategoryWithMovieCount();

    /**
     * 批量更新分类信息
     * @param categories 分类列表
     * @return 影响的行数
     */
    int batchUpdate(@Param("categories") List<Category> categories);

    /**
     * 查询所有分类列表
     * @param limit 返回数量限制
     * @return 分类列表
     */
    List<Category> selectAllCategories(@Param("limit") int limit);

    /**
     * 按分类名称精确查询
     * @param categoryName 分类名称
     * @return 分类对象
     */
    Category selectByCategoryName(@Param("categoryName") String categoryName);

    /**
     * 按分类名称模糊搜索
     * @param keyword 关键词
     * @param limit 返回数量限制
     * @return 匹配的分类列表
     */
    List<Category> selectByCategoryNameLike(@Param("keyword") String keyword, @Param("limit") int limit);

    /**
     * 查询热门分类（按电影数量排序）
     * @param topN 返回前N个分类
     * @return 分类列表（包含电影数量）
     */
    List<Map<String, Object>> selectPopularCategories(@Param("topN") int topN);

    /**
     * 查询Top N分类（按ID排序）
     * @param topN 返回前N个分类
     * @return 分类列表
     */
    List<Category> selectTopNCategories(@Param("topN") int topN);

    /**
     * 统计分类下的电影数量
     * @param categoryId 分类ID
     * @return 电影数量
     */
    int countMoviesByCategory(@Param("categoryId") Integer categoryId);

    /**
     * 统计分类总数
     * @return 分类总数
     */
    int countAllCategories();

    /**
     * 检查分类名称是否已存在
     * @param categoryName 分类名称
     * @return 存在的记录数（0表示不存在）
     */
    int existsByCategoryName(@Param("categoryName") String categoryName);

    /**
     * 批量检查分类是否存在
     * @param categoryIds 分类ID列表
     * @return 存在的分类ID列表
     */
    List<Integer> checkCategoriesExist(@Param("categoryIds") List<Integer> categoryIds);

    /**
     * 删除分类及其与电影的关联关系
     * @param categoryId 分类ID
     * @return 删除的记录数（包括关联关系）
     */
    int deleteWithMovieRelations(@Param("categoryId") Integer categoryId);

    /**
     * 更新分类的电影计数
     * @param categoryId 分类ID
     * @param movieCount 电影数量
     * @return 更新的记录数
     */
    int updateMovieCount(@Param("categoryId") Integer categoryId, @Param("movieCount") int movieCount);

    /**
     * 获取最近添加的分类
     * @param limit 返回数量限制
     * @return 最近添加的分类列表
     */
    List<Category> selectRecentCategories(@Param("limit") int limit);

    /**
     * 按字母顺序查询分类
     * @param orderBy 排序方式（"ASC" 或 "DESC"）
     * @param limit 返回数量限制
     * @return 分类列表
     */
    List<Category> selectOrderByAlphabetical(@Param("orderBy") String orderBy, @Param("limit") int limit);

    /**
     * 搜索分类（支持名称和描述）
     * @param keyword 搜索关键词
     * @param limit 返回数量限制
     * @return 匹配的分类列表
     */
    List<Category> searchCategories(@Param("keyword") String keyword, @Param("limit") int limit);

    /**
     * 获取没有电影的分类
     * @param limit 返回数量限制
     * @return 没有电影的分类列表
     */
    List<Category> selectCategoriesWithoutMovies(@Param("limit") int limit);

    /**
     * 合并分类（将源分类的电影转移到目标分类）
     * @param sourceCategoryId 源分类ID
     * @param targetCategoryId 目标分类ID
     * @return 更新的记录数
     */
    int mergeCategories(@Param("sourceCategoryId") Integer sourceCategoryId,
                        @Param("targetCategoryId") Integer targetCategoryId);
}
