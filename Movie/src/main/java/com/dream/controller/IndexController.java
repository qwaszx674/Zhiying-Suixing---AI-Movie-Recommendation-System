package com.dream.controller;

import com.dream.common.E3Result;
import com.dream.common.JsonUtils;
import com.dream.mapper.BrowseMapper;
import com.dream.mapper.MovieCommentMapper;
import com.dream.mapper.UserMapper;
import com.dream.po.*;
import com.dream.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.io.File;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * 首页及电影展示控制器
 * <p>处理首页推荐、电影列表、详情展示、评分等核心业务</p>
 *
 * @author ZXL (Refactored by Movie System Team)
 * @version 2.0
 * @since 2018/3/1
 */
@Controller
public class IndexController {


    @Autowired
    private UserMapper userMapper;

    @Autowired
    private MovieCommentMapper movieCommentMapper;

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private MovieService movieService;

    @Autowired
    private AlsService alsService;

    @Autowired
    private AIService aiRecommendationService;

    @Autowired
    private StarService ratingService;

    @Autowired
    private BrowseMapper browseDataMapper;

    @Autowired
    private ReviewService reviewService;

    @Autowired
    private BrowseService browseService;

    @Autowired
    private RectabService recommendationTableService;

    @Autowired
    private MovieCommentService movieCommentService;

    @Autowired
    private UserService userService;

    /**
     * 展示首页（含个性化推荐逻辑）
     * <p>优先使用AI推荐，不足时从本地行为表补充，最后使用默认热门电影</p>
     *
     * @param request HTTP请求对象
     * @return 首页视图名
     */
    @RequestMapping({"/", "/index"})
    public String renderHomepage(HttpServletRequest request) {
        User currentUser = (User) request.getSession().getAttribute("user");

        // 用户已登录：展示个性化推荐
        if (currentUser != null) {
            List<Movie> recommendedMovies = new ArrayList<>();

            try {
                // 策略1：尝试获取 AI 推荐结果
                List<Movie> aiRecommendedList = aiRecommendationService.getRecommendationsByUserId(currentUser.getUserid());

                if (aiRecommendedList != null && !aiRecommendedList.isEmpty()) {
                    System.out.println("✅ AI推荐成功，获取到 " + aiRecommendedList.size() + " 部电影");
                    int addedCount = 0;
                    for (Movie film : aiRecommendedList) {
                        if (addedCount >= 5) break;
                        recommendedMovies.add(film);
                        addedCount++;
                    }
                }
            } catch (Exception aiException) {
                System.out.println("⚠️ AI推荐服务异常，降级至本地推荐: " + aiException.getMessage());
            }

            // 策略2：从 Rectab 本地行为表补充推荐
            if (recommendedMovies.size() < 5) {
                Rectab userRectab = recommendationTableService.getRectabByUserId(currentUser.getUserid());
                if (userRectab != null && userRectab.fetchMovieIds() != null) {
                    System.out.println("📋 从Rectab表获取推荐: " + userRectab.fetchMovieIds());
                    String movieIdString = userRectab.fetchMovieIds();
                    String[] movieIdArray = movieIdString.split(",");

                    for (String singleMovieId : movieIdArray) {
                        if (recommendedMovies.size() >= 5) break;
                        try {
                            Integer parsedMovieId = Integer.parseInt(singleMovieId);
                            Movie foundMovie = movieService.getMovieByMovieid(parsedMovieId);
                            if (foundMovie != null) {
                                recommendedMovies.add(foundMovie);
                            }
                        } catch (NumberFormatException numEx) {
                            System.out.println("⚠️ 电影ID解析失败: " + singleMovieId);
                        }
                    }
                }
            }

            // 策略3：从默认热门电影补齐
            if (recommendedMovies.size() < 5) {
                int needCount = 5 - recommendedMovies.size();
                System.out.println("📊 当前推荐数量: " + recommendedMovies.size() + "，需从默认电影补充 " + needCount + " 部");

                E3Result defaultMovieResult = movieService.SelectTopDefaultMovie(needCount);
                List<Movie> defaultMovieList = (List<Movie>) defaultMovieResult.getData();

                if (defaultMovieList != null) {
                    recommendedMovies.addAll(defaultMovieList);
                }
            }

            // 存储推荐结果到 Session
            request.getSession().setAttribute("TopDefaultMovie", recommendedMovies);

            // 构建电影索引映射
            Map<String, Integer> movieIndexMap = new HashMap<>();
            for (int idx = 0; idx < recommendedMovies.size(); idx++) {
                Movie currentFilm = recommendedMovies.get(idx);
                if (currentFilm != null && currentFilm.getMovieid() != null) {
                    movieIndexMap.put(currentFilm.getMovieid().toString(), idx);
                }
            }
            request.getSession().setAttribute("TopDefaultMovieMap", JsonUtils.objectToJson(movieIndexMap));

        } else {
            // 未登录用户：展示默认热门电影
            E3Result defaultResult = movieService.SelectTopDefaultMovie(5);
            List<Movie> defaultMovies = (List<Movie>) defaultResult.getData();

            if (defaultMovies == null) {
                defaultMovies = new ArrayList<>();
            }

            request.getSession().setAttribute("TopDefaultMovie", defaultMovies);

            // 构建电影索引映射
            Map<String, Integer> movieIndexMap = new HashMap<>();
            for (int idx = 0; idx < defaultMovies.size(); idx++) {
                Movie currentFilm = defaultMovies.get(idx);
                if (currentFilm != null && currentFilm.getMovieid() != null) {
                    movieIndexMap.put(currentFilm.getMovieid().toString(), idx);
                }
            }
            request.getSession().setAttribute("TopDefaultMovieMap", JsonUtils.objectToJson(movieIndexMap));
        }

        return "Home";
    }


