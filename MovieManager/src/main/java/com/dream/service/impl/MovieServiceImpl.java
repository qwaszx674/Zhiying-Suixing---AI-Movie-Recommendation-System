package com.dream.service.impl;

import com.dream.common.E3Result;
import com.dream.common.Page;
import com.dream.mapper.*;
import com.dream.po.*;
import com.dream.service.MovieService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * ================================================
 * 电影业务逻辑实现类
 * ================================================
 * 功能：电影信息管理、分类关联处理的具体实现
 * 
 * @author whk
 * @version 3.0
 * ================================================
 */
@Service("movieBusinessService")
@Transactional
public class MovieServiceImpl implements MovieService{

    /** 电影数据访问接口 */
    @Autowired
    private MovieMapper movieDataMapper;
    
    /** 分类数据访问接口 */
    @Autowired
    private CategoryMapper categoryDataMapper;
    
    /** 电影分类关联数据访问接口 */
    @Autowired
    private MoviecategoryMapper movieCategoryRelationMapper;

    @Autowired
    private BrowseMapper userBrowseMapper;

    @Autowired
    private SimilartabMapper similarityDataMapper;

    @Override
    public E3Result SelectTopDefaultMovie(int maxCount) {
        try {
            List<Movie> movies = movieDataMapper.SelectTopDefaultMovie(maxCount);
            return E3Result.ok(movies);
        } catch (Exception e) {
            return E3Result.build(500, "查询失败: " + e.getMessage());
        }
    }

    @Override
    public E3Result SortMoiveBycategory(Selectquery queryParam) {
        try {
            List<Movie> movies = movieDataMapper.selectBycategory(queryParam);
            return E3Result.ok(movies);
        } catch (Exception e) {
            return E3Result.build(500, "查询失败: " + e.getMessage());
        }
    }

    @Override
    public E3Result SortMoiveByMovieid(int movieId) {
        try {
            Movie movie = movieDataMapper.selectByPrimaryKey(movieId);
            if (movie != null) {
                return E3Result.ok(movie);
            }
            return E3Result.build(404, "电影不存在");
        } catch (Exception e) {
            return E3Result.build(500, "查询失败: " + e.getMessage());
        }
    }

    @Override
    public E3Result Select5SimilarMoviesById(int baseMovieId) {
        try {
            SimilartabExample example = new SimilartabExample();
            example.createCriteria().andItemid1EqualTo(baseMovieId);
            example.setOrderByClause("similar DESC");
            
            List<Similartab> similarities = similarityDataMapper.select5ByExample(example);
            List<Movie> similarMovies = new ArrayList<>();
            
            for (Similartab sim : similarities) {
                Movie movie = movieDataMapper.selectByPrimaryKey(sim.getItemid2());
                if (movie != null) {
                    similarMovies.add(movie);
                }
            }
            
            return E3Result.ok(similarMovies);
        } catch (Exception e) {
            return E3Result.build(500, "查询失败: " + e.getMessage());
        }
    }

    @Override
    public int booluserunlikedmovie(int userId, String movieIdStr) {
        return userBrowseMapper.booluserunlikedmovie(userId, movieIdStr);
    }

    @Override
    public void InsertUserFavouriteMoive(Selectquery queryParam) {
        userBrowseMapper.insertuserfavourtemovie(queryParam);
    }

    @Override
    public Movie getMovieByMovieid(Integer movieId) {
        return movieDataMapper.selectByPrimaryKey(movieId);
    }

    @Override
    public List<Movie> selectMoviesByName(String movieNameKeyword) {
        return movieDataMapper.selectByNameLike(movieNameKeyword);
    }

    @Override
    public String Select5SimilarMovies(int baseMovieId) {
        SimilartabExample example = new SimilartabExample();
        example.createCriteria().andItemid1EqualTo(baseMovieId);
        example.setOrderByClause("similar DESC");
        
        List<String> similarIds = similarityDataMapper.select5ByExampleStr(example);
        return StringUtils.join(similarIds, ",");
    }

