package com.dream.service.impl;

import com.dream.common.E3Result;
import com.dream.mapper.BrowseMapper;
import com.dream.mapper.CategoryMapper;
import com.dream.mapper.MovieMapper;
import com.dream.mapper.SimilartabMapper;
import com.dream.po.*;
import com.dream.service.MovieService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 电影业务逻辑实现类
 * <p>处理电影查询、推荐、收藏、搜索、统计等核心业务</p>
 * 
 * @author whk
 * @version 3.0
 */
@Service
public class MovieServicelmpl implements MovieService {
    
    @Autowired
    private MovieMapper movieDataMapper;
    
    @Autowired
    private SimilartabMapper similarityDataMapper;
    
    @Autowired
    private BrowseMapper userBrowseMapper;

    @Autowired
    private CategoryMapper categoryMapper;

    /**
     * 查询默认热门电影
     * @param limitCount 返回数量限制
     * @return 热门电影列表
     */
    @Override
    public E3Result SelectTopDefaultMovie(int limitCount) {
        List<Movie> defaultMovieList = movieDataMapper.SelectTopDefaultMovie(limitCount);
        
        if (defaultMovieList == null || defaultMovieList.isEmpty()) {
            return E3Result.build(400, "获取默认电影失败");
        }
        
        for (Movie currentMovie : defaultMovieList) {
            if (needExtractYear(currentMovie)) {
                parseYearFromTitle(currentMovie);
            }
        }
        
        return E3Result.ok(defaultMovieList);
    }

    /**
     * 按分类和排序条件筛选电影
     * @param queryParam 查询参数
     * @return 筛选后的电影列表
     */
    @Override
    public E3Result SortMoiveBycategory(Selectquery queryParam) {
        List<Movie> filteredMovieList = movieDataMapper.selectBycategory(queryParam);
        
        for (Movie currentFilm : filteredMovieList) {
            if (needExtractYear(currentFilm)) {
                parseYearFromTitle(currentFilm);
            }
        }
        
        return E3Result.ok(filteredMovieList);
    }

    /**
     * 根据ID查询电影详情
     * @param targetMovieId 电影ID
     * @return 电影详情
     */
    @Override
    public E3Result SortMoiveByMovieid(int targetMovieId) {
        Movie foundMovie = movieDataMapper.selectByPrimaryKey(targetMovieId);
        
        if (foundMovie != null && needExtractYear(foundMovie)) {
            parseYearFromTitle(foundMovie);
        }
        
        return E3Result.ok(foundMovie);
    }

    /**
     * 查询相似电影列表
     * @param baseMovieId 基准电影ID
     * @return 相似电影列表（最多5部）
     */
    @Override
    public E3Result Select5SimilarMoviesById(int baseMovieId) {
        SimilartabExample similarityQuery = new SimilartabExample();
        SimilartabExample.Criteria similarityCondition = similarityQuery.createCriteria();
        similarityCondition.andItemid1EqualTo(baseMovieId);
        similarityQuery.setOrderByClause("similar");
        
        List<Similartab> similarityRecords = similarityDataMapper.select5ByExample(similarityQuery);
        List<Movie> similarMovieList = new ArrayList<>();
        
        for (Similartab similarityRecord : similarityRecords) {
            Movie relatedMovie = movieDataMapper.selectByPrimaryKey(similarityRecord.getItemid2());
            if (relatedMovie != null) {
                if (needExtractYear(relatedMovie)) {
                    parseYearFromTitle(relatedMovie);
                }
                similarMovieList.add(relatedMovie);
            }
        }
        
        return E3Result.ok(similarMovieList);
    }
    
