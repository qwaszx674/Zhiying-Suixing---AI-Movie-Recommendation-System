package com.dream.po;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 电影查询条件构建器
 * <p>用于动态生成movie表的SQL查询条件，支持多条件组合、排序和去重</p>
 * 
 * @author whk
 * @version 3.0
 * @see Movie
 */
public class MovieExample implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    public MovieExample() {
        oredCriteria = new ArrayList<Criteria>();
    }

    public void setOrderByClause(String orderByClause) {
        this.orderByClause = orderByClause;
    }

    public String getOrderByClause() {
        return orderByClause;
    }

    public void setDistinct(boolean distinct) {
        this.distinct = distinct;
    }

    public boolean isDistinct() {
        return distinct;
    }

    public List<Criteria> getOredCriteria() {
        return oredCriteria;
    }

    public void or(Criteria criteria) {
        if (criteria != null) {
            oredCriteria.add(criteria);
        }
    }

    public Criteria or() {
        Criteria criteria = createCriteriaInternal();
        oredCriteria.add(criteria);
        return criteria;
    }

    public Criteria createCriteria() {
        Criteria criteria = createCriteriaInternal();
        if (oredCriteria.size() == 0) {
            oredCriteria.add(criteria);
        }
        return criteria;
    }

    protected Criteria createCriteriaInternal() {
        Criteria criteria = new Criteria();
        return criteria;
    }

    public void clear() {
        oredCriteria.clear();
        orderByClause = null;
        distinct = false;
    }

    /**
     * 生成缓存键（用于Redis等缓存系统）
     * @return 唯一的缓存键字符串
     */
    public String generateCacheKey() {
        StringBuilder key = new StringBuilder("movie:query:");
        key.append("distinct:").append(distinct).append(":");
        if (orderByClause != null) {
            key.append("order:").append(orderByClause.replaceAll("\\s+", "_")).append(":");
        }
        key.append("criteria:").append(oredCriteria.size());
        return key.toString();
    }

    /**
     * 重写toString方法
     * @return 字符串表示
     */
    @Override
    public String toString() {
        return "MovieExample{" +
               "orderByClause='" + orderByClause + '\'' +
               ", distinct=" + distinct +
               ", criteriaCount=" + (oredCriteria != null ? oredCriteria.size() : 0) +
               '}';
    }

    /**
     * 根据电影ID查询（静态工厂方法）
     * @param movieId 电影ID
     * @return MovieExample
     */
    public static MovieExample createByMovieId(Integer movieId) {
        MovieExample example = new MovieExample();
        Criteria criteria = example.createCriteria();
        criteria.andMovieidEqualTo(movieId);
        return example;
    }

    /**
     * 模糊搜索电影名称（静态工厂方法）
     * @param keyword 关键词
     * @return MovieExample
     */
    public static MovieExample createByNameKeyword(String keyword) {
        MovieExample example = new MovieExample();
        Criteria criteria = example.createCriteria();
        criteria.andMovienameLikeAny(keyword);
        return example;
    }

    /**
     * 查询高评分电影（静态工厂方法）
     * @param minRating 最小评分
     * @return MovieExample
     */
    public static MovieExample createByMinRating(Double minRating) {
        MovieExample example = new MovieExample();
        Criteria criteria = example.createCriteria();
        criteria.andAveratingGreaterThanOrEqualTo(minRating);
        return example;
    }

    /**
     * 按类型查询电影（静态工厂方法）
     * @param genre 类型
     * @return MovieExample
     */
    public static MovieExample createByGenre(String genre) {
        MovieExample example = new MovieExample();
        Criteria criteria = example.createCriteria();
        criteria.andTypelistLikeAny(genre);
        return example;
    }

    /**
     * 按导演查询（静态工厂方法）
     * @param director 导演姓名
     * @return MovieExample
     */
    public static MovieExample createByDirector(String director) {
        MovieExample example = new MovieExample();
        Criteria criteria = example.createCriteria();
        criteria.andDirectorEqualTo(director);
        return example;
    }

    protected abstract static class GeneratedCriteria {
        protected List<Criterion> criteria;

        protected GeneratedCriteria() {
            super();
            criteria = new ArrayList<Criterion>();
        }

        public boolean isValid() {
            return criteria.size() > 0;
        }

        public List<Criterion> getAllCriteria() {
            return criteria;
        }

        public List<Criterion> getCriteria() {
            return criteria;
        }

        protected void addCriterion(String condition) {
            if (condition == null) {
                throw new RuntimeException("Value for condition cannot be null");
            }
            criteria.add(new Criterion(condition));
        }

        protected void addCriterion(String condition, Object value, String property) {
            if (value == null) {
                throw new RuntimeException("Value for " + property + " cannot be null");
            }
            criteria.add(new Criterion(condition, value));
        }

        protected void addCriterion(String condition, Object value1, Object value2, String property) {
            if (value1 == null || value2 == null) {
                throw new RuntimeException("Between values for " + property + " cannot be null");
            }
            criteria.add(new Criterion(condition, value1, value2));
        }

        // ==================== movieid 字段查询方法 ====================

        public Criteria andMovieidIsNull() {
            addCriterion("movieid is null");
            return (Criteria) this;
        }

        public Criteria andMovieidIsNotNull() {
            addCriterion("movieid is not null");
            return (Criteria) this;
        }

        public Criteria andMovieidEqualTo(Integer value) {
            addCriterion("movieid =", value, "movieid");
            return (Criteria) this;
        }

        public Criteria andMovieidNotEqualTo(Integer value) {
            addCriterion("movieid <>", value, "movieid");
            return (Criteria) this;
        }

        public Criteria andMovieidGreaterThan(Integer value) {
            addCriterion("movieid >", value, "movieid");
            return (Criteria) this;
        }

        public Criteria andMovieidGreaterThanOrEqualTo(Integer value) {
            addCriterion("movieid >=", value, "movieid");
            return (Criteria) this;
        }

        public Criteria andMovieidLessThan(Integer value) {
            addCriterion("movieid <", value, "movieid");
            return (Criteria) this;
        }

        public Criteria andMovieidLessThanOrEqualTo(Integer value) {
            addCriterion("movieid <=", value, "movieid");
            return (Criteria) this;
        }

        public Criteria andMovieidIn(List<Integer> values) {
            addCriterion("movieid in", values, "movieid");
            return (Criteria) this;
        }

        public Criteria andMovieidNotIn(List<Integer> values) {
            addCriterion("movieid not in", values, "movieid");
            return (Criteria) this;
        }

        public Criteria andMovieidBetween(Integer value1, Integer value2) {
            addCriterion("movieid between", value1, value2, "movieid");
            return (Criteria) this;
        }

        public Criteria andMovieidNotBetween(Integer value1, Integer value2) {
            addCriterion("movieid not between", value1, value2, "movieid");
            return (Criteria) this;
        }

        // ==================== moviename 字段查询方法 ====================

        public Criteria andMovienameIsNull() {
            addCriterion("moviename is null");
            return (Criteria) this;
        }

        public Criteria andMovienameIsNotNull() {
            addCriterion("moviename is not null");
            return (Criteria) this;
        }

        public Criteria andMovienameEqualTo(String value) {
            addCriterion("moviename =", value, "moviename");
            return (Criteria) this;
        }

        public Criteria andMovienameNotEqualTo(String value) {
            addCriterion("moviename <>", value, "moviename");
            return (Criteria) this;
        }

        public Criteria andMovienameGreaterThan(String value) {
            addCriterion("moviename >", value, "moviename");
            return (Criteria) this;
        }

        public Criteria andMovienameGreaterThanOrEqualTo(String value) {
            addCriterion("moviename >=", value, "moviename");
            return (Criteria) this;
        }

        public Criteria andMovienameLessThan(String value) {
            addCriterion("moviename <", value, "moviename");
            return (Criteria) this;
        }

        public Criteria andMovienameLessThanOrEqualTo(String value) {
            addCriterion("moviename <=", value, "moviename");
            return (Criteria) this;
        }

        public Criteria andMovienameLike(String value) {
            addCriterion("moviename like", value, "moviename");
            return (Criteria) this;
        }

        public Criteria andMovienameNotLike(String value) {
            addCriterion("moviename not like", value, "moviename");
            return (Criteria) this;
        }

        public Criteria andMovienameIn(List<String> values) {
            addCriterion("moviename in", values, "moviename");
            return (Criteria) this;
        }

        public Criteria andMovienameNotIn(List<String> values) {
            addCriterion("moviename not in", values, "moviename");
            return (Criteria) this;
        }

        public Criteria andMovienameBetween(String start, String end) {
            addCriterion("moviename between", start, end, "moviename");
            return (Criteria) this;
        }

        public Criteria andMovienameNotBetween(String start, String end) {
            addCriterion("moviename not between", start, end, "moviename");
            return (Criteria) this;
        }

        // ==================== showyear 字段查询方法 ====================

        public Criteria andShowyearIsNull() {
            addCriterion("showyear is null");
            return (Criteria) this;
        }

        public Criteria andShowyearIsNotNull() {
            addCriterion("showyear is not null");
            return (Criteria) this;
        }

        public Criteria andShowyearEqualTo(Date value) {
            addCriterion("showyear =", value, "showyear");
            return (Criteria) this;
        }

        public Criteria andShowyearNotEqualTo(Date value) {
            addCriterion("showyear <>", value, "showyear");
            return (Criteria) this;
        }

        public Criteria andShowyearGreaterThan(Date value) {
            addCriterion("showyear >", value, "showyear");
            return (Criteria) this;
        }

        public Criteria andShowyearGreaterThanOrEqualTo(Date value) {
            addCriterion("showyear >=", value, "showyear");
            return (Criteria) this;
        }

        public Criteria andShowyearLessThan(Date value) {
            addCriterion("showyear <", value, "showyear");
            return (Criteria) this;
        }

        public Criteria andShowyearLessThanOrEqualTo(Date value) {
            addCriterion("showyear <=", value, "showyear");
            return (Criteria) this;
        }

        public Criteria andShowyearIn(List<Date> values) {
            addCriterion("showyear in", values, "showyear");
            return (Criteria) this;
        }

        public Criteria andShowyearNotIn(List<Date> values) {
            addCriterion("showyear not in", values, "showyear");
            return (Criteria) this;
        }

        public Criteria andShowyearBetween(Date start, Date end) {
            addCriterion("showyear between", start, end, "showyear");
            return (Criteria) this;
        }

        public Criteria andShowyearNotBetween(Date start, Date end) {
            addCriterion("showyear not between", start, end, "showyear");
            return (Criteria) this;
        }

        // ==================== nation 字段查询方法 ====================

        public Criteria andNationIsNull() {
            addCriterion("nation is null");
            return (Criteria) this;
        }

        public Criteria andNationIsNotNull() {
            addCriterion("nation is not null");
            return (Criteria) this;
        }

        public Criteria andNationEqualTo(String value) {
            addCriterion("nation =", value, "nation");
            return (Criteria) this;
        }

        public Criteria andNationNotEqualTo(String value) {
            addCriterion("nation <>", value, "nation");
            return (Criteria) this;
        }

        public Criteria andNationGreaterThan(String value) {
            addCriterion("nation >", value, "nation");
            return (Criteria) this;
        }

        public Criteria andNationGreaterThanOrEqualTo(String value) {
            addCriterion("nation >=", value, "nation");
            return (Criteria) this;
        }

        public Criteria andNationLessThan(String value) {
            addCriterion("nation <", value, "nation");
            return (Criteria) this;
        }

        public Criteria andNationLessThanOrEqualTo(String value) {
            addCriterion("nation <=", value, "nation");
            return (Criteria) this;
        }

        public Criteria andNationLike(String value) {
            addCriterion("nation like", value, "nation");
            return (Criteria) this;
        }

        public Criteria andNationNotLike(String value) {
            addCriterion("nation not like", value, "nation");
            return (Criteria) this;
        }

        public Criteria andNationIn(List<String> values) {
            addCriterion("nation in", values, "nation");
            return (Criteria) this;
        }

        public Criteria andNationNotIn(List<String> values) {
            addCriterion("nation not in", values, "nation");
            return (Criteria) this;
        }

        public Criteria andNationBetween(String start, String end) {
            addCriterion("nation between", start, end, "nation");
            return (Criteria) this;
        }

        public Criteria andNationNotBetween(String start, String end) {
            addCriterion("nation not between", start, end, "nation");
            return (Criteria) this;
        }

        // ==================== director 字段查询方法 ====================

        public Criteria andDirectorIsNull() {
            addCriterion("director is null");
            return (Criteria) this;
        }

        public Criteria andDirectorIsNotNull() {
            addCriterion("director is not null");
            return (Criteria) this;
        }

        public Criteria andDirectorEqualTo(String value) {
            addCriterion("director =", value, "director");
            return (Criteria) this;
        }

        public Criteria andDirectorNotEqualTo(String value) {
            addCriterion("director <>", value, "director");
            return (Criteria) this;
        }

        public Criteria andDirectorGreaterThan(String value) {
            addCriterion("director >", value, "director");
            return (Criteria) this;
        }

        public Criteria andDirectorGreaterThanOrEqualTo(String value) {
            addCriterion("director >=", value, "director");
            return (Criteria) this;
        }

        public Criteria andDirectorLessThan(String value) {
            addCriterion("director <", value, "director");
            return (Criteria) this;
        }

        public Criteria andDirectorLessThanOrEqualTo(String value) {
            addCriterion("director <=", value, "director");
            return (Criteria) this;
        }

        public Criteria andDirectorLike(String value) {
            addCriterion("director like", value, "director");
            return (Criteria) this;
        }

        public Criteria andDirectorNotLike(String value) {
            addCriterion("director not like", value, "director");
            return (Criteria) this;
        }

        public Criteria andDirectorIn(List<String> values) {
            addCriterion("director in", values, "director");
            return (Criteria) this;
        }

        public Criteria andDirectorNotIn(List<String> values) {
            addCriterion("director not in", values, "director");
            return (Criteria) this;
        }

        public Criteria andDirectorBetween(String start, String end) {
            addCriterion("director between", start, end, "director");
            return (Criteria) this;
        }

        public Criteria andDirectorNotBetween(String start, String end) {
            addCriterion("director not between", start, end, "director");
            return (Criteria) this;
        }

        // ==================== leadactors 字段查询方法 ====================

        public Criteria andLeadactorsIsNull() {
            addCriterion("leadactors is null");
            return (Criteria) this;
        }

        public Criteria andLeadactorsIsNotNull() {
            addCriterion("leadactors is not null");
            return (Criteria) this;
        }

        public Criteria andLeadactorsEqualTo(String value) {
            addCriterion("leadactors =", value, "leadactors");
            return (Criteria) this;
        }

        public Criteria andLeadactorsNotEqualTo(String value) {
            addCriterion("leadactors <>", value, "leadactors");
            return (Criteria) this;
        }

        public Criteria andLeadactorsGreaterThan(String value) {
            addCriterion("leadactors >", value, "leadactors");
            return (Criteria) this;
        }

        public Criteria andLeadactorsGreaterThanOrEqualTo(String value) {
            addCriterion("leadactors >=", value, "leadactors");
            return (Criteria) this;
        }

        public Criteria andLeadactorsLessThan(String value) {
            addCriterion("leadactors <", value, "leadactors");
            return (Criteria) this;
        }

        public Criteria andLeadactorsLessThanOrEqualTo(String value) {
            addCriterion("leadactors <=", value, "leadactors");
            return (Criteria) this;
        }

        public Criteria andLeadactorsLike(String value) {
            addCriterion("leadactors like", value, "leadactors");
            return (Criteria) this;
        }

        public Criteria andLeadactorsNotLike(String value) {
            addCriterion("leadactors not like", value, "leadactors");
            return (Criteria) this;
        }

        public Criteria andLeadactorsIn(List<String> values) {
            addCriterion("leadactors in", values, "leadactors");
            return (Criteria) this;
        }

        public Criteria andLeadactorsNotIn(List<String> values) {
            addCriterion("leadactors not in", values, "leadactors");
            return (Criteria) this;
        }

        public Criteria andLeadactorsBetween(String start, String end) {
            addCriterion("leadactors between", start, end, "leadactors");
            return (Criteria) this;
        }

        public Criteria andLeadactorsNotBetween(String start, String end) {
            addCriterion("leadactors not between", start, end, "leadactors");
            return (Criteria) this;
        }

        // ==================== screenwriter 字段查询方法 ====================

        public Criteria andScreenwriterIsNull() {
            addCriterion("screenwriter is null");
            return (Criteria) this;
        }

        public Criteria andScreenwriterIsNotNull() {
            addCriterion("screenwriter is not null");
            return (Criteria) this;
        }

        public Criteria andScreenwriterEqualTo(String value) {
            addCriterion("screenwriter =", value, "screenwriter");
            return (Criteria) this;
        }

        public Criteria andScreenwriterNotEqualTo(String value) {
            addCriterion("screenwriter <>", value, "screenwriter");
            return (Criteria) this;
        }

        public Criteria andScreenwriterGreaterThan(String value) {
            addCriterion("screenwriter >", value, "screenwriter");
            return (Criteria) this;
        }

        public Criteria andScreenwriterGreaterThanOrEqualTo(String value) {
            addCriterion("screenwriter >=", value, "screenwriter");
            return (Criteria) this;
        }

        public Criteria andScreenwriterLessThan(String value) {
            addCriterion("screenwriter <", value, "screenwriter");
            return (Criteria) this;
        }

        public Criteria andScreenwriterLessThanOrEqualTo(String value) {
            addCriterion("screenwriter <=", value, "screenwriter");
            return (Criteria) this;
        }

        public Criteria andScreenwriterLike(String value) {
            addCriterion("screenwriter like", value, "screenwriter");
            return (Criteria) this;
        }

        public Criteria andScreenwriterNotLike(String value) {
            addCriterion("screenwriter not like", value, "screenwriter");
            return (Criteria) this;
        }

        public Criteria andScreenwriterIn(List<String> values) {
            addCriterion("screenwriter in", values, "screenwriter");
            return (Criteria) this;
        }

        public Criteria andScreenwriterNotIn(List<String> values) {
            addCriterion("screenwriter not in", values, "screenwriter");
            return (Criteria) this;
        }

        public Criteria andScreenwriterBetween(String start, String end) {
            addCriterion("screenwriter between", start, end, "screenwriter");
            return (Criteria) this;
        }

        public Criteria andScreenwriterNotBetween(String start, String end) {
            addCriterion("screenwriter not between", start, end, "screenwriter");
            return (Criteria) this;
        }

        // ==================== picture 字段查询方法 ====================

        public Criteria andPictureIsNull() {
            addCriterion("picture is null");
            return (Criteria) this;
        }

        public Criteria andPictureIsNotNull() {
            addCriterion("picture is not null");
            return (Criteria) this;
        }

        public Criteria andPictureEqualTo(String value) {
            addCriterion("picture =", value, "picture");
            return (Criteria) this;
        }

        public Criteria andPictureNotEqualTo(String value) {
            addCriterion("picture <>", value, "picture");
            return (Criteria) this;
        }

        public Criteria andPictureGreaterThan(String value) {
            addCriterion("picture >", value, "picture");
            return (Criteria) this;
        }

        public Criteria andPictureGreaterThanOrEqualTo(String value) {
            addCriterion("picture >=", value, "picture");
            return (Criteria) this;
        }

        public Criteria andPictureLessThan(String value) {
            addCriterion("picture <", value, "picture");
            return (Criteria) this;
        }

        public Criteria andPictureLessThanOrEqualTo(String value) {
            addCriterion("picture <=", value, "picture");
            return (Criteria) this;
        }

        public Criteria andPictureLike(String value) {
            addCriterion("picture like", value, "picture");
            return (Criteria) this;
        }

        public Criteria andPictureNotLike(String value) {
            addCriterion("picture not like", value, "picture");
            return (Criteria) this;
        }

        public Criteria andPictureIn(List<String> values) {
            addCriterion("picture in", values, "picture");
            return (Criteria) this;
        }

        public Criteria andPictureNotIn(List<String> values) {
            addCriterion("picture not in", values, "picture");
            return (Criteria) this;
        }

        public Criteria andPictureBetween(String start, String end) {
            addCriterion("picture between", start, end, "picture");
            return (Criteria) this;
        }

        public Criteria andPictureNotBetween(String start, String end) {
            addCriterion("picture not between", start, end, "picture");
            return (Criteria) this;
        }

        // ==================== averating 字段查询方法 ====================

        public Criteria andAveratingIsNull() {
            addCriterion("averating is null");
            return (Criteria) this;
        }

        public Criteria andAveratingIsNotNull() {
            addCriterion("averating is not null");
            return (Criteria) this;
        }

        public Criteria andAveratingEqualTo(Double value) {
            addCriterion("averating =", value, "averating");
            return (Criteria) this;
        }

        public Criteria andAveratingNotEqualTo(Double value) {
            addCriterion("averating <>", value, "averating");
            return (Criteria) this;
        }

        public Criteria andAveratingGreaterThan(Double value) {
            addCriterion("averating >", value, "averating");
            return (Criteria) this;
        }

        public Criteria andAveratingGreaterThanOrEqualTo(Double value) {
            if (value != null) {
                addCriterion("averating >=", value, "averating");
            }
            return (Criteria) this;
        }

        public Criteria andAveratingLessThan(Double value) {
            addCriterion("averating <", value, "averating");
            return (Criteria) this;
        }

        public Criteria andAveratingLessThanOrEqualTo(Double value) {
            addCriterion("averating <=", value, "averating");
            return (Criteria) this;
        }

        public Criteria andAveratingIn(List<Double> values) {
            addCriterion("averating in", values, "averating");
            return (Criteria) this;
        }

        public Criteria andAveratingNotIn(List<Double> values) {
            addCriterion("averating not in", values, "averating");
            return (Criteria) this;
        }

        public Criteria andAveratingBetween(Double start, Double end) {
            addCriterion("averating between", start, end, "averating");
            return (Criteria) this;
        }

        public Criteria andAveratingNotBetween(Double start, Double end) {
            addCriterion("averating not between", start, end, "averating");
            return (Criteria) this;
        }

        // ==================== numrating 字段查询方法 ====================

        public Criteria andNumratingIsNull() {
            addCriterion("numrating is null");
            return (Criteria) this;
        }

        public Criteria andNumratingIsNotNull() {
            addCriterion("numrating is not null");
            return (Criteria) this;
        }

        public Criteria andNumratingEqualTo(Integer value) {
            addCriterion("numrating =", value, "numrating");
            return (Criteria) this;
        }

        public Criteria andNumratingNotEqualTo(Integer value) {
            addCriterion("numrating <>", value, "numrating");
            return (Criteria) this;
        }

        public Criteria andNumratingGreaterThan(Integer value) {
            addCriterion("numrating >", value, "numrating");
            return (Criteria) this;
        }

        public Criteria andNumratingGreaterThanOrEqualTo(Integer value) {
            addCriterion("numrating >=", value, "numrating");
            return (Criteria) this;
        }

        public Criteria andNumratingLessThan(Integer value) {
            addCriterion("numrating <", value, "numrating");
            return (Criteria) this;
        }

        public Criteria andNumratingLessThanOrEqualTo(Integer value) {
            addCriterion("numrating <=", value, "numrating");
            return (Criteria) this;
        }

        public Criteria andNumratingIn(List<Integer> values) {
            addCriterion("numrating in", values, "numrating");
            return (Criteria) this;
        }

        public Criteria andNumratingNotIn(List<Integer> values) {
            addCriterion("numrating not in", values, "numrating");
            return (Criteria) this;
        }

        public Criteria andNumratingBetween(Integer start, Integer end) {
            addCriterion("numrating between", start, end, "numrating");
            return (Criteria) this;
        }

        public Criteria andNumratingNotBetween(Integer start, Integer end) {
            addCriterion("numrating not between", start, end, "numrating");
            return (Criteria) this;
        }

        // ==================== description 字段查询方法 ====================

        public Criteria andDescriptionIsNull() {
            addCriterion("description is null");
            return (Criteria) this;
        }

        public Criteria andDescriptionIsNotNull() {
            addCriterion("description is not null");
            return (Criteria) this;
        }

        public Criteria andDescriptionEqualTo(String value) {
            addCriterion("description =", value, "description");
            return (Criteria) this;
        }

        public Criteria andDescriptionNotEqualTo(String value) {
            addCriterion("description <>", value, "description");
            return (Criteria) this;
        }

        public Criteria andDescriptionGreaterThan(String value) {
            addCriterion("description >", value, "description");
            return (Criteria) this;
        }

        public Criteria andDescriptionGreaterThanOrEqualTo(String value) {
            addCriterion("description >=", value, "description");
            return (Criteria) this;
        }

        public Criteria andDescriptionLessThan(String value) {
            addCriterion("description <", value, "description");
            return (Criteria) this;
        }

        public Criteria andDescriptionLessThanOrEqualTo(String value) {
            addCriterion("description <=", value, "description");
            return (Criteria) this;
        }

        public Criteria andDescriptionLike(String value) {
            addCriterion("description like", value, "description");
            return (Criteria) this;
        }

        public Criteria andDescriptionNotLike(String value) {
            addCriterion("description not like", value, "description");
            return (Criteria) this;
        }

        public Criteria andDescriptionIn(List<String> values) {
            addCriterion("description in", values, "description");
            return (Criteria) this;
        }

        public Criteria andDescriptionNotIn(List<String> values) {
            addCriterion("description not in", values, "description");
            return (Criteria) this;
        }

        public Criteria andDescriptionBetween(String start, String end) {
            addCriterion("description between", start, end, "description");
            return (Criteria) this;
        }

        public Criteria andDescriptionNotBetween(String start, String end) {
            addCriterion("description not between", start, end, "description");
            return (Criteria) this;
        }

        // ==================== typelist 字段查询方法 ====================

        public Criteria andTypelistIsNull() {
            addCriterion("typelist is null");
            return (Criteria) this;
        }

        public Criteria andTypelistIsNotNull() {
            addCriterion("typelist is not null");
            return (Criteria) this;
        }

        public Criteria andTypelistEqualTo(String value) {
            addCriterion("typelist =", value, "typelist");
            return (Criteria) this;
        }

        public Criteria andTypelistNotEqualTo(String value) {
            addCriterion("typelist <>", value, "typelist");
            return (Criteria) this;
        }

        public Criteria andTypelistGreaterThan(String value) {
            addCriterion("typelist >", value, "typelist");
            return (Criteria) this;
        }

        public Criteria andTypelistGreaterThanOrEqualTo(String value) {
            addCriterion("typelist >=", value, "typelist");
            return (Criteria) this;
        }

        public Criteria andTypelistLessThan(String value) {
            addCriterion("typelist <", value, "typelist");
            return (Criteria) this;
        }

        public Criteria andTypelistLessThanOrEqualTo(String value) {
            addCriterion("typelist <=", value, "typelist");
            return (Criteria) this;
        }

        public Criteria andTypelistLike(String value) {
            addCriterion("typelist like", value, "typelist");
            return (Criteria) this;
        }

        public Criteria andTypelistNotLike(String value) {
            addCriterion("typelist not like", value, "typelist");
            return (Criteria) this;
        }

        public Criteria andTypelistIn(List<String> values) {
            addCriterion("typelist in", values, "typelist");
            return (Criteria) this;
        }

        public Criteria andTypelistNotIn(List<String> values) {
            addCriterion("typelist not in", values, "typelist");
            return (Criteria) this;
        }

        public Criteria andTypelistBetween(String start, String end) {
            addCriterion("typelist between", start, end, "typelist");
            return (Criteria) this;
        }

        public Criteria andTypelistNotBetween(String start, String end) {
            addCriterion("typelist not between", start, end, "typelist");
            return (Criteria) this;
        }

        // ==================== backpost 字段查询方法 ====================

        public Criteria andBackpostIsNull() {
            addCriterion("backpost is null");
            return (Criteria) this;
        }

        public Criteria andBackpostIsNotNull() {
            addCriterion("backpost is not null");
            return (Criteria) this;
        }

        public Criteria andBackpostEqualTo(String value) {
            addCriterion("backpost =", value, "backpost");
            return (Criteria) this;
        }

        public Criteria andBackpostNotEqualTo(String value) {
            addCriterion("backpost <>", value, "backpost");
            return (Criteria) this;
        }

        public Criteria andBackpostGreaterThan(String value) {
            addCriterion("backpost >", value, "backpost");
            return (Criteria) this;
        }

        public Criteria andBackpostGreaterThanOrEqualTo(String value) {
            addCriterion("backpost >=", value, "backpost");
            return (Criteria) this;
        }

        public Criteria andBackpostLessThan(String value) {
            addCriterion("backpost <", value, "backpost");
            return (Criteria) this;
        }

        public Criteria andBackpostLessThanOrEqualTo(String value) {
            addCriterion("backpost <=", value, "backpost");
            return (Criteria) this;
        }

        public Criteria andBackpostLike(String value) {
            addCriterion("backpost like", value, "backpost");
            return (Criteria) this;
        }

        public Criteria andBackpostNotLike(String value) {
            addCriterion("backpost not like", value, "backpost");
            return (Criteria) this;
        }

        public Criteria andBackpostIn(List<String> values) {
            addCriterion("backpost in", values, "backpost");
            return (Criteria) this;
        }

        public Criteria andBackpostNotIn(List<String> values) {
            addCriterion("backpost not in", values, "backpost");
            return (Criteria) this;
        }

        public Criteria andBackpostBetween(String start, String end) {
            addCriterion("backpost between", start, end, "backpost");
            return (Criteria) this;
        }

        public Criteria andBackpostNotBetween(String start, String end) {
            addCriterion("backpost not between", start, end, "backpost");
            return (Criteria) this;
        }

        // ==================== imdbnumber 字段查询方法 ====================

        public Criteria andImdbnumberIsNull() {
            addCriterion("imdbnumber is null");
            return (Criteria) this;
        }

        public Criteria andImdbnumberIsNotNull() {
            addCriterion("imdbnumber is not null");
            return (Criteria) this;
        }

        public Criteria andImdbnumberEqualTo(String value) {
            addCriterion("imdbnumber =", value, "imdbnumber");
            return (Criteria) this;
        }

        public Criteria andImdbnumberNotEqualTo(String value) {
            addCriterion("imdbnumber <>", value, "imdbnumber");
            return (Criteria) this;
        }

        public Criteria andImdbnumberGreaterThan(String value) {
            addCriterion("imdbnumber >", value, "imdbnumber");
            return (Criteria) this;
        }

        public Criteria andImdbnumberGreaterThanOrEqualTo(String value) {
            addCriterion("imdbnumber >=", value, "imdbnumber");
            return (Criteria) this;
        }

        public Criteria andImdbnumberLessThan(String value) {
            addCriterion("imdbnumber <", value, "imdbnumber");
            return (Criteria) this;
        }

        public Criteria andImdbnumberLessThanOrEqualTo(String value) {
            addCriterion("imdbnumber <=", value, "imdbnumber");
            return (Criteria) this;
        }

        public Criteria andImdbnumberLike(String value) {
            addCriterion("imdbnumber like", value, "imdbnumber");
            return (Criteria) this;
        }

        public Criteria andImdbnumberNotLike(String value) {
            addCriterion("imdbnumber not like", value, "imdbnumber");
            return (Criteria) this;
        }

        public Criteria andImdbnumberIn(List<String> values) {
            addCriterion("imdbnumber in", values, "imdbnumber");
            return (Criteria) this;
        }

        public Criteria andImdbnumberNotIn(List<String> values) {
            addCriterion("imdbnumber not in", values, "imdbnumber");
            return (Criteria) this;
        }

        public Criteria andImdbnumberBetween(String start, String end) {
            addCriterion("imdbnumber between", start, end, "imdbnumber");
            return (Criteria) this;
        }

        public Criteria andImdbnumberNotBetween(String start, String end) {
            addCriterion("imdbnumber not between", start, end, "imdbnumber");
            return (Criteria) this;
        }

        // ==================== url 字段查询方法 ====================

        public Criteria andUrlIsNull() {
            addCriterion("url is null");
            return (Criteria) this;
        }

        public Criteria andUrlIsNotNull() {
            addCriterion("url is not null");
            return (Criteria) this;
        }

        public Criteria andUrlEqualTo(String value) {
            addCriterion("url =", value, "url");
            return (Criteria) this;
        }

        public Criteria andUrlNotEqualTo(String value) {
            addCriterion("url <>", value, "url");
            return (Criteria) this;
        }

        public Criteria andUrlGreaterThan(String value) {
            addCriterion("url >", value, "url");
            return (Criteria) this;
        }

        public Criteria andUrlGreaterThanOrEqualTo(String value) {
            addCriterion("url >=", value, "url");
            return (Criteria) this;
        }

        public Criteria andUrlLessThan(String value) {
            addCriterion("url <", value, "url");
            return (Criteria) this;
        }

        public Criteria andUrlLessThanOrEqualTo(String value) {
            addCriterion("url <=", value, "url");
            return (Criteria) this;
        }

        public Criteria andUrlLike(String value) {
            addCriterion("url like", value, "url");
            return (Criteria) this;
        }

        public Criteria andUrlNotLike(String value) {
            addCriterion("url not like", value, "url");
            return (Criteria) this;
        }

        public Criteria andUrlIn(List<String> values) {
            addCriterion("url in", values, "url");
            return (Criteria) this;
        }

        public Criteria andUrlNotIn(List<String> values) {
            addCriterion("url not in", values, "url");
            return (Criteria) this;
        }

        public Criteria andUrlBetween(String start, String end) {
            addCriterion("url between", start, end, "url");
            return (Criteria) this;
        }

        public Criteria andUrlNotBetween(String start, String end) {
            addCriterion("url not between", start, end, "url");
            return (Criteria) this;
        }

        // ==================== chinesedesc 字段查询方法 ====================

        public Criteria andChinesedescIsNull() {
            addCriterion("chinesedesc is null");
            return (Criteria) this;
        }

        public Criteria andChinesedescIsNotNull() {
            addCriterion("chinesedesc is not null");
            return (Criteria) this;
        }

        public Criteria andChinesedescEqualTo(String value) {
            addCriterion("chinesedesc =", value, "chinesedesc");
            return (Criteria) this;
        }

        public Criteria andChinesedescNotEqualTo(String value) {
            addCriterion("chinesedesc <>", value, "chinesedesc");
            return (Criteria) this;
        }

        public Criteria andChinesedescGreaterThan(String value) {
            addCriterion("chinesedesc >", value, "chinesedesc");
            return (Criteria) this;
        }

        public Criteria andChinesedescGreaterThanOrEqualTo(String value) {
            addCriterion("chinesedesc >=", value, "chinesedesc");
            return (Criteria) this;
        }

        public Criteria andChinesedescLessThan(String value) {
            addCriterion("chinesedesc <", value, "chinesedesc");
            return (Criteria) this;
        }

        public Criteria andChinesedescLessThanOrEqualTo(String value) {
            addCriterion("chinesedesc <=", value, "chinesedesc");
            return (Criteria) this;
        }

        public Criteria andChinesedescLike(String value) {
            addCriterion("chinesedesc like", value, "chinesedesc");
            return (Criteria) this;
        }

        public Criteria andChinesedescNotLike(String value) {
            addCriterion("chinesedesc not like", value, "chinesedesc");
            return (Criteria) this;
        }

        public Criteria andChinesedescIn(List<String> values) {
            addCriterion("chinesedesc in", values, "chinesedesc");
            return (Criteria) this;
        }

        public Criteria andChinesedescNotIn(List<String> values) {
            addCriterion("chinesedesc not in", values, "chinesedesc");
            return (Criteria) this;
        }

        public Criteria andChinesedescBetween(String start, String end) {
            addCriterion("chinesedesc between", start, end, "chinesedesc");
            return (Criteria) this;
        }

        public Criteria andChinesedescNotBetween(String start, String end) {
            addCriterion("chinesedesc not between", start, end, "chinesedesc");
            return (Criteria) this;
        }

        // ==================== plotsummary 字段查询方法 ====================

        public Criteria andPlotsummaryIsNull() {
            addCriterion("plotsummary is null");
            return (Criteria) this;
        }

        public Criteria andPlotsummaryIsNotNull() {
            addCriterion("plotsummary is not null");
            return (Criteria) this;
        }

        public Criteria andPlotsummaryEqualTo(String value) {
            addCriterion("plotsummary =", value, "plotsummary");
            return (Criteria) this;
        }

        public Criteria andPlotsummaryNotEqualTo(String value) {
            addCriterion("plotsummary <>", value, "plotsummary");
            return (Criteria) this;
        }

        public Criteria andPlotsummaryGreaterThan(String value) {
            addCriterion("plotsummary >", value, "plotsummary");
            return (Criteria) this;
        }

        public Criteria andPlotsummaryGreaterThanOrEqualTo(String value) {
            addCriterion("plotsummary >=", value, "plotsummary");
            return (Criteria) this;
        }

        public Criteria andPlotsummaryLessThan(String value) {
            addCriterion("plotsummary <", value, "plotsummary");
            return (Criteria) this;
        }

        public Criteria andPlotsummaryLessThanOrEqualTo(String value) {
            addCriterion("plotsummary <=", value, "plotsummary");
            return (Criteria) this;
        }

        public Criteria andPlotsummaryLike(String value) {
            addCriterion("plotsummary like", value, "plotsummary");
            return (Criteria) this;
        }

        public Criteria andPlotsummaryNotLike(String value) {
            addCriterion("plotsummary not like", value, "plotsummary");
            return (Criteria) this;
        }

        public Criteria andPlotsummaryIn(List<String> values) {
            addCriterion("plotsummary in", values, "plotsummary");
            return (Criteria) this;
        }

        public Criteria andPlotsummaryNotIn(List<String> values) {
            addCriterion("plotsummary not in", values, "plotsummary");
            return (Criteria) this;
        }

        public Criteria andPlotsummaryBetween(String start, String end) {
            addCriterion("plotsummary between", start, end, "plotsummary");
            return (Criteria) this;
        }

        public Criteria andPlotsummaryNotBetween(String start, String end) {
            addCriterion("plotsummary not between", start, end, "plotsummary");
            return (Criteria) this;
        }

        // ==================== 电影专用便捷方法 ====================

        /**
         * 模糊搜索电影名称
         * @param keyword 关键词
         * @return Criteria对象
         */
        public Criteria andMovienameLikeAny(String keyword) {
            if (keyword != null && !keyword.isEmpty()) {
                addCriterion("moviename like", "%" + keyword + "%", "moviename");
            }
            return (Criteria) this;
        }

        /**
         * 前缀匹配电影名称
         * @param prefix 前缀字符串
         * @return Criteria对象
         */
        public Criteria andMovienameStartsWith(String prefix) {
            if (prefix != null && !prefix.isEmpty()) {
                addCriterion("moviename like", prefix + "%", "moviename");
            }
            return (Criteria) this;
        }

        /**
         * 忽略大小写的电影名称精确匹配
         * @param name 电影名称
         * @return Criteria对象
         */
        public Criteria andMovienameEqualToIgnoreCase(String name) {
            if (name != null) {
                addCriterion("LOWER(moviename) =", name.toLowerCase(), "moviename");
            }
            return (Criteria) this;
        }

        /**
         * 模糊搜索类型列表
         * @param genre 类型
         * @return Criteria对象
         */
        public Criteria andTypelistLikeAny(String genre) {
            if (genre != null && !genre.isEmpty()) {
                addCriterion("typelist like", "%" + genre + "%", "typelist");
            }
            return (Criteria) this;
        }

        /**
         * 查询高评分电影（>= 指定值）
         * @param minRating 最小评分
         * @return Criteria对象
         */
        public Criteria andAveratingHighRating(Double minRating) {
            if (minRating != null) {
                addCriterion("averating >= ?", minRating, "averating");
            }
            return (Criteria) this;
        }

        /**
         * 查询热门电影（评分人数 >= 指定值）
         * @param minVotes 最小投票数
         * @return Criteria对象
         */
        public Criteria andNumratingPopular(Integer minVotes) {
            if (minVotes != null) {
                addCriterion("numrating >= ?", minVotes, "numrating");
            }
            return (Criteria) this;
        }

        /**
         * 按评分排序（降序）
         * @return Criteria对象
         */
        public Criteria orderByAveratingDesc() {
            addCriterion("averating DESC");
            return (Criteria) this;
        }

        /**
         * 按上映时间排序（降序）
         * @return Criteria对象
         */
        public Criteria orderByShowyearDesc() {
            addCriterion("showyear DESC");
            return (Criteria) this;
        }

        /**
         * 按评分人数排序（降序）
         * @return Criteria对象
         */
        public Criteria orderByNumratingDesc() {
            addCriterion("numrating DESC");
            return (Criteria) this;
        }

        public Criteria andDirectorEqualToIgnoreCase(String value) {
            if (value != null) {
                addCriterion("LOWER(director) =", value.toLowerCase(), "director");
            }
            return (Criteria) this;
        }

        public Criteria andActorsLikeAny(String value) {
            if (value != null) {
                addCriterion("actors like", "%" + value + "%", "actors");
            }
            return (Criteria) this;
        }

        public Criteria andShowyearGreaterThanOrEqualTo(Integer year) {
            if (year != null) {
                java.util.Calendar cal = java.util.Calendar.getInstance();
                cal.set(year, 0, 1);
                addCriterion("showyear >=", cal.getTime(), "showyear");
            }
            return (Criteria) this;
        }

        public Criteria andShowyearLessThanOrEqualTo(Integer year) {
            if (year != null) {
                java.util.Calendar cal = java.util.Calendar.getInstance();
                cal.set(year + 1, 0, 1);
                cal.add(java.util.Calendar.MILLISECOND, -1);
                addCriterion("showyear <=", cal.getTime(), "showyear");
            }
            return (Criteria) this;
        }

        public Criteria andShowyearBetween(Integer startYear, Integer endYear) {
            if (startYear != null && endYear != null) {
                java.util.Calendar startCal = java.util.Calendar.getInstance();
                startCal.set(startYear, 0, 1);
                
                java.util.Calendar endCal = java.util.Calendar.getInstance();
                endCal.set(endYear + 1, 0, 1);
                endCal.add(java.util.Calendar.MILLISECOND, -1);
                
                addCriterion("showyear between", startCal.getTime(), endCal.getTime(), "showyear");
            }
            return (Criteria) this;
        }
    }

    public static class Criteria extends GeneratedCriteria {
        protected Criteria() {
            super();
        }
    }

    public static class Criterion {
        private String condition;
        private Object value;
        private Object secondValue;
        private boolean noValue;
        private boolean singleValue;
        private boolean betweenValue;
        private boolean listValue;
        private String typeHandler;

        public String getCondition() {
            return condition;
        }

        public Object getValue() {
            return value;
        }

        public Object getSecondValue() {
            return secondValue;
        }

        public boolean isNoValue() {
            return noValue;
        }

        public boolean isSingleValue() {
            return singleValue;
        }

        public boolean isBetweenValue() {
            return betweenValue;
        }

        public boolean isListValue() {
            return listValue;
        }

        public String getTypeHandler() {
            return typeHandler;
        }

        protected Criterion(String condition) {
            this.condition = condition;
            this.typeHandler = null;
            this.noValue = true;
        }

        protected Criterion(String condition, Object value, String typeHandler) {
            this.condition = condition;
            this.value = value;
            this.typeHandler = typeHandler;
            if (value instanceof List<?>) {
                this.listValue = true;
                this.singleValue = false;
            } else {
                this.listValue = false;
                this.singleValue = true;
            }
        }

        protected Criterion(String condition, Object value) {
            this(condition, value, null);
        }

        protected Criterion(String condition, Object value, Object secondValue, String typeHandler) {
            this.condition = condition;
            this.value = value;
            this.secondValue = secondValue;
            this.typeHandler = typeHandler;
            this.betweenValue = true;
        }

        protected Criterion(String condition, Object value, Object secondValue) {
            this(condition, value, secondValue, null);
        }
    }
}