    @Override
    public E3Result selectMoviesWithPagination(int pageNum, int pageSize, String keyword,
                                                String genre, Double minRating) {
        try {
            MovieExample example = new MovieExample();
            MovieExample.Criteria criteria = example.createCriteria();

            if (StringUtils.isNotBlank(keyword)) {
                criteria.andMovienameLike("%" + keyword + "%");
            }

            if (StringUtils.isNotBlank(genre)) {
                criteria.andTypelistLike("%" + genre + "%");
            }

            if (minRating != null) {
                criteria.andAveratingGreaterThanOrEqualTo(minRating);
            }

            example.setOrderByClause("averating DESC");

            List<Movie> movies = movieDataMapper.selectByExample(example);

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

    @Override
    public E3Result selectHighRatingMoviesWithPagination(Double minRating, int pageNum, int pageSize) {
        try {
            MovieExample example = new MovieExample();
            example.createCriteria().andAveratingGreaterThanOrEqualTo(minRating);
            example.setOrderByClause("averating DESC");

            List<Movie> movies = movieDataMapper.selectByExample(example);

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

    @Override
    public E3Result searchMoviesByMultipleCriteria(String keyword, String genre, String director,
                                                    String actor, Double minRating,
                                                    Integer startYear, Integer endYear,
                                                    int pageNum, int pageSize) {
        try {
            MovieExample example = new MovieExample();
            MovieExample.Criteria criteria = example.createCriteria();

            if (StringUtils.isNotBlank(keyword)) {
                criteria.andMovienameLike("%" + keyword + "%");
            }

            if (StringUtils.isNotBlank(genre)) {
                criteria.andTypelistLike("%" + genre + "%");
            }

            if (StringUtils.isNotBlank(director)) {
                criteria.andDirectorLike("%" + director + "%");
            }

            if (StringUtils.isNotBlank(actor)) {
                criteria.andLeadactorsLike("%" + actor + "%");
            }

            if (minRating != null) {
                criteria.andAveratingGreaterThanOrEqualTo(minRating);
            }

            example.setOrderByClause("averating DESC");

            List<Movie> movies = movieDataMapper.selectByExample(example);

            Map<String, Object> result = new HashMap<>();
            result.put("total", movies.size());
            result.put("movies", movies);

            return E3Result.ok(result);
        } catch (Exception e) {
            return E3Result.build(500, "搜索失败: " + e.getMessage());
        }
    }

    @Override
    public E3Result searchByDirector(String director, int limit) {
        try {
            MovieExample example = new MovieExample();
            example.createCriteria().andDirectorLike("%" + director + "%");
            example.setOrderByClause("averating DESC");

            List<Movie> movies = movieDataMapper.selectByExample(example);
            if (movies.size() > limit) {
                movies = movies.subList(0, limit);
            }

            return E3Result.ok(movies);
        } catch (Exception e) {
            return E3Result.build(500, "搜索失败: " + e.getMessage());
        }
    }

    @Override
    public E3Result searchByActor(String actor, int limit) {
        try {
            MovieExample example = new MovieExample();
            example.createCriteria().andLeadactorsLike("%" + actor + "%");
            example.setOrderByClause("averating DESC");

            List<Movie> movies = movieDataMapper.selectByExample(example);
            if (movies.size() > limit) {
                movies = movies.subList(0, limit);
            }

            return E3Result.ok(movies);
        } catch (Exception e) {
            return E3Result.build(500, "搜索失败: " + e.getMessage());
        }
    }

    @Override
    public E3Result searchByYearRange(Integer startYear, Integer endYear, int limit) {
        try {
            List<Movie> movies = movieDataMapper.selectByExample(new MovieExample());
            
            if (startYear != null || endYear != null) {
                movies.removeIf(movie -> {
                    if (movie.getShowyear() == null) return true;
                    
                    java.util.Calendar cal = java.util.Calendar.getInstance();
                    cal.setTime(movie.getShowyear());
                    int movieYear = cal.get(java.util.Calendar.YEAR);
                    
                    if (startYear != null && movieYear < startYear) return true;
                    if (endYear != null && movieYear > endYear) return true;
                    
                    return false;
                });
            }

            if (movies.size() > limit) {
                movies = movies.subList(0, limit);
            }

            return E3Result.ok(movies);
        } catch (Exception e) {
            return E3Result.build(500, "搜索失败: " + e.getMessage());
        }
    }

    @Override
    public E3Result getMovieStatistics() {
        try {
            Map<String, Object> stats = new HashMap<>();
            
            int totalCount = movieDataMapper.countByExample(new MovieExample());
            stats.put("totalMovies", totalCount);

            MovieExample highRatingExample = new MovieExample();
            highRatingExample.createCriteria().andAveratingGreaterThanOrEqualTo(8.0);
            int highRatingCount = movieDataMapper.countByExample(highRatingExample);
            stats.put("highRatingMovies", highRatingCount);

            return E3Result.ok(stats);
        } catch (Exception e) {
            return E3Result.build(500, "统计失败: " + e.getMessage());
        }
    }

    @Override
    public int countMoviesByGenre(String genre) {
        try {
            MovieExample example = new MovieExample();
            example.createCriteria().andTypelistLike("%" + genre + "%");
            return movieDataMapper.countByExample(example);
        } catch (Exception e) {
            return 0;
        }
    }

    @Override
    public E3Result getTopNGenres(int topN) {
        try {
            List<Map<String, Object>> genres = categoryDataMapper.getCategoryWithMovieCount();
            if (genres.size() > topN) {
                genres = genres.subList(0, topN);
            }
            return E3Result.ok(genres);
        } catch (Exception e) {
            return E3Result.build(500, "获取失败: " + e.getMessage());
        }
    }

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
                        recommendedMovies.add(movie);
                    }
                }
            }

            return E3Result.ok(recommendedMovies);
        } catch (Exception e) {
            return E3Result.build(500, "推荐失败: " + e.getMessage());
        }
    }

    @Override
    public E3Result getRecentMovies(int days, int limit) {
        try {
            List<Movie> movies = movieDataMapper.selectByExample(new MovieExample());
            if (movies.size() > limit) {
                movies = movies.subList(0, limit);
            }
            return E3Result.ok(movies);
        } catch (Exception e) {
            return E3Result.build(500, "查询失败: " + e.getMessage());
        }
    }

    @Override
    public E3Result getPopularMovies(Integer minVotes, int limit) {
        try {
            MovieExample example = new MovieExample();
            example.setOrderByClause("numofvotes DESC");

            List<Movie> movies = movieDataMapper.selectByExample(example);
            if (movies.size() > limit) {
                movies = movies.subList(0, limit);
            }

            return E3Result.ok(movies);
        } catch (Exception e) {
            return E3Result.build(500, "查询失败: " + e.getMessage());
        }
    }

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

            Map<String, Object> result = new HashMap<>();
            result.put("successCount", successCount);
            result.put("totalCount", movies.size());

            return E3Result.ok(result);
        } catch (Exception e) {
            return E3Result.build(500, "批量添加失败: " + e.getMessage());
        }
    }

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

            Map<String, Object> result = new HashMap<>();
            result.put("successCount", successCount);
            result.put("totalCount", movies.size());

            return E3Result.ok(result);
        } catch (Exception e) {
            return E3Result.build(500, "批量更新失败: " + e.getMessage());
        }
    }

    @Override
    public void clearMovieCache(Integer movieId) {
        // TODO: 实现Redis缓存清除逻辑
    }

    @Override
    public void refreshMovieCache(Integer movieId) {
        // TODO: 实现Redis缓存刷新逻辑
    }

    @Override
    public E3Result getRecommendationsByBrowseHistory(Integer userId, int limit) {
        return getPersonalizedRecommendations(userId, limit);
    }

    @Override
    public E3Result searchByNation(String nation, int limit) {
        try {
            MovieExample example = new MovieExample();
            example.createCriteria().andNationEqualTo(nation);

            List<Movie> movies = movieDataMapper.selectByExample(example);
            if (movies.size() > limit) {
                movies = movies.subList(0, limit);
            }

            return E3Result.ok(movies);
        } catch (Exception e) {
            return E3Result.build(500, "查询失败: " + e.getMessage());
        }
    }

    @Override
    public E3Result getRandomRecommendationsByGenre(Integer movieId, int limit) {
        try {
            Movie baseMovie = movieDataMapper.selectByPrimaryKey(movieId);
            if (baseMovie == null) {
                return E3Result.build(404, "电影不存在");
            }

            MovieExample example = new MovieExample();
            if (baseMovie.getTypelist() != null) {
                example.createCriteria().andTypelistLike("%" + baseMovie.getTypelist().split(",")[0] + "%");
            }

            List<Movie> movies = movieDataMapper.selectByExample(example);
            if (movies.size() > limit) {
                movies = movies.subList(0, limit);
            }

            return E3Result.ok(movies);
        } catch (Exception e) {
            return E3Result.build(500, "推荐失败: " + e.getMessage());
        }
    }

    @Override
    public E3Result getNewReleaseRecommendations(int limit) {
        return getRecentMovies(365, limit);
    }

    @Override
    public boolean existsByMovieId(Integer movieId) {
        try {
            Movie movie = movieDataMapper.selectByPrimaryKey(movieId);
            return movie != null;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public E3Result getMovieDetailWithCategories(Integer movieId) {
        try {
            Movie movie = movieDataMapper.selectByPrimaryKey(movieId);
            if (movie == null) {
                return E3Result.build(404, "电影不存在");
            }

            List<Moviecategory> categories = movieCategoryRelationMapper.selectByMovieId(movieId);

            Map<String, Object> detail = new HashMap<>();
            detail.put("movie", movie);
            detail.put("categories", categories);

            return E3Result.ok(detail);
        } catch (Exception e) {
            return E3Result.build(500, "查询失败: " + e.getMessage());
        }
    }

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
                    movies.add(movie);
                }
            }

            return E3Result.ok(movies);
        } catch (Exception e) {
            return E3Result.build(500, "查询失败: " + e.getMessage());
        }
    }

    @Override
    public E3Result deleteMovieWithRelations(Integer movieId) {
        try {
            if (movieId == null) {
                return E3Result.build(400, "电影ID不能为空");
            }

            movieCategoryRelationMapper.deleteByMovieId(movieId);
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

    @Override
    public E3Result updateMovieRating(Integer movieId, Double newRating) {
        try {
            if (movieId == null || newRating == null) {
                return E3Result.build(400, "参数不能为空");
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
     * 分页查询电影列表
     * <p>支持按电影名、分类筛选，返回增强版电影对象</p>
     * 
     * @param searchQuery 查询条件对象
     * @return 分页结果对象
     */
    @Override
    public Page<NewMovie> getMoviePageList(Query searchQuery) {
        Page<NewMovie> pageResult = new Page<NewMovie>();
        pageResult.setSize(10);
        pageResult.setPage(1);
        pageResult.setTotal(0);
        pageResult.setRows(new ArrayList<>());
        
        if (null != searchQuery) {
            searchQuery.setSize(10);
            
            if (null != searchQuery.getPage()) {
                pageResult.setPage(searchQuery.getPage());
                searchQuery.setStartRow((searchQuery.getPage() - 1) * searchQuery.getSize());
            } else {
                searchQuery.setPage(1);
                searchQuery.setStartRow(0);
            }
            
            if (null != searchQuery.getMovieName() && !"".equals(searchQuery.getMovieName().trim())) {
                searchQuery.setMovieName(searchQuery.getMovieName().trim());
            }
            
            if (0 != (searchQuery.getCategoryId())) {
                searchQuery.setCategoryId(searchQuery.getCategoryId());
            }
            
            pageResult.setTotal(movieDataMapper.movieCount(searchQuery));
            
            List<NewMovie> enhancedMovieList = new ArrayList<>();
            List<Movie> basicMovieList = movieDataMapper.selectMovieListByQuery(searchQuery);
            
            for (Movie basicMovie : basicMovieList) {
                NewMovie enhancedMovie = queryMovieDetailById(basicMovie.getMovieid());
                enhancedMovieList.add(enhancedMovie);
            }
            
            pageResult.setRows(enhancedMovieList);
        }
        return pageResult;
    }

    /**
     * 删除电影及其分类关联
     * @param movieId 电影 ID
     */
    @Override
    public void removeMovieWithCategories(Integer movieId) {
        MoviecategoryExample relationQueryExample = new MoviecategoryExample();
        MoviecategoryExample.Criteria relationCriteria = relationQueryExample.createCriteria();
        relationCriteria.andMovieidEqualTo(movieId);
        movieCategoryRelationMapper.deleteByExample(relationQueryExample);
        
        movieDataMapper.deleteByPrimaryKey(movieId);
    }

    /**
     * 查询所有电影分类
     * @return 分类列表
     */
    @Override
    public List<Category> getAllCategories() {
        CategoryExample queryExample = new CategoryExample();
        List<Category> categoryList = categoryDataMapper.selectByExample(queryExample);
        return categoryList;
    }

    /**
     * 更新电影信息及分类关联
     * <p>先删除旧分类关联，再添加新分类关联</p>
     * 
     * @param movieObject 电影对象
     * @param categoryIds 分类 ID 数组
     */
    @Override
    public void modifyMovieWithCategories(Movie movieObject, String[] categoryIds) {
        movieDataMapper.updateByPrimaryKey(movieObject);
        
        int targetMovieId = movieObject.getMovieid();
        
        MoviecategoryExample deleteExample = new MoviecategoryExample();
        MoviecategoryExample.Criteria deleteCriteria = deleteExample.createCriteria();
        deleteCriteria.andMovieidEqualTo(targetMovieId);
        movieCategoryRelationMapper.deleteByExample(deleteExample);

        for (String singleCategoryId : categoryIds) {
            Moviecategory newRelation = new Moviecategory();
            int parsedCategoryId = Integer.parseInt(singleCategoryId);

            newRelation.setMovieid(targetMovieId);
            newRelation.setCategoryid(parsedCategoryId);
            movieCategoryRelationMapper.insert(newRelation);
        }
    }

    /**
     * 新增电影及分类关联
     * <p>支持多分类关联，包含数据校验</p>
     * 
     * @param movieObject 电影对象
     * @param categoryIds 分类 ID 数组
     */
    @Override
    public void createMovieWithCategories(Movie movieObject, String[] categoryIds) {
        if (movieObject == null || movieObject.getMoviename() == null || movieObject.getMoviename().trim().isEmpty()) {
            throw new IllegalArgumentException("电影名称不能为空");
        }
        
        movieDataMapper.insert(movieObject);

        int generatedMovieId = movieObject.getMovieid();
        
        if (categoryIds != null && categoryIds.length > 0) {
            for (String singleCategoryId : categoryIds) {
                if (singleCategoryId != null && !singleCategoryId.trim().isEmpty()) {
                    try {
                        Moviecategory newRelation = new Moviecategory();
                        int parsedCategoryId = Integer.parseInt(singleCategoryId.trim());
                        
                        newRelation.setMovieid(generatedMovieId);
                        newRelation.setCategoryid(parsedCategoryId);
                        movieCategoryRelationMapper.insert(newRelation);
                    } catch (NumberFormatException parseException) {
                        throw new IllegalArgumentException("无效的分类ID: " + singleCategoryId);
                    }
                }
            }
        }
    }

    /**
     * 根据电影 ID 查询详细信息（含分类）
     * <p>返回增强版电影对象，包含分类名称和 ID 数组</p>
     * 
     * @param movieId 电影 ID
     * @return 增强版电影对象
     */
    @Override
    public NewMovie queryMovieDetailById(Integer movieId) {
        NewMovie enhancedMovie = new NewMovie();
        
        Movie basicMovie = movieDataMapper.selectByPrimaryKey(movieId);
        if (basicMovie == null) {
            return null;
        }
        
        enhancedMovie.setMovieid(basicMovie.getMovieid());
        enhancedMovie.setMoviename(basicMovie.getMoviename());
        enhancedMovie.setShowyear(basicMovie.getShowyear());
        enhancedMovie.setDirector(basicMovie.getDirector());
        enhancedMovie.setLeadactors(basicMovie.getLeadactors());
        enhancedMovie.setPicture(basicMovie.getPicture());
        enhancedMovie.setAverating(basicMovie.getAverating());
        enhancedMovie.setNumrating(basicMovie.getNumrating());
        enhancedMovie.setDescription(basicMovie.getDescription());
        
        MoviecategoryExample relationExample = new MoviecategoryExample();
        MoviecategoryExample.Criteria relationCriteria = relationExample.createCriteria();
        relationCriteria.andMovieidEqualTo(movieId);
        List<Moviecategory> relationList = movieCategoryRelationMapper.selectByExample(relationExample);
        
        List<Integer> categoryIdList = new ArrayList();
        StringBuilder categoryNameBuilder = new StringBuilder(" ");
        
        for(Moviecategory relation : relationList){
            int currentCategoryId = relation.getCategoryid();
            categoryIdList.add(currentCategoryId);
            
            Category foundCategory = categoryDataMapper.selectByPrimaryKey(currentCategoryId);
            if (foundCategory != null) {
                categoryNameBuilder.append(foundCategory.getCategory()).append("/");
            }
        }
        
        Integer[] categoryIdArray = categoryIdList.toArray(new Integer[categoryIdList.size()]);
        enhancedMovie.setCategoryid(categoryIdArray);
        enhancedMovie.setCategoryname(categoryNameBuilder.toString());
        
        return enhancedMovie;
    }
}
