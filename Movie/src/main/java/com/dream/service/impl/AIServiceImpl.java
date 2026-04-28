package com.dream.service.impl;

import com.dream.mapper.BrowseMapper;
import com.dream.mapper.MovieMapper;
import com.dream.po.Browse;
import com.dream.po.BrowseExample;
import com.dream.po.Movie;
import com.dream.po.MovieExample;
import com.dream.service.AIService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;
import java.util.stream.Collectors;

/**
 * AI智能推荐服务实现类
 * <p>对接Python AI推荐服务，提供热门推荐、过滤推荐、多样性增强及时间衰减推荐</p>
 *
 * @author whk
 * @version 4.0
 */
@Service
public class AIServiceImpl implements AIService {

    @Autowired
    private RestTemplate httpRestClient;

    @Autowired
    private MovieMapper movieDataAccess;

    @Autowired
    private BrowseMapper browseDataAccess;

    /** AI推荐服务地址 */
    private static final String AI_RECOMMENDATION_ENDPOINT = "http://localhost:8000/recommend/";

    /** 默认推荐数量 */
    private static final Integer DEFAULT_RECOMMEND_LIMIT = 10;

    /** 时间衰减半衰期（天） */
    private static final Double TIME_DECAY_HALF_LIFE = 7.0;

    @Override
    public List<Movie> getRecommendationsByUserId(Integer targetUserId) {
        return getRecommendationsByUserId(targetUserId, "cosine");
    }

    @Override
    public List<Movie> getRecommendationsByUserId(Integer targetUserId, String model) {
        try {
            String requestUrl = AI_RECOMMENDATION_ENDPOINT + targetUserId + "?model=" + model;
            ResponseEntity<Map> aiResponse = httpRestClient.getForEntity(requestUrl, Map.class);
            Map<String, Object> responseBody = aiResponse.getBody();

            if (responseBody != null && responseBody.containsKey("recommended_movies")) {
                @SuppressWarnings("unchecked")
                List<Integer> recommendedMovieIds = (List<Integer>) responseBody.get("recommended_movies");

                List<Movie> recommendedMovies = new ArrayList<>();
                for (Integer movieIdentifier : recommendedMovieIds) {
                    Movie retrievedMovie = movieDataAccess.selectByPrimaryKey(movieIdentifier);
                    if (retrievedMovie != null) {
                        recommendedMovies.add(retrievedMovie);
                    }
                }
                return recommendedMovies;
            }
        } catch (Exception networkException) {
            System.out.println("⚠️ AI推荐服务异常: " + networkException.getMessage());
        }
        return Collections.emptyList();
    }

    @Override
    public List<Movie> getPopularRecommendations(Integer targetUserId, Integer limit) {
        if (limit == null || limit <= 0) {
            limit = DEFAULT_RECOMMEND_LIMIT;
        }
        try {
            // 修复：使用 selectByExample 替代不存在的 selectAllMovies
            List<Movie> allMovies = movieDataAccess.selectByExample(new MovieExample());
            if (allMovies == null || allMovies.isEmpty()) {
                return Collections.emptyList();
            }

            return allMovies.stream()
                    .filter(movie -> movie.getNumrating() != null && movie.getNumrating() > 0)
                    .filter(movie -> movie.getAverating() != null && movie.getAverating() > 0)
                    .sorted((m1, m2) -> {
                        double score1 = calculatePopularityScore(m1);
                        double score2 = calculatePopularityScore(m2);
                        return Double.compare(score2, score1);
                    })
                    .limit(limit)
                    .collect(Collectors.toList());
        } catch (Exception dataException) {
            System.out.println("⚠️ 热门推荐获取失败: " + dataException.getMessage());
            return Collections.emptyList();
        }
    }

    private double calculatePopularityScore(Movie movie) {
        double ratingWeight = 0.6;
        double countWeight = 0.4;
        double normalizedRating = movie.getAverating() / 10.0;
        double normalizedCount = Math.log10(movie.getNumrating() + 1) / 10.0;
        return (normalizedRating * ratingWeight) + (normalizedCount * countWeight);
    }

    @Override
    public List<Movie> getFilteredRecommendations(Integer targetUserId, Boolean excludeRated) {
        if (excludeRated == null || !excludeRated) {
            return getRecommendationsByUserId(targetUserId);
        }
        try {
            List<Integer> ratedMovieIds = getRatedMovieIds(targetUserId);
            List<Movie> recommendations = getRecommendationsByUserId(targetUserId);

            if (recommendations == null || recommendations.isEmpty()) {
                return Collections.emptyList();
            }

            return recommendations.stream()
                    .filter(movie -> !ratedMovieIds.contains(movie.getMovieid()))
                    .collect(Collectors.toList());
        } catch (Exception filterException) {
            System.out.println("⚠️ 推荐过滤异常: " + filterException.getMessage());
            return Collections.emptyList();
        }
    }