    /**
     * 展示电影列表页面
     * @param request HTTP请求对象
     * @return 电影列表视图名
     */
    @RequestMapping("/page/index")
    public String renderMovieList(HttpServletRequest request) {
        // 获取所有分类标签
        E3Result categoryResult = categoryService.GetAllCategory();
        List<Category> categoryList = (List<Category>) categoryResult.getData();

        // 过滤掉印度、泰国、丹麦、惊悚、悬疑这五个空分类或不需要的分类
        if (categoryList != null) {
            categoryList.removeIf(cat ->
                    "印度".equals(cat.getCategory()) ||
                            "泰国".equals(cat.getCategory()) ||
                            "丹麦".equals(cat.getCategory()) ||
                            "惊悚".equals(cat.getCategory()) ||
                            "悬疑".equals(cat.getCategory())
            );
        }

        // 获取初始电影数据（按评分排序，默认20条）
        Integer initialCategoryId = 0;
        Selectquery queryParam = new Selectquery();
        queryParam.setCategoryId(initialCategoryId);
        queryParam.setLikeFlag(0);
        queryParam.setSortField("numrating");

        E3Result movieResult = movieService.SortMoiveBycategory(queryParam);
        List<Movie> movieList = (List<Movie>) movieResult.getData();

        // 存入 Session
        request.getSession().setAttribute("category", categoryList);
        request.getSession().setAttribute("movie", movieList);

        return "index";
    }

