package com.dream.mapper;

import com.dream.po.Movie;
import com.dream.po.MovieExample;
import com.dream.po.Selectquery;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 电影数据访问接口
 * <p>提供电影表的 CRUD 操作、分类查询、热门推荐等功能</p>
 *
 * @author whk
 * @version 3.0
 */
public interface MovieMapper {

    /**
     * 根据动态条件统计电影数量
     * @param example 查询条件对象
     * @return 符合条件的电影总数
     */
    int countByExample(MovieExample example);

    /**
     * 根据动态条件删除电影记录
     * @param example 查询条件对象
     * @return 删除的记录数
     */
    int deleteByExample(MovieExample example);

    /**
     * 根据主键ID删除电影
     * @param movieid 电影ID
     * @return 删除的记录数
     */
    int deleteByPrimaryKey(Integer movieid);

    /**
     * 插入电影记录（全字段）
     * @param newMovie 电影对象
     * @return 影响的行数
     */
    int insert(Movie newMovie);

    /**
     * 插入电影记录（选择性字段）
     * @param newMovie 电影对象，null字段不插入
     * @return 影响的行数
     */
    int insertSelective(Movie newMovie);

    /**
     * 批量插入电影记录
     * @param movies 电影列表
     * @return 影响的行数
     */
    int batchInsert(@Param("movies") List<Movie> movies);

    /**
     * 根据动态条件查询电影列表
     * @param example 查询条件对象
     * @return 电影列表
     */
    List<Movie> selectByExample(MovieExample example);

    /**
     * 按分类和排序条件查询电影
     * @param queryParam 查询参数对象（包含分类ID、排序方式、限制数量）
     * @return 电影列表
     */
    List<Movie> selectBycategory(Selectquery queryParam);

    /**
     * 根据主键ID查询单个电影详情
     * @param movieid 电影ID
     * @return 电影对象
     */
    Movie selectByPrimaryKey(Integer movieid);

    /**
     * 根据条件选择性更新电影信息
     * @param updatedMovie 包含新值的电影对象
     * @param example 查询条件对象
     * @return 更新的记录数
     */
    int updateByExampleSelective(@Param("record") Movie updatedMovie, @Param("example") MovieExample example);

    /**
     * 根据条件全量更新电影信息
     * @param updatedMovie 包含新值的电影对象
     * @param example 查询条件对象
     * @return 更新的记录数
     */
    int updateByExample(@Param("record") Movie updatedMovie, @Param("example") MovieExample example);

    /**
     * 根据主键选择性更新电影信息
     * @param updatedMovie 包含新值的电影对象
     * @return 更新的记录数
     */
    int updateByPrimaryKeySelective(Movie updatedMovie);

    /**
     * 根据主键全量更新电影信息
     * @param updatedMovie 包含新值的电影对象
     * @return 更新的记录数
     */
    int updateByPrimaryKey(Movie updatedMovie);

    /**
     * 批量更新电影信息
     * @param movies 电影列表
     * @return 影响的行数
     */
    int batchUpdate(@Param("movies") List<Movie> movies);

    /**
     * 批量删除电影记录
     * @param movieIds 电影ID列表
     * @return 删除的记录数
     */
    int batchDelete(@Param("movieIds") List<Integer> movieIds);

    /**
     * 查询默认热门电影（TOP N）
     * @param maxCount 返回的最大数量
     * @return 热门电影列表
     */
    List<Movie> SelectTopDefaultMovie(int maxCount);

    /**
     * 模糊搜索电影名称
     * @param movieNameKeyword 电影名称关键词
     * @return 匹配的电影列表
     */
    List<Movie> selectByNameLike(String movieNameKeyword);

    /**
     * 分页查询电影列表（基于 Example）
     * @param example 查询条件对象
     * @param pageNum 页码（从1开始）
     * @param pageSize 每页大小
     * @return 电影列表
     */
    List<Movie> selectByExampleWithPagination(@Param("example") MovieExample example,
                                              @Param("pageNum") int pageNum,
                                              @Param("pageSize") int pageSize);

    /**
     * 分页查询高评分电影
     * @param minRating 最小评分
     * @param pageNum 页码（从1开始）
     * @param pageSize 每页大小
     * @return 电影列表
     */
    List<Movie> selectTopRatedMoviesWithPagination(@Param("minRating") Double minRating,
                                                   @Param("pageNum") int pageNum,
                                                   @Param("pageSize") int pageSize);

    /**
     * 按类型统计电影数量
     * @param genre 电影类型
     * @return 该类型的电影数量
     */
    int countByGenre(@Param("genre") String genre);

    /**
     * 按年份统计平均评分
     * @param year 年份
     * @return 该年份的平均评分
     */
    Double getAverageRatingByYear(@Param("year") Integer year);

    /**
     * 获取前N个热门类型
     * @param topN 返回的类型数量
     * @return 类型列表（包含类型和数量）
     */
    List<Map<String, Object>> getTopNGenres(@Param("topN") int topN);

    /**
     * 多条件组合搜索电影
     * @param keyword 关键词（可选）
     * @param genre 类型（可选）
     * @param director 导演（可选）
     * @param minRating 最小评分（可选）
     * @param startYear 起始年份（可选）
     * @param endYear 结束年份（可选）
     * @param pageNum 页码
     * @param pageSize 每页大小
     * @return 电影列表
     */
    List<Movie> searchByMultipleCriteria(@Param("keyword") String keyword,
                                         @Param("genre") String genre,
                                         @Param("director") String director,
                                         @Param("minRating") Double minRating,
                                         @Param("startYear") Integer startYear,
                                         @Param("endYear") Integer endYear,
                                         @Param("pageNum") int pageNum,
                                         @Param("pageSize") int pageSize);

    /**
     * 查询相似电影（基于类型、导演等）
     * @param movieId 基准电影ID
     * @param limit 返回数量限制
     * @return 相似电影列表
     */
    List<Movie> selectSimilarMovies(@Param("movieId") Integer movieId, @Param("limit") int limit);

    /**
     * 按评分人数查询热门电影
     * @param minVotes 最小投票数
     * @param limit 返回数量限制
     * @return 热门电影列表
     */
    List<Movie> selectPopularMovies(@Param("minVotes") Integer minVotes, @Param("limit") int limit);

    /**
     * 查询最近上映的电影
     * @param days 天数范围
     * @param limit 返回数量限制
     * @return 最近上映的电影列表
     */
    List<Movie> selectRecentMovies(@Param("days") int days, @Param("limit") int limit);

    /**
     * 统计指定导演的电影数量
     * @param director 导演姓名
     * @return 电影数量
     */
    int countByDirector(@Param("director") String director);

    /**
     * 查询指定演员参演的电影
     * @param actorName 演员姓名
     * @param limit 返回数量限制
     * @return 电影列表
     */
    List<Movie> selectByActor(@Param("actorName") String actorName, @Param("limit") int limit);

    /**
     * 获取所有电影类型（去重）
     * @return 类型列表
     */
    List<String> selectDistinctGenres();

    /**
     * 按国家/地区查询电影
     * @param nation 国家/地区
     * @param limit 返回数量限制
     * @return 电影列表
     */
    List<Movie> selectByNation(@Param("nation") String nation, @Param("limit") int limit);

    /**
     * 获取电影的第一个分类ID（最小的categoryid）
     * @param movieid 电影ID
     * @return 第一个分类ID
     */
    Integer getFirstCategoryIdByMovieId(Integer movieid);
}
