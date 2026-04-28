<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<c:set var="basePath" value="${pageContext.request.contextPath}/"/>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>电影详情 - 智影随行</title>
    <link rel="icon" href="${basePath}assets/img/title.jpg" type="image/jpeg">
    <link rel="shortcut icon" href="${basePath}assets/img/title.jpg" type="image/jpeg">
    <!-- 只保留必要的Bootstrap图标，不使用栅格 -->
    <link rel="stylesheet" href="https://cdn.bootcdn.net/ajax/libs/twitter-bootstrap/3.3.7/css/bootstrap.min.css">
    <link href="${basePath}assets/css/star-rating.css" media="all" rel="stylesheet" type="text/css"/>
    <script src="${basePath}assets/js/jquery.js"></script>
    <script src="${basePath}assets/js/bootstrap.min.js"></script>
    <script src="${basePath}assets/js/star-rating.min.js" type="text/javascript"></script>

    <style>
        :root {
            --gold: #ffd700;
            --bg-dark: #0a0a12;
            --bg-card: #1a1a3a;
            --text-primary: #ffffff;
            --text-secondary: rgba(255,255,255,0.8);
            --text-muted: rgba(255,255,255,0.6);
            /* 抖音风格卡片尺寸（9:16竖版比例，和抖音一致） */
            --card-width: 400px;
            --card-height: 680px;
        }

        body {
            font-family: "Microsoft YaHei", sans-serif;
            background-color: var(--bg-dark) !important;
            color: var(--text-primary) !important;
            overflow-x: hidden;
            margin: 0;
            padding: 0;
        }
        body::before {
            content: '';
            position: fixed;
            top: 0;
            left: 0;
            width: 100%;
            height: 100%;
            background-image:
                    radial-gradient(2px 2px at 20px 30px, #fff, transparent),
                    radial-gradient(2px 2px at 60px 70px, #fff, transparent),
                    radial-gradient(1px 1px at 50px 50px, #fff, transparent),
                    radial-gradient(1px 1px at 130px 80px, #fff, transparent),
                    radial-gradient(2px 2px at 90px 10px, #fff, transparent);
            background-size: 200px 200px;
            animation: twinkle 5s ease-in-out infinite alternate;
            opacity: 0.5;
            z-index: -1;
            pointer-events: none;
        }
        @keyframes twinkle {
            0% { opacity: 0.3; }
            100% { opacity: 0.8; }
        }

        /* ================== 抖音式核心布局（彻底解决错位） ================== */
        .container {
            padding-top: 100px !important;
            padding-bottom: 80px !important;
            position: relative;
            z-index: 2;
            background: transparent !important;
            max-width: 1200px; /* 限制整体宽度，居中不跑偏 */
            margin: 0 auto;
        }
        /* 纯自定义左右布局，彻底摆脱Bootstrap栅格 */
        .douyin-layout {
            display: flex;
            align-items: flex-start;
            justify-content: center;
            gap: 50px; /* 卡片和信息区的间距 */
            width: 100%;
            margin: 0 auto;
        }
        /* 左侧抖音视频卡片 */
        .douyin-left {
            width: var(--card-width);
            flex-shrink: 0; /* 固定宽度，不被挤压 */
            position: relative;
        }
        /* 右侧信息栏 */
        .douyin-right {
            flex: 1;
            max-width: 650px; /* 限制信息栏最大宽度 */
            min-width: 300px;
        }

        /* ================== 抖音式视频卡片（hover播放核心） ================== */
        .douyin-card {
            width: var(--card-width);
            height: var(--card-height);
            border-radius: 20px;
            overflow: hidden;
            position: relative;
            cursor: pointer;
            box-shadow: 0 10px 30px rgba(0,0,0,0.5);
            transition: all 0.3s ease;
        }
        /* hover时的抖音缩放效果 */
        .douyin-card:hover {
            transform: scale(1.02);
            box-shadow: 0 15px 50px rgba(0,0,0,0.7);
        }
        /* 海报层（默认显示） */
        .douyin-poster {
            position: absolute;
            top: 0;
            left: 0;
            width: 100%;
            height: 100%;
            object-fit: cover;
            z-index: 2;
            transition: opacity 0.3s ease;
        }
        /* 视频层（hover显示） */
        .douyin-video {
            position: absolute;
            top: 0;
            left: 0;
            width: 100%;
            height: 100%;
            z-index: 10; /* 提高层级，确保在海报上方 */
            opacity: 0;
            transition: opacity 0.3s ease;
            background: #000;
            display: none; /* 默认隐藏 */
        }
        /* 卡片边框高光（抖音风格） */
        .douyin-card::after {
            content: '';
            position: absolute;
            top: 0;
            left: 0;
            right: 0;
            bottom: 0;
            border: 2px solid rgba(255,215,0,0.7);
            border-radius: 20px;
            pointer-events: none;
            z-index: 3;
        }
        .douyin-card::before {
            content: '';
            position: absolute;
            top: 0;
            left: 0;
            width: 100%;
            height: 100%;
            background: linear-gradient(45deg, transparent 30%, rgba(255,215,0,0.3) 50%, transparent 70%);
            animation: shine 3s infinite;
            z-index: 4;
            pointer-events: none;
        }
        @keyframes shine {
            0% { transform: translateX(-100%) translateY(-100%) rotate(45deg); }
            100% { transform: translateX(100%) translateY(100%) rotate(45deg); }
        }
        .douyin-signature {
            position: absolute;
            bottom: 10px;
            right: 20px;
            font-size: 24px;
            font-weight: bold;
            color: rgba(255,255,255,0.2);
            font-style: italic;
            z-index: 5;
            transform: rotate(3deg);
        }

        /* ================== 信息区样式（和卡片等高） ================== */
        .info-section {
            background: rgba(26, 26, 58, 0.85) !important;
            backdrop-filter: blur(12px);
            border-radius: 20px;
            padding: 40px;
            border: 1px solid rgba(255,215,0,0.15);
            box-shadow: 0 10px 40px rgba(0,0,0,0.3);
            min-height: var(--card-height); /* 和卡片等高 */
            display: flex;
            flex-direction: column;
        }
        .info-section h1 {
            font-size: 48px;
            font-weight: 800;
            letter-spacing: -2px;
            margin-bottom: 15px;
            color: var(--text-primary) !important;
            text-shadow: 0 2px 10px rgba(0,0,0,0.5);
        }
        .info-section .director {
            font-size: 20px;
            color: var(--text-secondary) !important;
            margin-bottom: 40px;
            line-height: 1.6;
        }
        .info-section h3 {
            font-size: 24px;
            font-weight: 700;
            margin-bottom: 15px;
            color: var(--text-primary) !important;
            border-left: 4px solid var(--gold);
            padding-left: 15px;
        }
        .info-section p {
            font-size: 17px;
            line-height: 1.8;
            color: var(--text-secondary) !important;
            text-align: justify;
            white-space: pre-line;
            overflow: visible;
            -webkit-line-clamp: unset;
            display: block;
        }

        /* ================== 收藏/评分按钮 ================== */
        .btn-modern {
            padding: 12px 30px;
            border-radius: 30px;
            font-size: 16px;
            font-weight: 600;
            border: none;
            transition: all 0.3s;
            cursor: pointer;
        }
        .btn-collect {
            background: rgba(255,255,255,0.1);
            color: var(--text-primary);
            border: 1px solid rgba(255,215,0,0.3);
        }
        .btn-collect:hover, .btn-collect.likedactive {
            background: rgba(255,215,0,0.2);
            border-color: var(--gold);
            color: var(--gold);
            transform: scale(1.05);
            box-shadow: 0 0 20px rgba(255,215,0,0.3);
        }
        .btn-play {
            background: #000;
            color: var(--text-primary);
            font-weight: bold;
            box-shadow: 0 10px 30px rgba(0,0,0,0.3);
        }
        .btn-play:hover {
            transform: scale(1.08);
            box-shadow: 0 15px 40px rgba(0,0,0,0.4);
        }
        .rating-title {
            font-size: 20px;
            font-weight: 600;
            color: var(--text-primary) !important;
            margin-bottom: 15px;
        }
        .rating-stars {
            font-size: 36px;
            color: rgba(255,255,255,0.3);
            cursor: pointer;
        }
        .rating-stars .star {
            display: inline-block;
            transition: all 0.2s;
        }
        .rating-stars .star:hover,
        .rating-stars .star.active {
            color: var(--gold);
            text-shadow: 0 0 10px rgba(255,215,0,0.8);
            transform: scale(1.1);
        }
        .login-tip {
            color: var(--text-muted);
            font-style: italic;
            font-size: 16px;
            text-align: center;
            padding: 20px;
        }

        /* ================== 相似电影样式 ================== */
        .similar-movies {
            margin-top: 80px;
            position: relative;
            z-index: 2;
            width: 100%;
        }
        .similar-title {
            font-size: 28px;
            font-weight: 700;
            color: var(--text-primary) !important;
            margin-bottom: 30px;
            border-left: 4px solid var(--gold);
            padding-left: 20px;
        }
        .similar-banner-container {
            width: 100%;
            display: flex;
            flex-direction: column;
            align-items: center;
        }
        /* 相似电影卡片信息 */
        .similar-card-info {
            position: absolute;
            bottom: 0;
            left: 0;
            right: 0;
            padding: 30px;
            background: linear-gradient(transparent, rgba(0,0,0,0.8));
            z-index: 3;
            color: var(--text-primary);
        }
        .similar-card-title {
            font-size: 24px;
            font-weight: bold;
            margin-bottom: 10px;
        }
        .similar-card-meta {
            display: flex;
            flex-wrap: wrap;
            gap: 15px;
            font-size: 14px;
            color: var(--text-secondary);
            margin-bottom: 10px;
        }
        .similar-card-desc {
            font-size: 14px;
            color: var(--text-muted);
            line-height: 1.5;
            display: -webkit-box;
            -webkit-line-clamp: 3;
            -webkit-box-orient: vertical;
            overflow: hidden;
        }

        /* ================== 相似电影底部小图切换栏 ================== */
        .similar-banner-thumbs {
            margin-top: 30px;
            display: flex;
            align-items: center;
            justify-content: center;
            position: relative;
            width: 100%;
            max-width: 800px;
            margin-left: auto;
            margin-right: auto;
        }
        .similar-banner-thumbs .thumb-arrow {
            width: 40px;
            height: 40px;
            background: rgba(0,0,0,0.5);
            border-radius: 50%;
            display: flex;
            align-items: center;
            justify-content: center;
            color: #fff;
            cursor: pointer;
            z-index: 10;
            transition: all 0.3s;
        }
        .similar-banner-thumbs .thumb-arrow:hover {
            background: rgba(255,215,0,0.8);
            transform: scale(1.1);
        }
        .similar-banner-thumbs .thumb-list {
            display: flex;
            gap: 15px;
            overflow-x: auto;
            padding: 10px 20px;
            scroll-behavior: smooth;
            scrollbar-width: none; /* 隐藏滚动条 */
            flex: 1;
        }
        .similar-banner-thumbs .thumb-list::-webkit-scrollbar {
            display: none; /* 隐藏webkit滚动条 */
        }
        .similar-banner-thumbs .thumb-item {
            width: 400px;
            height: 300px;
            border-radius: 8px;
            overflow: hidden;
            cursor: pointer;
            opacity: 0.7;
            transition: all 0.3s;
            border: 2px solid transparent;
        }
        .similar-banner-thumbs .thumb-item.active {
            opacity: 1;
            border-color: var(--gold);
            transform: scale(1.05);
            box-shadow: 0 0 15px rgba(255,215,0,0.5);
        }
        .similar-banner-thumbs .thumb-item:hover {
            opacity: 0.9;
            transform: scale(1.02);
        }
        .similar-banner-thumbs .thumb-item img {
            width: 100%;
            height: 100%;
            object-fit: cover;
        }

        /* ================== 评论区样式 ================== */
        .comments-section {
            margin-top: 80px;
            position: relative;
            z-index: 2;
        }
        .comments-title {
            font-size: 28px;
            font-weight: 700;
            color: var(--text-primary) !important;
            margin-bottom: 30px;
            border-left: 4px solid var(--gold);
            padding-left: 20px;
        }
        #commentList {
            background: rgba(26, 26, 58, 0.6);
            border-radius: 16px;
            padding: 30px;
            max-height: 400px;
            overflow-y: auto;
            margin-bottom: 30px;
            scrollbar-width: thin;
            scrollbar-color: var(--gold) rgba(255,255,255,0.1);
        }
        #commentList::-webkit-scrollbar {
            width: 8px;
            border-radius: 4px;
        }
        #commentList::-webkit-scrollbar-track {
            background: rgba(255,255,255,0.1);
        }
        #commentList::-webkit-scrollbar-thumb {
            background: var(--gold);
            border-radius: 4px;
        }
        .comment-item {
            background: rgba(255,255,255,0.05);
            border-radius: 12px;
            padding: 20px;
            margin-bottom: 15px;
            border-left: 3px solid var(--gold);
        }
        .comment-username {
            font-weight: 700;
            color: var(--gold) !important;
            margin-bottom: 5px;
        }
        .comment-time {
            font-size: 12px;
            color: var(--text-muted) !important;
            margin-left: 10px;
        }
        .comment-content {
            color: var(--text-secondary) !important;
            line-height: 1.6;
            font-size: 14px;
        }
        .comment-form {
            background: rgba(26, 26, 58, 0.6);
            border-radius: 16px;
            padding: 30px;
        }
        .comment-form textarea {
            width: 100%;
            min-height: 120px;
            background: rgba(255,255,255,0.05);
            border: 1px solid rgba(255,215,0,0.3);
            border-radius: 8px;
            padding: 15px;
            color: var(--text-primary);
            font-size: 14px;
            resize: vertical;
            font-family: inherit;
        }
        .comment-form textarea::placeholder {
            color: var(--text-muted);
        }
        .comment-form textarea:focus {
            outline: none;
            border-color: var(--gold);
            box-shadow: 0 0 10px rgba(255,215,0,0.3);
        }
        .comment-actions {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-top: 15px;
        }
        .comment-count {
            font-size: 14px;
            color: var(--text-muted) !important;
        }
        #submitComment {
            background: var(--gold);
            color: var(--bg-dark);
            border: none;
            border-radius: 20px;
            padding: 8px 24px;
            font-weight: 600;
            cursor: pointer;
            transition: all 0.3s ease;
        }
        #submitComment:hover {
            background: #e6c200;
            transform: scale(1.05);
        }
        #submitComment:disabled {
            background: rgba(255,215,0,0.5);
            cursor: not-allowed;
            transform: none;
        }

        /* ================== 加载动画 ================== */
        .loading {
            display: inline-block;
            width: 20px;
            height: 20px;
            border: 3px solid rgba(255,215,0,0.3);
            border-radius: 50%;
            border-top-color: var(--gold);
            animation: spin 1s ease-in-out infinite;
        }
        @keyframes spin {
            to { transform: rotate(360deg); }
        }

        /* ================== 页脚样式 ================== */
        .footer {
            position: relative;
            z-index: 2;
            background: rgba(10, 10, 18, 0.95);
            padding: 30px 0;
            margin-top: 80px;
            border-top: 1px solid rgba(255,215,0,0.1);
            text-align: center;
            color: var(--text-muted);
        }
        .footer a {
            color: var(--text-secondary);
            margin: 0 20px;
            text-decoration: none;
            transition: color 0.3s;
        }
        .footer a:hover {
            color: var(--gold);
            text-decoration: none;
        }

        /* ================== 响应式适配 ================== */
        @media (max-width: 1024px) {
            .douyin-layout {
                flex-direction: column;
                align-items: center;
                gap: 30px;
            }
            .douyin-right {
                max-width: var(--card-width);
            }
            .info-section {
                min-height: auto;
            }
        }
        @media (max-width: 768px) {
            .container {
                padding-top: 60px !important;
                padding-bottom: 40px !important;
            }
            .douyin-card {
                width: 320px;
                height: 544px;
            }
            .douyin-layout {
                gap: 20px;
            }
            .info-section {
                padding: 20px;
            }
            .info-section h1 {
                font-size: 36px;
            }
            .similar-title, .comments-title {
                font-size: 24px;
            }
            .similar-banner-thumbs .thumb-item {
                width: 60px;
                height: 90px;
            }
        }

    /* 顶部导航栏 */
    .navbar-modern {
        position: fixed;
        top: 0;
        left: 0;
        right: 0;
        height: 60px;
        background: rgba(10, 10, 18, 0.9);
        backdrop-filter: blur(12px);
        -webkit-backdrop-filter: blur(12px);
        z-index: 9999;
        display: flex;
        align-items: center;
        padding: 0 30px;
        box-shadow: 0 2px 20px rgba(0,0,0,0.5);
        border-bottom: 1px solid rgba(255,215,0,0.1);
    }
    .navbar-modern .nav-brand {
        font-size: 20px;
        font-weight: bold;
        color: #fff;
        margin-right: 40px;
        text-decoration: none;
        text-shadow: 0 0 10px rgba(255,255,255,0.3);
        transition: all 0.2s;
    }
    .navbar-modern .nav-brand:hover {
        color: #ffd700;
        text-shadow: 0 0 15px rgba(255,215,0,0.5);
    }
    .navbar-modern .nav-links {
        display: flex;
        align-items: center;
        gap: 15px;
        margin-left: auto;
    }
    .navbar-modern .nav-link {
        color: rgba(255,255,255,0.8);
        text-decoration: none;
        font-size: 14px;
        padding: 8px 16px;
        border-radius: 20px;
        transition: all 0.2s;
    }
    .navbar-modern .nav-link:hover {
        color: #ffd700;
        background: rgba(255,215,0,0.1);
    }
    .navbar-modern .nav-link.home-btn {
        background: rgba(255,215,0,0.15);
        color: #fff;
        font-weight: 500;
    }
    .navbar-modern .nav-link.home-btn:hover {
        background: rgba(255,215,0,0.3);
        color: #ffd700;
    }
    .navbar-modern .nav-link.movie-btn {
        background: rgba(255,215,0,0.15);
        color: #fff;
        font-weight: 500;
    }
    .navbar-modern .nav-link.movie-btn:hover {
        background: rgba(255,215,0,0.3);
        color: #ffd700;
    }