    /**
     * 获取电影详情（AJAX请求）
     * @param request HTTP请求对象
     * @return 处理结果（success/error）
     */
    @RequestMapping(value = "/Customer/Description", method = RequestMethod.POST)
    @ResponseBody
    public String fetchMovieDetails(HttpServletRequest request) {
        try {
            request.getSession().removeAttribute("booluserunlikedmovie");

            // 获取并验证电影ID参数
            String movieIdParam = request.getParameter("id");
            if (movieIdParam == null || movieIdParam.trim().isEmpty()) {
                return "error";
            }

            int targetMovieId;
            try {
                targetMovieId = Integer.parseInt(movieIdParam);
            } catch (NumberFormatException numEx) {
                System.out.println("❌ 电影ID格式错误: " + movieIdParam);
                return "error";
            }

            // 查询电影详情
            E3Result movieDetailResult = movieService.SortMoiveByMovieid(targetMovieId);
            Movie selectedMovie = (Movie) movieDetailResult.getData();

            if (selectedMovie == null) {
                System.out.println("❌ 未找到ID为 " + targetMovieId + " 的电影");
                return "error";
            }

            User currentUser = (User) request.getSession().getAttribute("user");

            // 已登录用户：获取评分和喜好状态
            if (currentUser != null) {
                try {
                    // 获取用户对该电影的评分
                    E3Result userRatingResult = ratingService.SortReviewByUseridandMovieid(
                            currentUser.getUserid(), targetMovieId
                    );
                    Review userReview = (Review) userRatingResult.getData();
                    request.getSession().setAttribute("userstar", userReview);
                } catch (Exception ratingEx) {
                    System.out.println("⚠️ 获取用户评分失败: " + ratingEx.getMessage());
                    request.getSession().setAttribute("userstar", null);
                }

                try {
                    // 检查用户是否喜欢该电影
                    int likeStatus = movieService.booluserunlikedmovie(
                            currentUser.getUserid(), String.valueOf(targetMovieId)
                    );
                    request.getSession().setAttribute("booluserunlikedmovie", likeStatus);
                } catch (Exception likeEx) {
                    System.out.println("⚠️ 检查喜好状态失败: " + likeEx.getMessage());
                    request.getSession().setAttribute("booluserunlikedmovie", 0);
                }
            } else {
                request.getSession().setAttribute("userstar", null);
            }

            // 存储电影详情到 Session
            request.getSession().setAttribute("moviedescription", selectedMovie);
            return "success";

        } catch (Exception unexpectedEx) {
            System.out.println("❌ 获取电影详情异常: " + unexpectedEx.getMessage());
            unexpectedEx.printStackTrace();
            return "error";
        }
    }

    /**
     * 展示电影详情页面
     * @param request HTTP请求对象
     * @return 详情页视图名
     */
    @RequestMapping("/MovieDescription")
    public String renderMovieDescription(HttpServletRequest request) {
        Movie movie = (Movie) request.getSession().getAttribute("moviedescription");
        if (movie != null) {
            System.out.println("========================================");
            System.out.println("🎬 加载电影详情页: " + movie.getMoviename() + " (ID: " + movie.getMovieid() + ")");

            List<MovieComment> comments = movieCommentService.getCommentsByMovieId(movie.getMovieid());
            request.setAttribute("comments", comments);
            System.out.println("💬 评论数量: " + (comments != null ? comments.size() : 0));

            // 根据moviecategory表中的第一个分类推荐同类电影（最多5个）
            System.out.println("🔍 基于分类推荐同类电影...");
            List<Movie> categoryBasedMovies = new ArrayList<>();

            try {
                // 查询当前电影的第一个分类ID（取最小的categoryid作为第一个分类）
                System.out.println("📋 查询电影ID " + movie.getMovieid() + " 的第一个分类...");

                Integer firstCategoryId = movieService.getMovieCategoryId(movie.getMovieid());

                if (firstCategoryId != null && firstCategoryId > 0) {
                    System.out.println("📌 电影第一个分类ID: " + firstCategoryId);

                    // 根据第一个分类ID查询同类电影（不包括当前电影）
                    Selectquery queryParam = new Selectquery();
                    queryParam.setCategoryId(firstCategoryId);
                    queryParam.setLimit(10); // 先查10个，过滤后取5个

                    System.out.println("🔍 执行SQL查询 - categoryId=" + firstCategoryId + ", limit=10");

                    E3Result result = movieService.SortMoiveBycategory(queryParam);
                    List<Movie> allMovies = (List<Movie>) result.getData();

                    System.out.println("✅ SQL查询返回电影数量: " + (allMovies != null ? allMovies.size() : 0));

                    if (allMovies != null && !allMovies.isEmpty()) {
                        System.out.println("📋 SQL返回的电影列表:");
                        for (int i = 0; i < allMovies.size(); i++) {
                            Movie m = allMovies.get(i);
                            System.out.println("  [" + i + "] ID=" + m.getMovieid() + ", 名称=" + m.getMoviename());
                        }
                    }

                    if (allMovies != null) {
                        // 过滤掉当前电影，取前5部
                        final int currentMovieId = movie.getMovieid();
                        for (Movie m : allMovies) {
                            if (m.getMovieid() != currentMovieId) {
                                categoryBasedMovies.add(m);
                                if (categoryBasedMovies.size() >= 5) {
                                    break;
                                }
                            }
                        }
                    }

                    System.out.println("✅ 通过分类找到 " + categoryBasedMovies.size() + " 部同类电影");
                } else {
                    System.out.println("⚠️ 该电影没有分类数据（firstCategoryId=" + firstCategoryId + ")");
                }
            } catch (Exception e) {
                System.out.println("⚠️ 分类推荐失败: " + e.getMessage());
                e.printStackTrace();
            }

            System.out.println("🎥 最终同类电影数量: " + categoryBasedMovies.size());
            if (!categoryBasedMovies.isEmpty()) {
                for (int i = 0; i < categoryBasedMovies.size(); i++) {
                    Movie rm = categoryBasedMovies.get(i);
                    System.out.println("  " + (i+1) + ". " + rm.getMoviename() + " (ID: " + rm.getMovieid() + ")");
                }
            } else {
                System.out.println("⚠️ 没有分类推荐数据，尝试使用相似电影表");
                // 如果分类推荐失败，回退到 similartab 表
                E3Result similarResult = movieService.Select5SimilarMoviesById(movie.getMovieid());
                categoryBasedMovies = (List<Movie>) similarResult.getData();
                if (categoryBasedMovies == null) {
                    categoryBasedMovies = new ArrayList<>();
                }
                System.out.println("🔄 从相似电影表获取: " + categoryBasedMovies.size() + " 部");
            }
            System.out.println("========================================");

            request.setAttribute("similarMovies", categoryBasedMovies);
        } else {
            System.out.println("⚠️ moviedescription 为 null");
        }
        return "MovieDescription";
    }

