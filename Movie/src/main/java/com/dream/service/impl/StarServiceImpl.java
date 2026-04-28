package com.dream.service.impl;

import com.dream.common.E3Result;
import com.dream.mapper.AlstabMapper;
import com.dream.mapper.ReviewMapper;
import com.dream.po.Alstab;
import com.dream.po.AlstabExample;
import com.dream.po.Review;
import com.dream.service.StarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 电影评分服务实现类
 * <p>处理评分数据的持久化和AI训练数据同步</p>
 * 
 * @author whk

 */
@Service
public class StarServiceImpl implements StarService {
    
    @Autowired
    private ReviewMapper reviewDataMapper;
    
    @Autowired
    private AlstabMapper aiTrainingDataMapper;

    /**
     * 提交电影评分（含AI数据同步）
     * @param userRating 用户评分对象
     */
    @Override
    public void setStar(Review userRating) {
        Review existingRating = reviewDataMapper.selectByUseridandMovieid(
            userRating.getUserid(), 
            userRating.getMovieid()
        );
        
        if (existingRating != null) {
            reviewDataMapper.updateByUseridAndMovieid(userRating);
        } else {
            reviewDataMapper.insert(userRating);
        }

        syncToAlstabTable(
            userRating.getUserid(), 
            userRating.getMovieid(), 
            userRating.getStar()
        );
    }

    /**
     * 同步评分数据到 ALS 训练表
     * @param uid 用户ID
     * @param mid 电影ID
     * @param ratingScore 评分值
     */
    private void syncToAlstabTable(Integer uid, Integer mid, Double ratingScore) {
        try {
            AlstabExample existingCheck = new AlstabExample();
            existingCheck.createCriteria()
                .andUseridEqualTo(uid)
                .andMovieidEqualTo(mid);
            
            List<Alstab> existingRecords = aiTrainingDataMapper.selectByExample(existingCheck);
            
            if (existingRecords != null && !existingRecords.isEmpty()) {
                Alstab updateRecord = new Alstab();
                updateRecord.setPredictedScore(ratingScore);
                aiTrainingDataMapper.updateByExampleSelective(updateRecord, existingCheck);
            } else {
                Alstab newAiRecord = new Alstab();
                newAiRecord.setUserId(uid);
                newAiRecord.setMovieId(mid);
                newAiRecord.setPredictedScore(ratingScore);
                aiTrainingDataMapper.insert(newAiRecord);
            }
        } catch (Exception syncException) {
            System.err.println("⚠️ AI训练数据同步失败: " + syncException.getMessage());
        }
    }

    /**
     * 查询用户指定电影的评分
     * @param userId 用户ID
     * @param movieId 电影ID
     * @return 评分详情
     */
    @Override
    public E3Result SortReviewByUseridandMovieid(Integer userId, Integer movieId) {
        Review foundReview = reviewDataMapper.selectByUseridandMovieid(userId, movieId);
        return E3Result.ok(foundReview);
    }

    // ==================== 新增方法实现 ====================

    @Override
    public Double getAverageRating(Integer movieId) {
        if (movieId == null) return 0.0;
        return reviewDataMapper.getAverageRatingByMovieId(movieId);
    }

    @Override
    public int getRatingCount(Integer movieId) {
        if (movieId == null) return 0;
        return reviewDataMapper.countByMovieId(movieId);
    }

    @Override
    public Map<String, Object> getRatingDistribution(Integer movieId) {
        Map<String, Object> result = new HashMap<>();
        if (movieId == null) return result;
        
        List<Map<String, Object>> distribution = reviewDataMapper.getRatingDistribution(movieId);
        result.put("distribution", distribution);
        result.put("total", getRatingCount(movieId));
        return result;
    }

    @Override
    public List<Review> getUserRatingHistory(Integer userId) {
        if (userId == null) return new ArrayList<>();
        return reviewDataMapper.selectByUserId(userId);
    }

    @Override
    public int getUserRatedMovieCount(Integer userId) {
        if (userId == null) return 0;
        return reviewDataMapper.countByUserId(userId);
    }

    @Override
    public E3Result deleteRating(Integer userId, Integer movieId) {
        if (userId == null || movieId == null) {
            return E3Result.build(400, "参数不能为空");
        }
        
        int result = reviewDataMapper.deleteByUseridAndMovieid(userId, movieId);
        if (result > 0) {
            return E3Result.ok("删除评分成功");
        }
        return E3Result.build(400, "删除评分失败");
    }

    @Override
    public E3Result updateRatingContent(Integer userId, Integer movieId, String newContent) {
        if (userId == null || movieId == null) {
            return E3Result.build(400, "参数不能为空");
        }
        
        Review review = reviewDataMapper.selectByUseridandMovieid(userId, movieId);
        if (review == null) {
            return E3Result.build(404, "评分记录不存在");
        }
        
        review.setContent(newContent);
        reviewDataMapper.updateByUseridAndMovieid(review);
        return E3Result.ok("更新评论内容成功");
    }