    private List<Integer> getRatedMovieIds(Integer userId) {
        BrowseExample browseQuery = new BrowseExample();
        browseQuery.createCriteria().andUseridEqualTo(userId);
        List<Browse> userBrowses = browseDataAccess.selectByExample(browseQuery);

        if (userBrowses == null || userBrowses.isEmpty()) {
            return Collections.emptyList();
        }

        return userBrowses.stream()
                // 核心修复：getmovieids() → getMovieids()（和实体类方法名一致）
                .map(Browse::getMovieids)
                .filter(ids -> ids != null && !ids.isEmpty())
                .flatMap(ids -> Arrays.stream(ids.split(",")))
                // 修复：使用 Lambda 避免方法引用静态上下文问题
                .map(id -> id.trim())
                .filter(id -> !id.isEmpty())
                .map(Integer::parseInt)
                .distinct()
                .collect(Collectors.toList());
    }

    @Override
    public List<Movie> enhanceRecommendationDiversity(List<Movie> recommendations, Double diversityWeight) {
        if (recommendations == null || recommendations.isEmpty() || diversityWeight == null || diversityWeight <= 0.0) {
            return recommendations == null ? Collections.emptyList() : recommendations;
        }
        diversityWeight = Math.min(diversityWeight, 1.0);

        Map<String, List<Movie>> genreGroups = new HashMap<>();
        for (Movie movie : recommendations) {
            String genre = movie.getTypelist() != null ? movie.getTypelist() : "其他";
            genreGroups.computeIfAbsent(genre, k -> new ArrayList<>()).add(movie);
        }

        List<Movie> diversifiedRecommendations = new ArrayList<>();
        List<String> genres = new ArrayList<>(genreGroups.keySet());
        Collections.sort(genres);

        int maxPerGenre = Math.max(1, (int) Math.ceil(recommendations.size() * (1.0 - diversityWeight * 0.5) / genres.size()));

        for (String genre : genres) {
            List<Movie> genreMovies = genreGroups.get(genre);
            int takeCount = Math.min(maxPerGenre, genreMovies.size());
            diversifiedRecommendations.addAll(genreMovies.subList(0, takeCount));
        }
        return diversifiedRecommendations;
    }

    @Override
    public List<Movie> getTimeDecayRecommendations(Integer targetUserId, Integer daysBack) {
        if (daysBack == null || daysBack <= 0) {
            daysBack = 30;
        }
        try {
            BrowseExample timeQuery = new BrowseExample();
            timeQuery.createCriteria().andUseridEqualTo(targetUserId);
            List<Browse> recentBrowses = browseDataAccess.selectByExample(timeQuery);

            if (recentBrowses == null || recentBrowses.isEmpty()) {
                return getRecommendationsByUserId(targetUserId);
            }

            // 修复：泛型键类型改为 String
            Map<String, Double> genreWeights = new HashMap<>();
            for (Browse browse : recentBrowses) {
                // 核心修复：getmovieids() → getMovieids()
                String movieIds = browse.getMovieids();
                if (movieIds == null || movieIds.isEmpty()) continue;

                String[] ids = movieIds.split(",");
                double timeWeight = calculateTimeWeight(browse.getBrowsetime());

                for (String id : ids) {
                    try {
                        Integer movieId = Integer.parseInt(id.trim());
                        Movie movie = movieDataAccess.selectByPrimaryKey(movieId);
                        if (movie != null && movie.getTypelist() != null) {
                            String[] genres = movie.getTypelist().split(",");
                            for (String genre : genres) {
                                genreWeights.merge(genre.trim(), timeWeight, Double::sum);
                            }
                        }
                    } catch (NumberFormatException parseException) {
                        continue;
                    }
                }
            }

            List<Movie> timeDecayRecommendations = getRecommendationsByUserId(targetUserId);
            if (timeDecayRecommendations == null || timeDecayRecommendations.isEmpty()) {
                return Collections.emptyList();
            }

            return timeDecayRecommendations.stream()
                    .sorted((m1, m2) -> {
                        double score1 = calculateGenreAffinityScore(m1, genreWeights);
                        double score2 = calculateGenreAffinityScore(m2, genreWeights);
                        return Double.compare(score2, score1);
                    })
                    .collect(Collectors.toList());
        } catch (Exception timeException) {
            System.out.println("⚠️ 时间衰减推荐异常: " + timeException.getMessage());
            return getRecommendationsByUserId(targetUserId);
        }
    }

    private double calculateTimeWeight(Date browseTime) {
        if (browseTime == null) return 0.5;
        long currentTime = System.currentTimeMillis();
        long browseTimeMillis = browseTime.getTime();
        long daysSinceBrowse = (currentTime - browseTimeMillis) / (1000 * 60 * 60 * 24);
        return Math.exp(-daysSinceBrowse / TIME_DECAY_HALF_LIFE);
    }

    private double calculateGenreAffinityScore(Movie movie, Map<String, Double> genreWeights) {
        if (movie.getTypelist() == null || movie.getTypelist().isEmpty()) return 0.0;
        String[] genres = movie.getTypelist().split(",");
        double totalScore = 0.0;
        for (String genre : genres) {
            totalScore += genreWeights.getOrDefault(genre.trim(), 0.0);
        }
        return totalScore / genres.length;
    }
}