    /**
     * 提交评论
     * @param request HTTP请求对象
     * @return 处理结果
     */
    @RequestMapping(value = "/addComment", method = RequestMethod.POST)
    @ResponseBody
    public String addComment(HttpServletRequest request) {
        try {
            User currentUser = (User) request.getSession().getAttribute("user");
            if (currentUser == null) {
                return "not_login";
            }

            String movieIdStr = request.getParameter("movieId");
            String content = request.getParameter("content");

            if (movieIdStr == null || content == null || content.trim().isEmpty()) {
                return "error";
            }

            Integer movieId = Integer.parseInt(movieIdStr);
            boolean success = movieCommentService.addComment(movieId, currentUser.getUserid(), content);

            return success ? "success" : "error";
        } catch (Exception e) {
            e.printStackTrace();
            return "error";
        }
    }

    /**
     * 加载更多电影（分页）
     * @param request HTTP请求对象
     * @return 电影列表JSON结果
     */
    @RequestMapping(value = "/loadingmore", method = RequestMethod.POST)
    @ResponseBody
    public E3Result loadMoreMovies(HttpServletRequest request) {
        Integer categoryId = Integer.parseInt(request.getParameter("type"));
        int offsetLimit = Integer.parseInt(request.getParameter("molimit"));
        String sortBy = request.getParameter("sort");

        Selectquery queryParam = new Selectquery();
        queryParam.setCategoryId(categoryId);
        queryParam.setLikeFlag(offsetLimit);
        queryParam.setSortField(sortBy);

        E3Result result = movieService.SortMoiveBycategory(queryParam);
        List<Movie> movieList = (List<Movie>) result.getData();

        return E3Result.ok(movieList);
    }

    /**
     * 按条件筛选排序电影
     * @param request HTTP请求对象
     * @return 筛选后的电影列表
     */
    @RequestMapping(value = "/typesortmovie", method = RequestMethod.POST)
    @ResponseBody
    public E3Result filterAndSortMovies(HttpServletRequest request) {
        int filterType = Integer.parseInt(request.getParameter("type"));
        int offsetLimit = Integer.parseInt(request.getParameter("molimit"));
        String sortField = request.getParameter("sort");

        Selectquery queryParam = new Selectquery();
        queryParam.setCategoryId(filterType);
        queryParam.setLikeFlag(offsetLimit);
        queryParam.setSortField(sortField);

        E3Result result = movieService.SortMoiveBycategory(queryParam);
        List<Movie> filteredList = (List<Movie>) result.getData();

        return E3Result.ok(filteredList);
    }