    @Override
    public E3Result updateRatingStar(Integer userId, Integer movieId, Double newStar) {
        if (userId == null || movieId == null || newStar == null) {
            return E3Result.build(400, "参数不能为空");
        }
        
        if (newStar < 0 || newStar > 5) {
            return E3Result.build(400, "评分必须在0-5之间");
        }
        
        Review review = reviewDataMapper.selectByUseridandMovieid(userId, movieId);
        if (review == null) {
            return E3Result.build(404, "评分记录不存在");
        }
        
        review.setStar(newStar);
        reviewDataMapper.updateByUseridAndMovieid(review);
        
        syncToAlstabTable(userId, movieId, newStar);
        
        return E3Result.ok("更新评分成功");
    }

    @Override
    public boolean hasUserRated(Integer userId, Integer movieId) {
        if (userId == null || movieId == null) return false;
        Review review = reviewDataMapper.selectByUseridandMovieid(userId, movieId);
        return review != null;
    }

    @Override
    public List<Review> getHighRatings(Integer movieId, int limit) {
        if (movieId == null || limit <= 0) return new ArrayList<>();
        return reviewDataMapper.selectHighRatings(movieId, limit);
    }

    @Override
    public List<Review> getLowRatings(Integer movieId, int limit) {
        if (movieId == null || limit <= 0) return new ArrayList<>();
        return reviewDataMapper.selectLowRatings(movieId, limit);
    }

    @Override
    public List<Review> getLatestReviews(Integer movieId, int limit) {
        if (movieId == null || limit <= 0) return new ArrayList<>();
        return reviewDataMapper.selectLatestReviews(movieId, limit);
    }

    @Override
    public List<Review> getPopularReviews(Integer movieId, int limit) {
        if (movieId == null || limit <= 0) return new ArrayList<>();
        return reviewDataMapper.selectPopularReviews(movieId, limit);
    }

    @Override
    public Map<Integer, Double> batchGetAverageRatings(List<Integer> movieIds) {
        Map<Integer, Double> result = new HashMap<>();
        if (movieIds == null || movieIds.isEmpty()) return result;
        
        for (Integer movieId : movieIds) {
            result.put(movieId, getAverageRating(movieId));
        }
        return result;
    }

    @Override
    public Map<String, Object> getUserRatingStatistics(Integer userId) {
        Map<String, Object> result = new HashMap<>();
        if (userId == null) return result;
        
        int totalCount = getUserRatedMovieCount(userId);
        List<Review> history = getUserRatingHistory(userId);
        
        double avgRating = 0.0;
        if (!history.isEmpty()) {
            avgRating = history.stream()
                .filter(r -> r.getStar() != null)
                .mapToDouble(Review::getStar)
                .average()
                .orElse(0.0);
        }
        
        result.put("totalCount", totalCount);
        result.put("averageRating", avgRating);
        result.put("history", history);
        return result;
    }

    @Override
    public Map<String, Object> getMovieRatingReport(Integer movieId) {
        Map<String, Object> result = new HashMap<>();
        if (movieId == null) return result;
        
        result.put("averageRating", getAverageRating(movieId));
        result.put("totalCount", getRatingCount(movieId));
        result.put("distribution", getRatingDistribution(movieId));
        result.put("highRatings", getHighRatings(movieId, 5).size());
        result.put("lowRatings", getLowRatings(movieId, 5).size());
        return result;
    }

    @Override
    public E3Result likeReview(Integer reviewId) {
        if (reviewId == null) {
            return E3Result.build(400, "评论ID不能为空");
        }
        
        int result = reviewDataMapper.incrementLikeCount(reviewId);
        if (result > 0) {
            return E3Result.ok("点赞成功");
        }
        return E3Result.build(400, "点赞失败");
    }

    @Override
    public E3Result unlikeReview(Integer reviewId) {
        if (reviewId == null) {
            return E3Result.build(400, "评论ID不能为空");
        }
        
        int result = reviewDataMapper.decrementLikeCount(reviewId);
        if (result >= 0) {
            return E3Result.ok("取消点赞成功");
        }
        return E3Result.build(400, "取消点赞失败");
    }

    @Override
    public int getReviewLikeCount(Integer reviewId) {
        if (reviewId == null) return 0;
        return reviewDataMapper.getLikeCount(reviewId);
    }

    @Override
    public List<Review> getReviewsWithPagination(Integer movieId, int page, int pageSize) {
        if (movieId == null || page < 1 || pageSize <= 0) return new ArrayList<>();
        return reviewDataMapper.selectReviewsWithPagination(movieId, page, pageSize);
    }

    @Override
    public List<Review> searchReviews(Integer movieId, String keyword) {
        if (movieId == null || keyword == null || keyword.trim().isEmpty()) {
            return new ArrayList<>();
        }
        return reviewDataMapper.searchReviews(movieId, keyword.trim());
    }

    @Override
    public List<Review> getQualityReviews(Integer movieId, int limit) {
        if (movieId == null || limit <= 0) return new ArrayList<>();
        return reviewDataMapper.selectQualityReviews(movieId, limit);
    }

    @Override
    public E3Result batchDeleteRatings(Integer userId, List<Integer> movieIds) {
        if (userId == null || movieIds == null || movieIds.isEmpty()) {
            return E3Result.build(400, "参数不能为空");
        }
        
        int count = 0;
        for (Integer movieId : movieIds) {
            int result = reviewDataMapper.deleteByUseridAndMovieid(userId, movieId);
            if (result > 0) {
                count++;
            }
        }
        
        return E3Result.ok("成功删除 " + count + " 条评分记录");
    }
}