</style>
</head>
<body>
<nav class="navbar-modern">
    <a class="nav-brand" href="${basePath}">智影随行</a>
    <div class="nav-links">
        <a class="nav-link movie-btn" href="${basePath}"> 首页 </a>
        <a class="nav-link movie-btn" href="${basePath}page/index">🎬 选电影</a>
        <c:if test="${sessionScope.user != null}">
            <a class="nav-link" href="${basePath}page/profile">${sessionScope.user.username}</a>
            <a class="nav-link" href="${basePath}page/logout">退出</a>
        </c:if>
        <c:if test="${sessionScope.user == null}">
            <a class="nav-link" href="${basePath}page/login" style="background:rgba(255,215,0,0.2); color:#ffd700;">登录</a>
        </c:if>
    </div>
</nav>

<div class="container">
    <!-- 抖音式核心布局（左右分栏，无Bootstrap栅格） -->
    <div class="douyin-layout">
        <!-- 左侧抖音视频卡片 -->
        <div class="douyin-left">
            <div class="douyin-card" id="douyinCard">
                <!-- 海报层 -->
                <img class="douyin-poster" id="douyinPoster"
                     src="${basePath}assets/img/movies/${sessionScope.moviedescription.movieid}.png"
                     alt="${sessionScope.moviedescription.moviename}"
                     onerror="this.src='${basePath}assets/img/movies/default.jpg'; this.onerror=null;">
                <!-- 视频层（hover显示）- 改为div以支持iframe -->
                <div class="douyin-video" id="douyinVideo"></div>
                <div class="douyin-signature">智影随行</div>
            </div>

            <!-- 收藏/评分按钮 -->
            <div style="margin-top: 40px; text-align: center;">
                <div style="display: grid; grid-template-columns: 1fr 1fr; gap: 20px; margin-bottom: 30px;">
                    <button id="liked" class="btn-modern btn-collect" onclick="likedclick()">收藏</button>
                    <a href="http://so.iqiyi.com/so/q_${sessionScope.moviedescription.moviename}"
                       class="btn-modern btn-play"
                       style="display: flex; align-items: center; justify-content: center; text-decoration: none;">
                        ▶ 播放
                    </a>
                </div>

                <!-- 评分 -->
                <div style="margin-top: 30px;">
                    <div class="rating-title">给这部电影评分：</div>
                    <c:if test="${sessionScope.user != null}">
                        <div class="rating-stars">
                            <span class="star" data-rating="1">★</span>
                            <span class="star" data-rating="2">★</span>
                            <span class="star" data-rating="3">★</span>
                            <span class="star" data-rating="4">★</span>
                            <span class="star" data-rating="5">★</span>
                            <span class="star" data-rating="6">★</span>
                            <span class="star" data-rating="7">★</span>
                            <span class="star" data-rating="8">★</span>
                            <span class="star" data-rating="9">★</span>
                            <span class="star" data-rating="10">★</span>
                        </div>
                        <input type="hidden" id="user-rating" value="${sessionScope.userstar != null ? sessionScope.userstar.star : 0}">
                    </c:if>
                    <c:if test="${sessionScope.user == null}">
                        <div class="login-tip">请先登录后再评分</div>
                    </c:if>
                </div>
            </div>
        </div>

        <!-- 右侧剧情介绍 -->
        <div class="douyin-right">
            <div class="info-section">
                <h1>${sessionScope.moviedescription.moviename}</h1>
                <div class="director">Directed by ${sessionScope.moviedescription.director}</div>
                <div class="director" style="font-size: 18px;">导演：${sessionScope.moviedescription.director}</div>

                <div style="margin-top: 40px;">
                    <h3>剧情简介</h3>
                    <p>
                        <c:choose>
                            <c:when test="${not empty sessionScope.moviedescription.description}">
                                ${sessionScope.moviedescription.description}
                            </c:when>
                            <c:when test="${not empty sessionScope.moviedescription.plotsummary}">
                                ${sessionScope.moviedescription.plotsummary}
                            </c:when>
                            <c:otherwise>暂无剧情简介</c:otherwise>
                        </c:choose>
                    </p>
                </div>

                <!-- 补充电影信息 -->
                <div style="margin-top: 30px;">
                    <h3>影片信息</h3>
                    <div style="display: flex; flex-wrap: wrap; gap: 20px; font-size: 16px; color: var(--text-secondary);">
                        <div><strong>类型：</strong>${sessionScope.moviedescription.typelist}</div>
                        <div><strong>评分：</strong>★ ${sessionScope.moviedescription.averating}</div>
                        <div><strong>上映时间：</strong>
                            <c:choose>
                                <c:when test="${not empty sessionScope.moviedescription.showyear}">
                                    <fmt:formatDate value="${sessionScope.moviedescription.showyear}" pattern="yyyy-MM-dd"/>
                                </c:when>
                                <c:otherwise>暂无信息</c:otherwise>
                            </c:choose>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <!-- ==================== 相似电影区域 ==================== -->
    <c:set var="hasSimilarMovies" value="${not empty requestScope.similarMovies && requestScope.similarMovies.size() > 0}"/>
    <%-- 调试信息 --%>
    <script>
        console.log('🔍 调试 - similarMovies是否存在:', '${hasSimilarMovies}');
        console.log('🔍 调试 - similarMovies数量:', '${requestScope.similarMovies != null ? requestScope.similarMovies.size() : "null"}');
        <c:if test="${hasSimilarMovies}">
        console.log('🔍 调试 - 第一部电影:', '${requestScope.similarMovies[0].moviename}');
        </c:if>
    </script>

    <c:if test="${hasSimilarMovies}">
    <div class="similar-section" style="margin-top: 80px; position: relative; z-index: 2;">
        <h2 class="section-title" style="font-size: 28px; font-weight: 700; color: var(--text-primary); margin-bottom: 30px; border-left: 4px solid var(--gold); padding-left: 20px;">
            <c:choose>
                <c:when test="${not empty sessionScope.moviedescription.typelist}">
                    同类推荐（${fn:split(sessionScope.moviedescription.typelist, ',')[0]}）
                </c:when>
                <c:otherwise>
                    相似推荐
                </c:otherwise>
            </c:choose>
        </h2>

        <!-- 底部小图切换栏（借鉴Home.jsp） -->
        <div class="similar-banner-thumbs">
            <div class="thumb-arrow" id="similarPreThumb">
                <span class="glyphicon glyphicon-chevron-left"></span>
            </div>
            <c:forEach var="item" items="${requestScope.similarMovies}" varStatus="i">
            <div class="thumb-item ${i.index == 0 ? 'active' : ''}" data-index="${i.index}" data-movieid="${item.movieid}" title="${item.moviename}">
                <img src="${basePath}assets/img/movies/${item.movieid}.png"
                     alt="${item.moviename}"
                     onerror="this.src='${basePath}assets/img/movies/default.jpg'; this.onerror=null;">
            </div>
            </c:forEach>
            <div class="thumb-arrow" id="similarNextThumb">
                <span class="glyphicon glyphicon-chevron-right"></span>
            </div>
        </div>
    </div>
    </c:if>

    <!-- 评论区 -->
    <div class="comments-section">
        <h2 class="comments-title">评论区</h2>
        <div id="commentList">
            <c:choose>
                <c:when test="${not empty requestScope.comments}">
                    <c:forEach items="${requestScope.comments}" var="comment">
                        <div class="comment-item">
                            <div class="comment-username">
                                    ${comment.username != null ? comment.username : '匿名用户'}
                                <span class="comment-time">
                                    <fmt:formatDate value="${comment.createTime}" pattern="yyyy-MM-dd HH:mm"/>
                                </span>
                            </div>
                            <div class="comment-content">${fn:escapeXml(comment.content)}</div>
                        </div>
                    </c:forEach>
                </c:when>
                <c:otherwise>
                    <div class="login-tip">暂无评论，快来抢沙发吧~</div>
                </c:otherwise>
            </c:choose>
        </div>
        <c:if test="${sessionScope.user != null}">
            <div class="comment-form">
                <textarea id="newComment" placeholder="写下你的评论..."></textarea>
                <div class="comment-actions">
                    <span class="comment-count" id="commentCount">0/1000</span>
                    <button id="submitComment" onclick="submitComment()">发布评论</button>
                </div>
            </div>
        </c:if>
        <c:if test="${sessionScope.user == null}">
            <div class="login-tip">请先登录后再发表评论</div>
        </c:if>
    </div>