    /**
     * 提交电影评分
     * @param request HTTP请求对象
     * @return 处理结果（success/error）
     */
    @RequestMapping(value = "/getstar", method = RequestMethod.POST)
    @ResponseBody
    public String submitMovieRating(HttpServletRequest request) {
        System.out.println("========================================");
        System.out.println("📝 收到评分请求");

        try {
            String useridStr = request.getParameter("userid");
            String movieidStr = request.getParameter("movieid");
            String ratingStr = request.getParameter("star");
            String timestampStr = request.getParameter("time");

            System.out.println("原始参数: userid=" + useridStr + ", movieid=" + movieidStr +
                    ", star=" + ratingStr + ", time=" + timestampStr);

            // 参数校验
            if (useridStr == null || movieidStr == null || ratingStr == null || timestampStr == null) {
                System.out.println("❌ 参数缺失");
                return "error";
            }

            int userId = Integer.parseInt(useridStr);
            int movieId = Integer.parseInt(movieidStr);
            Double ratingScore = Double.parseDouble(ratingStr);

            System.out.println("解析后参数: userid=" + userId + ", movieid=" + movieId +
                    ", rating=" + ratingScore);

            // 高评分触发推荐更新
            if (ratingScore >= 3.5) {
                try {
                    System.out.println("🔍 查询相似电影，基准电影ID: " + movieId);
                    String similarMovieIds = movieService.Select5SimilarMovies(movieId);
                    System.out.println("相似电影结果: " + similarMovieIds);

                    if (similarMovieIds != null && !similarMovieIds.isEmpty()) {
                        System.out.println("检查用户 " + userId + " 的推荐表记录");
                        Rectab existingRectab = recommendationTableService.getRectabByUserId(userId);

                        Rectab rectabRecord = new Rectab();
                        rectabRecord.assignUserId(userId);
                        rectabRecord.assignMovieIds(similarMovieIds);

                        if (existingRectab == null) {
                            System.out.println("➕ 插入新推荐记录");
                            recommendationTableService.insert(rectabRecord);
                        } else {
                            System.out.println("🔄 更新现有推荐记录");
                            recommendationTableService.update(rectabRecord);
                        }
                    }
                } catch (Exception recommendEx) {
                    System.out.println("⚠️ 相似电影查询失败: " + recommendEx.getMessage());
                }
            }

            // 解析时间戳
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            Date ratingTime = null;
            try {
                ratingTime = dateFormat.parse(timestampStr);
                System.out.println("解析时间: " + ratingTime);
            } catch (Exception dateEx) {
                System.out.println("⚠️ 时间解析失败，使用当前时间: " + dateEx.getMessage());
                ratingTime = new Date();
            }

            // 构建评分记录
            Review newReview = new Review();
            newReview.setUserid(userId);
            newReview.setMovieid(movieId);
            newReview.setStar(ratingScore);
            newReview.setReviewtime(ratingTime);

            // 保存评分到数据库
            System.out.println("💾 保存评分记录");
            try {
                ratingService.setStar(newReview);
                System.out.println("✅ 评分记录保存成功");

                // 立即查询并返回最新评分
                E3Result latestReviewResult = ratingService.SortReviewByUseridandMovieid(userId, movieId);
                Review latestReview = (Review) latestReviewResult.getData();

                request.getSession().setAttribute("userstar", latestReview);
                System.out.println("📤 Session属性设置完成");

                System.out.println("✅ 评分请求处理完成");
                System.out.println("========================================");
                return "success";

            } catch (Exception saveEx) {
                System.out.println("❌ 评分保存失败: " + saveEx.getMessage());
                saveEx.printStackTrace();
                System.out.println("========================================");
                return "error";
            }
        } catch (Exception criticalEx) {
            System.out.println("❌ 评分处理严重异常: " + criticalEx.getMessage());
            criticalEx.printStackTrace();
            System.out.println("========================================");
            return "error";
        }
    }

    /**
     * 获取相似电影列表
     * @param request HTTP请求对象
     * @return 相似电影列表
     */
    @RequestMapping(value = "/getSimiMovies", method = RequestMethod.POST)
    @ResponseBody
    public E3Result fetchSimilarMovies(HttpServletRequest request) throws ParseException {
        int baseMovieId = Integer.parseInt(request.getParameter("id"));
        E3Result similarResult = movieService.Select5SimilarMoviesById(baseMovieId);
        List<Movie> similarMovieList = (List<Movie>) similarResult.getData();

        return E3Result.ok(similarMovieList);
    }

