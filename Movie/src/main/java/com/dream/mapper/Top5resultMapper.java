package com.dream.mapper;

import com.dream.po.Top5result;
import com.dream.po.Top5resultExample;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * Top5 电影结果数据访问接口（增强版）
 * <p>提供热门电影排名的增删改查、按分类查询、批量更新等专用方法</p>
 * 
 * @author whk
 *
 * */
public interface Top5resultMapper {
    int countByExample(Top5resultExample example);

    int deleteByExample(Top5resultExample example);

    int insert(Top5result record);

    int insertSelective(Top5result record);

    List<Top5result> selectByExample(Top5resultExample example);

    int updateByExampleSelective(@Param("record") Top5result record, @Param("example") Top5resultExample example);

    int updateByExample(@Param("record") Top5result record, @Param("example") Top5resultExample example);
    
    /**
     * 根据主键查询（movieId）
     * @param movieId 电影ID
     * @return Top5结果记录
     */
    Top5result selectByPrimaryKey(@Param("movieId") Integer movieId);
    
    /**
     * 获取指定分类下的生效Top5结果（按权重降序）
     * @param category 分类标签
     * @param limit 限制数量
     * @return Top5结果列表
     */
    List<Top5result> selectActiveByCategory(@Param("category") String category, @Param("limit") Integer limit);
    
    /**
     * 获取全局生效的Top5结果（按权重和优先级综合排序）
     * @param limit 限制数量
     * @return Top5结果列表
     */
    List<Top5result> selectGlobalTop5(@Param("limit") Integer limit);
    
    /**
     * 批量插入或更新Top5结果
     * @param records 记录列表
     * @return 影响行数
     */
    int batchInsertOrUpdate(@Param("records") List<Top5result> records);
    
    /**
     * 更新指定电影的排名权重
     * @param movieId 电影ID
     * @param newWeight 新权重
     * @return 影响行数
     */
    int updateWeightByMovieId(@Param("movieId") Integer movieId, @Param("newWeight") Double newWeight);
    
    /**
     * 锁定指定电影的Top5记录（防止自动更新覆盖）
     * @param movieId 电影ID
     * @return 影响行数
     */
    int lockRecordByMovieId(@Param("movieId") Integer movieId);
    
    /**
     * 解锁指定电影的Top5记录
     * @param movieId 电影ID
     * @return 影响行数
     */
    int unlockRecordByMovieId(@Param("movieId") Integer movieId);
    
    /**
     * 清理已过期的Top5记录
     * @return 清理的记录数
     */
    int cleanExpiredRecords();
    
    /**
     * 获取指定分类的记录总数
     * @param category 分类标签
     * @return 记录数
     */
    int countByCategory(@Param("category") String category);
    
    /**
     * 更新记录的更新时间（标记为已刷新）
     * @param movieId 电影ID
     * @return 影响行数
     */
    int refreshUpdateTime(@Param("movieId") Integer movieId);
}