</div>

<script>
    // 全局变量（非空兜底）
    const basePath = "${basePath != null ? basePath : ''}";
    const movieId = "${sessionScope.moviedescription != null ? sessionScope.moviedescription.movieid : 0}";
    const userId = "${sessionScope.user != null ? sessionScope.user.userid : ''}";

    // 获取B站视频ID - 使用更安全的方式
    var rawVideoId = '';

    <!-- 调试信息 -->
    <c:set var="debugMovie" value="${sessionScope.moviedescription}"/>
    <c:set var="debugBvid" value="${sessionScope.moviedescription.bilibiliVid}"/>
    console.log('🔧 调试 - moviedescription对象:', '${debugMovie != null ? "存在" : "null"}');
    console.log('🔧 调试 - bilibiliVid值:', '${debugBvid != null ? debugBvid : "null"}');
    console.log('🔧 调试 - bilibiliVid是否为空:', '${empty debugBvid}');

    <c:if test="${not empty sessionScope.moviedescription && not empty sessionScope.moviedescription.bilibiliVid}">
        <c:set var="bvNumber" value="${fn:escapeXml(sessionScope.moviedescription.bilibiliVid)}"/>
        rawVideoId = '${bvNumber}';
    </c:if>
    console.log('🔍 原始videoId值:', rawVideoId, '类型:', typeof rawVideoId);

    // 如果数据库中没有配置,使用测试BV号(肖申克的救赎预告片)
    let videoId = rawVideoId;
    if (!videoId || videoId.trim() === '' || videoId === 'null' || videoId === 'undefined') {
        videoId = 'BV1Nx411E7eV';  // 测试用BV号
        console.log('⚠️ 数据库未配置BV号,使用测试BV号:', videoId);
    } else {
        console.log('✅ 从数据库获取到BV号:', videoId);
    }

    const playLink = "http://so.iqiyi.com/so/q_${sessionScope.moviedescription != null ? sessionScope.moviedescription.moviename : ''}";

    // ================== 抖音式核心交互：hover播放视频 ==================
    const $card = $('#douyinCard');
    const $poster = $('.douyin-poster');
    const $videoWrap = $('.douyin-video');
    let isPlaying = false;

    // ====================== 鼠标移入播放B站视频 ======================
    $card.on('mouseenter', function () {
        if (isPlaying) return;
        isPlaying = true;

        // 先清空旧内容
        $videoWrap.empty();

        // 如果有配置视频ID，播放B站视频
        if (videoId && videoId.trim() !== '' && videoId !== 'null' && videoId !== 'undefined') {
            console.log('🎬 准备播放B站视频, BV号:', videoId);
            const playerUrl = 'https://player.bilibili.com/player.html?bvid=' + videoId + '&page=1&autoplay=1&muted=1&high_quality=1';
            console.log('🔗 iframe URL:', playerUrl);

            // 创建iframe - 不使用sandbox以避免B站播放器跨域问题
            const iframe = $('<iframe></iframe>')
                .attr('src', playerUrl)
                .css({
                    'width': '100%',
                    'height': '100%',
                    'border': 'none',
                    'position': 'absolute',
                    'top': '0',
                    'left': '0',
                    'z-index': '10'
                })
                .attr('scrolling', 'no')
                .attr('border', '0')
                .attr('frameborder', 'no')
                .attr('framespacing', '0')
                .attr('allowfullscreen', 'true');

            $videoWrap.empty(); // 确保清空
            $videoWrap.append(iframe);
            console.log('✅ iframe已插入DOM');
            console.log('📐 $videoWrap尺寸:', $videoWrap.width(), 'x', $videoWrap.height());
            console.log('📐 iframe元素:', iframe[0]);
        }
        // 没有配置视频ID → 直接显示提示
        else {
            console.log('📝 未配置B站视频ID,显示提示信息');
            showVideoNotAvailable();
        }

        // 显示“视频暂不可用”提示
        function showVideoNotAvailable() {
            const tip = $(`
                <div style="
                    width: 100%;
                    height: 100%;
                    display: flex;
                    flex-direction: column;
                    align-items: center;
                    justify-content: center;
                    background: linear-gradient(135deg, #1a1a3a 0%, #2d2d5a 100%);
                    color: rgba(255,255,255,0.6);
                    font-size: 18px;
                ">
                    <div style="font-size: 48px; margin-bottom: 20px;">🎬</div>
                    <div>暂无预览视频</div>
                    <div style="font-size: 14px; margin-top: 10px; opacity: 0.6;">点击播放按钮观看完整影片</div>
                </div>
            `);
            $videoWrap.append(tip);
        }

        // 动画：海报淡出，视频淡入
        console.log('🎭 开始动画 - 隐藏poster, 显示video');
        $poster.stop(true, true).fadeOut(300, function() {
            console.log('✅ poster已隐藏');
        });
        $videoWrap.stop(true, true).css('display', 'block').animate({opacity: 1}, 300, function() {
            console.log('✅ video已显示, opacity:', $videoWrap.css('opacity'));
        });
    });

    // ====================== 鼠标移出：停止播放，恢复海报 ======================
    $card.on('mouseleave', function () {
        if (!isPlaying) return;
        isPlaying = false;

        console.log('🎭 鼠标移出 - 恢复poster, 隐藏video');
        // 恢复海报
        $poster.stop(true, true).fadeIn(300, function() {
            console.log('✅ poster已显示');
        });
        $videoWrap.stop(true, true).animate({opacity: 0}, 300, function() {
            $videoWrap.css('display', 'none');
            console.log('✅ video已隐藏');
        });

        // 销毁视频，释放资源
        setTimeout(() => {
            $videoWrap.empty();
            console.log('🗑️ iframe已移除');
        }, 300);
    });

    // 恢复海报
    function resetPoster() {
        isPlaying = false;
        $poster.show();
        $videoWrap.hide().empty();
    }

    // ================== 通用函数 ==================
    // 跳转电影详情
    function navigateToMovie(id) {
        $.post(basePath + "Customer/Description", {id:id}, function(data){
            if(data==="success") {
                window.location.href = basePath + "MovieDescription";
            }
        });
    }

    // 同类电影小图点击事件
    <c:if test="${hasSimilarMovies}">
    $(function(){
        // 点击小图跳转到对应电影详情页
        $(".similar-banner-thumbs .thumb-item").click(function(){
            const movieId = $(this).data("movieid");
            if(movieId) {
                console.log('🎬 点击同类电影, ID:', movieId);
                navigateToMovie(movieId);
            }
        });

        // 左右箭头切换高亮（不跳转，只是视觉反馈）
        let currentThumbIndex = 0;
        const totalThumbs = $(".similar-banner-thumbs .thumb-item").length;

        $("#similarNextThumb").click(function(){
            currentThumbIndex = (currentThumbIndex + 1) % totalThumbs;
            updateThumbHighlight(currentThumbIndex);
        });

        $("#similarPreThumb").click(function(){
            currentThumbIndex = (currentThumbIndex - 1 + totalThumbs) % totalThumbs;
            updateThumbHighlight(currentThumbIndex);
        });

        function updateThumbHighlight(index) {
            $(".similar-banner-thumbs .thumb-item").removeClass("active");
            $(`.similar-banner-thumbs .thumb-item[data-index="${index}"]`).addClass("active");
        }
    });
    </c:if>

    // 收藏功能
    function likedclick() {
        if(!userId) {
            alert('请先登录后再收藏');
            return;
        }
        const btn = $("#liked");
        const isLike = !btn.hasClass('likedactive') ? 1 : 0;

        $.post(basePath + "likedmovie", {
            movieid: movieId,
            boollike: isLike,
            userid: userId
        }, function(res){
            if(res.status===200 || res==="success") {
                btn.toggleClass('likedactive');
                if(btn.hasClass('likedactive')){
                    btn.text('已收藏');
                }else{
                    btn.text('收藏');
                }
                alert(isLike ? "收藏成功" : "取消收藏成功");
            } else {
                alert("操作失败，请重试");
            }
        });
    }

    // 更新评分显示
    function updateStarDisplay(star) {
        $('.rating-stars .star').each(function(){
            const r = parseInt($(this).data('rating'));
            $(this).toggleClass('active', r <= star);
        });
    }

    // 发布评论
    function submitComment() {
        const content = $("#newComment").val().trim();
        if(!content) {
            alert('请输入评论内容');
            return;
        }
        if(content.length > 1000) {
            alert('评论不能超过1000字');
            return;
        }
        if(!userId) {
            alert('请先登录后再发表评论');
            return;
        }

        const btn = $("#submitComment");
        btn.prop('disabled', true).text('发布中...');

        $.post(basePath + "addComment", {
            movieId: movieId,
            content: content
        }, function(res){
            btn.prop('disabled', false).text('发布评论');
            if(res==="success") {
                $("#newComment").val('');
                $("#commentCount").text('0/1000');
                alert('评论发表成功！');
                location.reload();
            } else if(res==="not_login") {
                alert('请先登录后再发表评论');
            } else {
                alert('发表失败，请重试');
            }
        }).fail(function() {
            btn.prop('disabled', false).text('发布评论');
            alert('网络错误，发表失败');
        });
    }

    // 格式化日期
    function getNowFormatDate() {
        const d = new Date();
        return d.getFullYear()+"-"+String(d.getMonth()+1).padStart(2,'0')+"-"+String(d.getDate()).padStart(2,'0')
            +" "+String(d.getHours()).padStart(2,'0')+":"+String(d.getMinutes()).padStart(2,'0')+":"+String(d.getSeconds()).padStart(2,'0');
    }

    // ================== 页面初始化 ==================
    $(function(){
        if(userId) {
            var isCollected = false;
            <c:if test="${not empty booluserunlikedmovie}">
            isCollected = ${booluserunlikedmovie == 1};
            </c:if>

            if (isCollected) {
                $("#liked").addClass('likedactive').text('已收藏');
            }

            const myStar = parseInt($('#user-rating').val()) || 0;
            updateStarDisplay(myStar);

            $('.rating-stars .star').click(function(){
                const star = parseInt($(this).data('rating'));
                console.log('📝 准备评分 - 用户ID:', userId, '电影ID:', movieId, '评分:', star);

                $.post(basePath + "getstar", {
                    userid: userId,
                    movieid: movieId,
                    star: star,
                    time: getNowFormatDate()
                }, function(res){
                    console.log('✅ 评分响应:', res);
                    if(res === "success") {
                        updateStarDisplay(star);
                        $('#user-rating').val(star);
                        alert("评分成功：" + star + "星");
                    } else {
                        console.error('❌ 评分失败，响应:', res);
                        alert("评分失败，请重试");
                    }
                }).fail(function(xhr, status, error) {
                    console.error('❌ 网络错误:', status, error);
                    console.error('响应文本:', xhr.responseText);
                    alert("网络错误，评分失败");
                });
            });

            $('.rating-stars .star').hover(function(){
                const star = parseInt($(this).data('rating'));
                $('.rating-stars .star').each(function(){
                    const r = parseInt($(this).data('rating'));
                    $(this).css('color', r <= star ? '#ffd700' : 'rgba(255,255,255,0.3)');
                });
            }, function(){
                const myStar = parseInt($('#user-rating').val()) || 0;
                updateStarDisplay(myStar);
            });
        }

        $('#newComment').on('input', function(){
            const len = $(this).val().length;
            $('#commentCount').text(len + '/1000');
            $('#submitComment').prop('disabled', len === 0 || len > 1000);
        });
    });

</script>
</body>
</html>