    // ===================== 收藏/取消收藏（终极修复版） =====================
    @RequestMapping(value = "/likedmovie", method = RequestMethod.POST)
    @ResponseBody
    public String markLikedMovie(HttpServletRequest request) {
        try {
            // 1. 接收参数（强制转类型，避免空值）
            String movieIdStr = request.getParameter("movieid");
            String userIdStr = request.getParameter("userid");
            String boolLikeStr = request.getParameter("boollike");

            // 校验参数非空
            if (movieIdStr == null || userIdStr == null || boolLikeStr == null) {
                return "error";
            }

            Integer movieId = Integer.parseInt(movieIdStr);
            Integer userId = Integer.parseInt(userIdStr);
            Integer boolLike = Integer.parseInt(boolLikeStr);

            // 2. 查询用户是否已有收藏记录
            Browse browse = browseService.getBrowseByUserId(userId);

            if (browse == null) {
                // 3. 无记录：新建（强制设置userid，避免MyBatis漏传）
                Browse newBrowse = new Browse();
                newBrowse.setUserid(userId); // 重点：明确设置userid
                newBrowse.setMovieids("," + movieId + "."); // 统一字段名小写
                browseService.insert(newBrowse);
            } else {
                // 4. 有记录：更新收藏
                String oldMovieIds = browse.getMovieids();
                if (oldMovieIds == null) {
                    oldMovieIds = "";
                }

                String newMovieIds;
                if (boolLike == 1) {
                    // 添加收藏：避免重复
                    if (!oldMovieIds.contains("," + movieId + ".")) {
                        newMovieIds = oldMovieIds + "," + movieId + ".";
                    } else {
                        newMovieIds = oldMovieIds;
                    }
                } else {
                    // 取消收藏：删除指定电影ID（修复replace语法错误）
                    newMovieIds = oldMovieIds.replace("," + movieId + ".", "");
                }

                browse.setMovieids(newMovieIds);
                browseService.update(browse);
            }

            return "success"; // 前端收到success就会提示收藏成功
        } catch (Exception e) {
            e.printStackTrace(); // 控制台打印错误，方便排查
            return "error"; // 前端收到error就提示操作失败
        }
    }

    /**
     * 进入个人中心页面（已修复字段名不一致问题 + 新增用户评论查询）
     */
    @RequestMapping(value = "/page/profile")
    public String navigateToProfile(HttpServletRequest request) {
        User currentUser = (User) request.getSession().getAttribute("user");
        if (currentUser == null) {
            return "redirect:/page/login";
        }

        Integer currentUserId = currentUser.getUserid();

        // 获取用户影评列表
        List<Review> userReviews = reviewService.getReviewListByUserId(currentUserId);
        List<Movie> likedMovieList = new ArrayList<>();

        // 获取用户收藏的电影（修复字段名：getmovieids → getMovieids）
        Browse userBrowse = browseService.getBrowseByUserId(currentUserId);
        if (userBrowse != null && userBrowse.getMovieids() != null) {
            String rawMovieIds = userBrowse.getMovieids().replace(".", "");

            // 安全截取：只有长度>0才执行substring(1)
            if (rawMovieIds.length() > 0) {
                rawMovieIds = rawMovieIds.substring(1);
            }

            if (!rawMovieIds.isEmpty()) {
                String[] movieIdArray = rawMovieIds.split(",");
                for (String singleId : movieIdArray) {
                    try {
                        Integer movieId = Integer.parseInt(singleId);
                        Movie foundMovie = movieService.getMovieByMovieid(movieId);
                        if (foundMovie != null) {
                            likedMovieList.add(foundMovie);
                        }
                    } catch (NumberFormatException numEx) {
                        System.out.println("⚠️ 电影ID解析失败: " + singleId);
                    }
                }
            }
        }

        // 为影评补充电影封面图
        for (Review singleReview : userReviews) {
            Integer relatedMovieId = singleReview.getMovieid();
            Movie relatedMovie = movieService.getMovieByMovieid(relatedMovieId);
            if (relatedMovie != null) {
                singleReview.setPicture(relatedMovie.getPicture());
            }
        }

        // ✅ 新增：查询当前用户的所有评论
        MovieCommentExample example = new MovieCommentExample();
        example.createCriteria().andUserIdEqualTo(currentUserId);
        List<MovieComment> userComments = movieCommentMapper.selectByExample(example);

        request.getSession().setAttribute("movies", likedMovieList);
        request.getSession().setAttribute("reviews", userReviews);
        request.getSession().setAttribute("userComments", userComments);

        return "profile";
    }