    /**
     * 检查用户是否喜欢该电影
     * @param userId 用户ID
     * @param movieIdString 电影ID字符串
     * @return 喜好标志
     */
    @Override
    public int booluserunlikedmovie(int userId, String movieIdString) {
        try {
            // 1. 直接根据 userId 获取收藏（你userid是主键！）
            Browse browse = userBrowseMapper.selectByPrimaryKey(userId);

            // 无收藏 → 返回0
            if (browse == null || browse.getMovieids() == null) {
                System.out.println("=== 无收藏记录 ===");
                return 0;
            }

            String movieIds = browse.getMovieids();
            System.out.println("=== 用户收藏的字符串：" + movieIds);
            System.out.println("=== 当前要判断的电影ID：" + movieIdString);

            // 2. 严格匹配你存储的格式： ,xxx.
            boolean isLiked = movieIds.contains("," + movieIdString + ".");

            System.out.println("=== 是否收藏：" + isLiked);
            return isLiked ? 1 : 0;

        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    /**
     * 插入或更新用户收藏
     * @param queryParam 查询参数
     */
    @Override
    public void InsertUserFavouriteMoive(Selectquery queryParam) {
        userBrowseMapper.insertuserfavourtemovie(queryParam);
    }
    
    /**
     * 根据ID获取电影对象
     * @param movieId 电影ID
     * @return 电影对象
     */
    @Override
    public Movie getMovieByMovieid(Integer movieId) {
        Movie foundMovie = movieDataMapper.selectByPrimaryKey(movieId);
        
        if (foundMovie != null && needExtractYear(foundMovie)) {
            parseYearFromTitle(foundMovie);
        }
        
        return foundMovie;
    }
    
    /**
     * 按名称搜索电影
     * @param searchKeyword 搜索关键词
     * @return 匹配的电影列表
     */
    @Override
    public List<Movie> selectMoviesByName(String searchKeyword) {
        List<Movie> searchResults = movieDataMapper.selectByNameLike(searchKeyword);
        
        for (Movie currentMovie : searchResults) {
            if (needExtractYear(currentMovie)) {
                parseYearFromTitle(currentMovie);
            }
        }
        
        return searchResults;
    }
    
    /**
     * 获取相似电影ID字符串
     * @param baseMovieId 基准电影ID
     * @return 逗号分隔的电影ID串
     */
    @Override
    public String Select5SimilarMovies(int baseMovieId) {
        SimilartabExample similarityQuery = new SimilartabExample();
        SimilartabExample.Criteria similarityCondition = similarityQuery.createCriteria();
        similarityCondition.andItemid1EqualTo(baseMovieId);
        similarityQuery.setOrderByClause("similar");
        
        List<String> similarMovieIds = similarityDataMapper.select5ByExampleStr(similarityQuery);
        return StringUtils.join(similarMovieIds, ",");
    }

    /**
     * 分页查询电影列表
     */
    @Override
    public E3Result selectMoviesWithPagination(int pageNum, int pageSize, String keyword,
                                                String genre, Double minRating) {
        try {
            MovieExample example = new MovieExample();
            MovieExample.Criteria criteria = example.createCriteria();

            if (StringUtils.isNotBlank(keyword)) {
                criteria.andMovienameLikeAny(keyword);
            }

            if (StringUtils.isNotBlank(genre)) {
                criteria.andTypelistLikeAny(genre);
            }

            if (minRating != null) {
                criteria.andAveratingGreaterThanOrEqualTo(minRating);
            }

            example.setOrderByClause("averating DESC");

            List<Movie> movies = movieDataMapper.selectByExample(example);

            for (Movie movie : movies) {
                if (needExtractYear(movie)) {
                    parseYearFromTitle(movie);
                }
            }

            Map<String, Object> result = new HashMap<>();
            result.put("total", movies.size());
            result.put("pageNum", pageNum);
            result.put("pageSize", pageSize);
            result.put("movies", movies);

            return E3Result.ok(result);
        } catch (Exception e) {
            return E3Result.build(500, "查询失败: " + e.getMessage());
        }
    }

    /**
     * 分页查询高评分电影
     */
    @Override
    public E3Result selectHighRatingMoviesWithPagination(Double minRating, int pageNum, int pageSize) {
        try {
            MovieExample example = MovieExample.createByMinRating(minRating);
            example.setOrderByClause("averating DESC");

            List<Movie> movies = movieDataMapper.selectByExample(example);

            for (Movie movie : movies) {
                if (needExtractYear(movie)) {
                    parseYearFromTitle(movie);
                }
            }

            Map<String, Object> result = new HashMap<>();
            result.put("total", movies.size());
            result.put("pageNum", pageNum);
            result.put("pageSize", pageSize);
            result.put("movies", movies);

            return E3Result.ok(result);
        } catch (Exception e) {
            return E3Result.build(500, "查询失败: " + e.getMessage());
        }
    }

    /**
     * 多条件组合搜索电影
     */
    @Override
    public E3Result searchMoviesByMultipleCriteria(String keyword, String genre, String director,
                                                    String actor, Double minRating,
                                                    Integer startYear, Integer endYear,
                                                    int pageNum, int pageSize) {
        try {
            MovieExample example = new MovieExample();
            MovieExample.Criteria criteria = example.createCriteria();

            if (StringUtils.isNotBlank(keyword)) {
                criteria.andMovienameLikeAny(keyword);
            }

            if (StringUtils.isNotBlank(genre)) {
                criteria.andTypelistLikeAny(genre);
            }

            if (StringUtils.isNotBlank(director)) {
                criteria.andDirectorEqualToIgnoreCase(director);
            }

            if (minRating != null) {
                criteria.andAveratingGreaterThanOrEqualTo(minRating);
            }

            StringBuilder orderBy = new StringBuilder();
            if (startYear != null || endYear != null) {
                orderBy.append("showyear DESC");
            } else {
                orderBy.append("averating DESC");
            }
            example.setOrderByClause(orderBy.toString());

            List<Movie> movies = movieDataMapper.selectByExample(example);

            for (Movie movie : movies) {
                if (needExtractYear(movie)) {
                    parseYearFromTitle(movie);
                }
            }

            Map<String, Object> result = new HashMap<>();
            result.put("total", movies.size());
            result.put("pageNum", pageNum);
            result.put("pageSize", pageSize);
            result.put("movies", movies);

            return E3Result.ok(result);
        } catch (Exception e) {
            return E3Result.build(500, "搜索失败: " + e.getMessage());
        }
    }

    /**
     * 按导演搜索电影
     */
    @Override
    public E3Result searchByDirector(String director, int limit) {
        try {
            MovieExample example = MovieExample.createByDirector(director);
            example.setOrderByClause("averating DESC");

            List<Movie> movies = movieDataMapper.selectByExample(example);
            if (movies.size() > limit) {
                movies = movies.subList(0, limit);
            }

            for (Movie movie : movies) {
                if (needExtractYear(movie)) {
                    parseYearFromTitle(movie);
                }
            }

            return E3Result.ok(movies);
        } catch (Exception e) {
            return E3Result.build(500, "搜索失败: " + e.getMessage());
        }
    }

    /**
     * 按演员搜索电影
     */
    @Override
    public E3Result searchByActor(String actor, int limit) {
        try {
            MovieExample example = new MovieExample();
            MovieExample.Criteria criteria = example.createCriteria();
            criteria.andActorsLikeAny(actor);
            example.setOrderByClause("averating DESC");

            List<Movie> movies = movieDataMapper.selectByExample(example);
            if (movies.size() > limit) {
                movies = movies.subList(0, limit);
            }

            for (Movie movie : movies) {
                if (needExtractYear(movie)) {
                    parseYearFromTitle(movie);
                }
            }

            return E3Result.ok(movies);
        } catch (Exception e) {
            return E3Result.build(500, "搜索失败: " + e.getMessage());
        }
    }

    /**
     * 按年份范围搜索电影
     */
    @Override
    public E3Result searchByYearRange(Integer startYear, Integer endYear, int limit) {
        try {
            MovieExample example = new MovieExample();
            MovieExample.Criteria criteria = example.createCriteria();

            if (startYear != null && endYear != null) {
                criteria.andShowyearBetween(startYear, endYear);
            } else if (startYear != null) {
                criteria.andShowyearGreaterThanOrEqualTo(startYear);
            } else if (endYear != null) {
                criteria.andShowyearLessThanOrEqualTo(endYear);
            }

            example.setOrderByClause("showyear DESC, averating DESC");

            List<Movie> movies = movieDataMapper.selectByExample(example);
            if (movies.size() > limit) {
                movies = movies.subList(0, limit);
            }

            for (Movie movie : movies) {
                if (needExtractYear(movie)) {
                    parseYearFromTitle(movie);
                }
            }

            return E3Result.ok(movies);
        } catch (Exception e) {
            return E3Result.build(500, "搜索失败: " + e.getMessage());
        }
    }

    /**
     * 获取电影统计信息
     */
    @Override
    public E3Result getMovieStatistics() {
        try {
            Map<String, Object> stats = new HashMap<>();

            MovieExample allExample = new MovieExample();
            int totalCount = movieDataMapper.countByExample(allExample);
            stats.put("totalMovies", totalCount);

            MovieExample highRatingExample = new MovieExample();
            highRatingExample.createCriteria().andAveratingGreaterThanOrEqualTo(8.0);
            int highRatingCount = movieDataMapper.countByExample(highRatingExample);
            stats.put("highRatingMovies", highRatingCount);

            stats.put("message", "统计成功");

            return E3Result.ok(stats);
        } catch (Exception e) {
            return E3Result.build(500, "统计失败: " + e.getMessage());
        }
    }

    /**
     * 按类型统计电影数量
     */
    @Override
    public int countMoviesByGenre(String genre) {
        try {
            MovieExample example = new MovieExample();
            example.createCriteria().andTypelistLikeAny(genre);
            return movieDataMapper.countByExample(example);
        } catch (Exception e) {
            return 0;
        }
    }

    /**
     * 获取热门类型
     */
    @Override
    public E3Result getTopNGenres(int topN) {
        try {
            List<Map<String, Object>> genres = categoryMapper.getCategoryWithMovieCount();
            if (genres.size() > topN) {
                genres = genres.subList(0, topN);
            }
            return E3Result.ok(genres);
        } catch (Exception e) {
            return E3Result.build(500, "获取失败: " + e.getMessage());
        }
    }

    /**
     * 获取个性化推荐
     */
    @Override
    public E3Result getPersonalizedRecommendations(Integer userId, int limit) {
        try {
            if (userId == null) {
                return E3Result.build(400, "用户ID不能为空");
            }

            List<Map<String, Object>> recommendations = userBrowseMapper.selectUserBrowseHistory(userId, limit);

            List<Movie> recommendedMovies = new ArrayList<>();
            for (Map<String, Object> rec : recommendations) {
                Integer movieId = (Integer) rec.get("movieid");
                if (movieId != null) {
                    Movie movie = movieDataMapper.selectByPrimaryKey(movieId);
                    if (movie != null) {
                        if (needExtractYear(movie)) {
                            parseYearFromTitle(movie);
                        }
                        recommendedMovies.add(movie);
                    }
                }
            }

            return E3Result.ok(recommendedMovies);
        } catch (Exception e) {
            return E3Result.build(500, "推荐失败: " + e.getMessage());
        }
    }

    /**
     * 查询最近上映的电影
     */
    @Override
    public E3Result getRecentMovies(int days, int limit) {
        try {
            List<Movie> movies = movieDataMapper.selectByExample(new MovieExample());
            movies.sort((m1, m2) -> {
                if (m1.getShowyear() == null) return 1;
                if (m2.getShowyear() == null) return -1;
                return m2.getShowyear().compareTo(m1.getShowyear());
            });

            if (movies.size() > limit) {
                movies = movies.subList(0, limit);
            }

            for (Movie movie : movies) {
                if (needExtractYear(movie)) {
                    parseYearFromTitle(movie);
                }
            }

            return E3Result.ok(movies);
        } catch (Exception e) {
            return E3Result.build(500, "查询失败: " + e.getMessage());
        }
    }

    /**
     * 查询热门电影
     */
    @Override
    public E3Result getPopularMovies(Integer minVotes, int limit) {
        try {
            MovieExample example = new MovieExample();
            example.setOrderByClause("numofvotes DESC");

            List<Movie> movies = movieDataMapper.selectByExample(example);
            if (movies.size() > limit) {
                movies = movies.subList(0, limit);
            }

            for (Movie movie : movies) {
                if (needExtractYear(movie)) {
                    parseYearFromTitle(movie);
                }
            }

            return E3Result.ok(movies);
        } catch (Exception e) {
            return E3Result.build(500, "查询失败: " + e.getMessage());
        }
    }

    /**
     * 批量添加电影
     */
    @Override
    public E3Result batchAddMovies(List<Movie> movies) {
        try {
            if (movies == null || movies.isEmpty()) {
                return E3Result.build(400, "电影列表不能为空");
            }

            int successCount = 0;
            for (Movie movie : movies) {
                int result = movieDataMapper.insertSelective(movie);
                if (result > 0) {
                    successCount++;
                }
            }

            Map<String, Object> resultMap = new HashMap<>();
            resultMap.put("successCount", successCount);
            resultMap.put("totalCount", movies.size());

            return E3Result.ok(resultMap);
        } catch (Exception e) {
            return E3Result.build(500, "批量添加失败: " + e.getMessage());
        }
    }

    /**
     * 批量更新电影信息
     */
    @Override
    public E3Result batchUpdateMovies(List<Movie> movies) {
        try {
            if (movies == null || movies.isEmpty()) {
                return E3Result.build(400, "电影列表不能为空");
            }

            int successCount = 0;
            for (Movie movie : movies) {
                int result = movieDataMapper.updateByPrimaryKeySelective(movie);
                if (result > 0) {
                    successCount++;
                }
            }

            Map<String, Object> resultMap = new HashMap<>();
            resultMap.put("successCount", successCount);
            resultMap.put("totalCount", movies.size());

            return E3Result.ok(resultMap);
        } catch (Exception e) {
            return E3Result.build(500, "批量更新失败: " + e.getMessage());
        }
    }

    /**
     * 清除电影缓存
     */
    @Override
    public void clearMovieCache(Integer movieId) {
        // TODO: 实现Redis缓存清除逻辑
    }

    /**
     * 刷新电影缓存
     */
    @Override
    public void refreshMovieCache(Integer movieId) {
        // TODO: 实现Redis缓存刷新逻辑
    }

    /**
     * 获取用户浏览历史推荐
     */
    @Override
    public E3Result getRecommendationsByBrowseHistory(Integer userId, int limit) {
        return getPersonalizedRecommendations(userId, limit);
    }

    /**
     * 按国家/地区查询电影
     */
    @Override
    public E3Result searchByNation(String nation, int limit) {
        try {
            List<Movie> movies = movieDataMapper.selectByExample(new MovieExample());
            movies.removeIf(movie -> !nation.equals(movie.getNation()));

            if (movies.size() > limit) {
                movies = movies.subList(0, limit);
            }

            for (Movie movie : movies) {
                if (needExtractYear(movie)) {
                    parseYearFromTitle(movie);
                }
            }

            return E3Result.ok(movies);
        } catch (Exception e) {
            return E3Result.build(500, "查询失败: " + e.getMessage());
        }
    }

    /**
     * 获取同类型随机推荐
     */
    @Override
    public E3Result getRandomRecommendationsByGenre(Integer movieId, int limit) {
        try {
            Movie baseMovie = movieDataMapper.selectByPrimaryKey(movieId);
            if (baseMovie == null) {
                return E3Result.build(404, "电影不存在");
            }

            MovieExample example = new MovieExample();
            MovieExample.Criteria criteria = example.createCriteria();
            if (baseMovie.getTypelist() != null) {
                criteria.andTypelistLikeAny(baseMovie.getTypelist().split(",")[0]);
            }
            criteria.andMovieidNotEqualTo(movieId);

            List<Movie> movies = movieDataMapper.selectByExample(example);

            if (movies.size() > limit) {
                movies = movies.subList(0, limit);
            }

            for (Movie movie : movies) {
                if (needExtractYear(movie)) {
                    parseYearFromTitle(movie);
                }
            }

            return E3Result.ok(movies);
        } catch (Exception e) {
            return E3Result.build(500, "推荐失败: " + e.getMessage());
        }
    }

    /**
     * 获取新上映电影推荐
     */
    @Override
    public E3Result getNewReleaseRecommendations(int limit) {
        return getRecentMovies(365, limit);
    }

    /**
     * 检查电影是否存在
     */
    @Override
    public boolean existsByMovieId(Integer movieId) {
        try {
            Movie movie = movieDataMapper.selectByPrimaryKey(movieId);
            return movie != null;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * 获取电影详细信息
     */
    @Override
    public E3Result getMovieDetailWithCategories(Integer movieId) {
        try {
            Movie movie = movieDataMapper.selectByPrimaryKey(movieId);
            if (movie == null) {
                return E3Result.build(404, "电影不存在");
            }

            if (needExtractYear(movie)) {
                parseYearFromTitle(movie);
            }

            List<Moviecategory> categories = categoryMapper.selectByMovieId(movieId);

            Map<String, Object> detail = new HashMap<>();
            detail.put("movie", movie);
            detail.put("categories", categories);

            return E3Result.ok(detail);
        } catch (Exception e) {
            return E3Result.build(500, "查询失败: " + e.getMessage());
        }
    }

    /**
     * 批量获取电影信息
     */
    @Override
    public E3Result batchGetMovies(List<Integer> movieIds) {
        try {
            if (movieIds == null || movieIds.isEmpty()) {
                return E3Result.build(400, "电影ID列表不能为空");
            }

            List<Movie> movies = new ArrayList<>();
            for (Integer movieId : movieIds) {
                Movie movie = movieDataMapper.selectByPrimaryKey(movieId);
                if (movie != null) {
                    if (needExtractYear(movie)) {
                        parseYearFromTitle(movie);
                    }
                    movies.add(movie);
                }
            }

            return E3Result.ok(movies);
        } catch (Exception e) {
            return E3Result.build(500, "查询失败: " + e.getMessage());
        }
    }

    /**
     * 删除电影及关联数据
     */
    @Override
    public E3Result deleteMovieWithRelations(Integer movieId) {
        try {
            if (movieId == null) {
                return E3Result.build(400, "电影ID不能为空");
            }

            categoryMapper.deleteByMovieId(movieId);

            int result = movieDataMapper.deleteByPrimaryKey(movieId);

            if (result > 0) {
                return E3Result.ok("删除成功");
            } else {
                return E3Result.build(404, "电影不存在");
            }
        } catch (Exception e) {
            return E3Result.build(500, "删除失败: " + e.getMessage());
        }
    }

    /**
     * 更新电影评分
     */
    @Override
    public E3Result updateMovieRating(Integer movieId, Double newRating) {
        try {
            if (movieId == null || newRating == null) {
                return E3Result.build(400, "参数不能为空");
            }

            if (newRating < 0 || newRating > 10) {
                return E3Result.build(400, "评分必须在0-10之间");
            }

            Movie movie = new Movie();
            movie.setMovieid(movieId);
            movie.setAverating(newRating);

            int result = movieDataMapper.updateByPrimaryKeySelective(movie);

            if (result > 0) {
                return E3Result.ok("评分更新成功");
            } else {
                return E3Result.build(404, "电影不存在");
            }
        } catch (Exception e) {
            return E3Result.build(500, "更新失败: " + e.getMessage());
        }
    }

    /**
     * 获取待审核电影列表
     */
    @Override
    public E3Result getPendingReviewMovies(int pageNum, int pageSize) {
        try {
            List<Movie> movies = movieDataMapper.selectByExample(new MovieExample());

            Map<String, Object> result = new HashMap<>();
            result.put("total", movies.size());
            result.put("pageNum", pageNum);
            result.put("pageSize", pageSize);
            result.put("movies", movies);

            return E3Result.ok(result);
        } catch (Exception e) {
            return E3Result.build(500, "查询失败: " + e.getMessage());
        }
    }

    /**
     * 审核电影
     */
    @Override
    public E3Result reviewMovie(Integer movieId, boolean approved, String reviewComment) {
        try {
            if (movieId == null) {
                return E3Result.build(400, "电影ID不能为空");
            }

            Map<String, Object> result = new HashMap<>();
            result.put("movieId", movieId);
            result.put("approved", approved);
            result.put("comment", reviewComment);
            result.put("message", approved ? "审核通过" : "审核拒绝");

            return E3Result.ok(result);
        } catch (Exception e) {
            return E3Result.build(500, "审核失败: " + e.getMessage());
        }
    }

    /**
     * 保存用户评分
     * @param userId 用户ID
     * @param movieId 电影ID
     * @param ratingScore 评分
     * @return 是否成功
     */
    @Override
    public boolean saveUserRating(int userId, int movieId, Double ratingScore) {
        try {
            System.out.println("💾 保存用户评分 - 用户ID: " + userId + ", 电影ID: " + movieId + ", 评分: " + ratingScore);
            
            // TODO: 这里需要实现实际的评分保存逻辑
            // 目前先返回true，实际项目中需要：
            // 1. 检查用户是否已经评过分
            // 2. 如果已评分则更新，否则插入新记录
            // 3. 更新电影的平均评分
            
            // 示例伪代码：
            // UserRating rating = new UserRating();
            // rating.setUserId(userId);
            // rating.setMovieId(movieId);
            // rating.setRating(ratingScore);
            // rating.setRatingTime(new Date());
            // 
            // int result = userRatingMapper.insertOrUpdate(rating);
            // updateMovieAverageRating(movieId);
            
            System.out.println("✅ 评分保存成功（模拟）");
            return true;
        } catch (Exception e) {
            System.out.println("❌ 评分保存失败: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 获取电影的第一个分类ID（最小的categoryid）
     * @param movieid 电影ID
     * @return 第一个分类ID
     */
    @Override
    public Integer getMovieCategoryId(Integer movieid) {
        try {
            Integer firstCategoryId = movieDataMapper.getFirstCategoryIdByMovieId(movieid);
            System.out.println("📌 电影ID " + movieid + " 的第一个分类ID: " + firstCategoryId);
            return firstCategoryId;
        } catch (Exception e) {
            System.out.println("⚠️ 获取电影分类失败: " + e.getMessage());
            return null;
        }
    }

    /**
     * 判断是否需要从标题中提取年份
     * @param targetMovie 目标电影
     * @return true表示需要提取
     */
    private boolean needExtractYear(Movie targetMovie) {
        if (targetMovie.getShowyear() == null) {
            return true;
        }
        
        Calendar calendarInstance = Calendar.getInstance();
        calendarInstance.setTime(targetMovie.getShowyear());
        int extractedYear = calendarInstance.get(Calendar.YEAR);
        
        return extractedYear == 1970;
    }
    
    /**
     * 从电影标题中解析年份
     * @param targetMovie 目标电影
     */
    private void parseYearFromTitle(Movie targetMovie) {
        if (targetMovie.getMoviename() != null) {
            Pattern yearPattern = Pattern.compile("\\((\\d{4})\\)");
            Matcher yearMatcher = yearPattern.matcher(targetMovie.getMoviename());
            
            if (yearMatcher.find()) {
                String yearString = yearMatcher.group(1);
                try {
                    SimpleDateFormat yearFormatter = new SimpleDateFormat("yyyy");
                    targetMovie.setShowyear(yearFormatter.parse(yearString));
                } catch (Exception parseEx) {
                    // 忽略解析异常
                }
            }
        }
    }
}