    /**
     * 搜索电影
     * @param request HTTP请求对象
     * @return 搜索结果列表
     */
    @RequestMapping(value = "/search", method = RequestMethod.POST)
    @ResponseBody
    public E3Result searchMoviesByName(HttpServletRequest request) {
        String searchKeyword = request.getParameter("search_text");

        if (searchKeyword == null || searchKeyword.trim().isEmpty()) {
            System.out.print("⚠️ 搜索关键词不能为空");
            return null;
        }

        System.out.print("🔍 执行搜索: " + searchKeyword);
        List<Movie> searchResults = movieService.selectMoviesByName(searchKeyword);

        return E3Result.ok(searchResults);
    }

    @RequestMapping("/user/update.action")
    @ResponseBody
    public String updateUser(
            Integer userid,
            String password,
            String email,
            @RequestParam(value = "avatarFile", required = false) MultipartFile avatarFile,
            HttpServletRequest request) {

        HttpSession session = request.getSession();
        User loginUser = (User) session.getAttribute("user");

        if (loginUser == null || !loginUser.getUserid().equals(userid)) {
            return "fail";
        }

        User user = new User();
        user.setUserid(userid);

        if (password != null && !password.trim().isEmpty()) {
            String encryptedPassword = org.springframework.util.DigestUtils.md5DigestAsHex(password.trim().getBytes());
            user.setPassword(encryptedPassword);
        }
        if (email != null && !email.trim().isEmpty()) {
            user.setEmail(email.trim());
        }

        if (avatarFile != null && !avatarFile.isEmpty()) {
            try {
                if (avatarFile.getSize() > 2 * 1024 * 1024) return "fail";
                String ct = avatarFile.getContentType();
                if (!ct.equals("image/jpeg") && !ct.equals("image/png")) return "fail";

                String oriName = avatarFile.getOriginalFilename();
                String suffix = oriName.substring(oriName.lastIndexOf("."));
                String fileName = UUID.randomUUID().toString().replace("-", "") + suffix;

                String path = request.getSession().getServletContext().getRealPath("/") + "assets/img/avatars/";
                File dir = new File(path);
                if (!dir.exists()) dir.mkdirs();

                File target = new File(dir, fileName);
                avatarFile.transferTo(target);

                user.setAvatar("assets/img/avatars/" + fileName);

            } catch (Exception e) {
                e.printStackTrace();
                return "fail";
            }
        }

        int rows = userMapper.updateByPrimaryKeySelective(user);
        if (rows > 0) {
            User newUser = userMapper.selectByPrimaryKey(userid);
            session.setAttribute("user", newUser);
            return "success";
        } else {
            return "fail";
        }
    }

    /**
     * 根据电影ID列表批量获取电影信息（用于AI推荐结果展示）
     * @param movieIds 逗号分隔的电影ID字符串，如 "4,6,5,7,8"
     * @return 电影列表JSON
     */
    @RequestMapping("/getMoviesByIds")
    @ResponseBody
    public List<Movie> getMoviesByIds(@RequestParam String movieIds) {
        try {
            if (movieIds == null || movieIds.trim().isEmpty()) {
                return new ArrayList<>();
            }

            // 解析ID列表
            String[] idArray = movieIds.split(",");
            List<Integer> ids = new ArrayList<>();
            for (String idStr : idArray) {
                try {
                    ids.add(Integer.parseInt(idStr.trim()));
                } catch (NumberFormatException e) {
                    System.out.println("⚠️ 无效的电影ID: " + idStr);
                }
            }

            if (ids.isEmpty()) {
                return new ArrayList<>();
            }

            // 批量查询电影
            E3Result result = movieService.batchGetMovies(ids);
            if (result != null && result.getStatus() == 200) {
                @SuppressWarnings("unchecked")
                List<Movie> movies = (List<Movie>) result.getData();
                System.out.println("✅ 批量查询电影成功，返回 " + (movies != null ? movies.size() : 0) + " 部电影");
                return movies != null ? movies : new ArrayList<>();
            }

            return new ArrayList<>();
        } catch (Exception e) {
            System.err.println("❌ 批量查询电影失败: " + e.getMessage());
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}