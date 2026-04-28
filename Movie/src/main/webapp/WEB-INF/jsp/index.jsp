<%@ page import="com.dream.po.Movie" %>
<%@ page import="java.util.List" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<c:set var="basePath" value="${pageContext.request.contextPath}/"/>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>智影随行 · 电影</title>
    <script src="${basePath}assets/js/jquery.js"></script>
    <script src="${basePath}assets/js/bootstrap.min.js"></script>
    <link rel="SHORTCUT ICON" href="${basePath}assets/img/knowU.jpg"/>
    <link href="${basePath}assets/css/bootstrap.css" rel="stylesheet">
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }
        body {
            font-family: "Microsoft YaHei", sans-serif;
            background-color: #191a24;
            color: #fff;
            overflow-x: hidden;
        }

        /* ============== 顶部导航栏 ============== */
        .top-nav {
            height: 60px;
            background: #191a24;
            display: flex;
            align-items: center;
            padding: 0 20px;
            position: fixed;
            top: 0;
            left: 0;
            right: 0;
            z-index: 9999;
            box-shadow: 0 2px 10px rgba(0,0,0,0.3);
        }
        .logo {
            font-size: 20px;
            font-weight: bold;
            color: #fff;
            margin-right: 30px;
        }
        .search-box {
            flex: 1;
            max-width: 500px;
            position: relative;
        }
        .search-input {
            width: 100%;
            height: 36px;
            border-radius: 18px;
            background: #272938;
            border: none;
            color: #fff;
            padding: 0 40px 0 15px;
            outline: none;
        }
        .search-input::placeholder {
            color: #999;
        }
        .search-btn {
            position: absolute;
            right: 0;
            top: 0;
            height: 36px;
            width: 40px;
            background: transparent;
            border: none;
            color: #999;
            cursor: pointer;
        }
        .top-right {
            display: flex;
            align-items: center;
            gap: 15px;
            margin-left: auto;
        }
        .top-right a {
            color: #ccc;
            text-decoration: none;
            font-size: 14px;
            transition: all 0.2s;
        }
        .top-right a:hover {
            color: #FFB800;
        }
        .nav-btn {
            color: #fff !important;
            padding: 8px 16px;
            border-radius: 20px;
            background: rgba(255,184,0,0.15);
            font-weight: 500;
            font-size: 14px;
            transition: all 0.2s;
        }
        .nav-btn:hover {
            background: rgba(255,184,0,0.3);
            color: #FFB800 !important;
        }
        .login-btn {
            background: #FFB800;
            color: #191a24 !important;
            padding: 6px 16px;
            border-radius: 4px;
            font-weight:bold;
        }

        /* ============== 左侧导航栏 ============== */
        .left-sidebar {
            position: fixed;
            top: 60px;
            left: 0;
            bottom: 0;
            width: 180px;
            background: #191a24;
            padding: 20px 0;
            overflow-y: auto;
        }
        .sidebar-item {
            display: flex;
            align-items: center;
            gap: 10px;
            padding: 12px 25px;
            color: #ccc;
            cursor: pointer;
            transition: all 0.2s;
            font-size: 14px;
        }
        .sidebar-item.active {
            color: #FFB800;
            background: rgba(255,184,0,0.1);
        }
        .sidebar-item:hover {
            color: #fff;
            background: rgba(255,255,255,0.05);
        }
        .sidebar-item i {
            width: 20px;
            text-align: center;
        }

        /* ============== 主内容区 ============== */
        .main-content {
            margin-left: 180px;
            margin-top: 60px;
            padding: 20px;
        }

        /* ============== 轮播Banner ============== */
        .banner {
            width: 100%;
            height: 450px;
            background: #272938;
            border-radius: 8px;
            margin-bottom: 30px;
            position: relative;
            overflow: hidden;
        }
        .banner-wrapper {
            width: 100%;
            height: 100%;
            position: relative;
        }
        .banner-video {
            position: absolute;
            top: 0;
            left: 0;
            width: 100%;
            height: 100%;
            object-fit: cover;
            opacity: 0;
            transition: opacity 0.8s ease;
            z-index: 1;
        }
        .banner-video.active {
            opacity: 1;
            z-index: 2;
        }
        .banner-content {
            position: absolute;
            top: 50%;
            left: 8%;
            transform: translateY(-50%);
            z-index: 5;
            opacity: 0;
            transition: opacity 0.8s ease;
            color: #fff;
            text-shadow: 0 2px 4px rgba(0,0,0,0.5);
        }
        .banner-content.active {
            opacity: 1;
        }
        .banner-title {
            font-size: 48px;
            font-weight: bold;
            margin-bottom: 20px;
        }
        .banner-play-btn {
            background: #FFB800;
            color: #191a24;
            border: none;
            padding: 12px 30px;
            font-size: 16px;
            font-weight: bold;
            border-radius: 4px;
            cursor: pointer;
            transition: background 0.3s;
        }
        .banner-play-btn:hover {
            background: #e5a700;
        }
        .banner-close {
            position: absolute;
            top: 15px;
            right: 15px;
            color: #fff;
            background: rgba(0,0,0,0.5);
            padding: 5px 10px;
            border-radius: 4px;
            cursor: pointer;
            z-index: 10;
        }
        .banner-indicators {
            position: absolute;
            bottom: 20px;
            left: 50%;
            transform: translateX(-50%);
            display: flex;
            gap: 10px;
            z-index: 10;
        }
        .banner-indicator {
            width: 12px;
            height: 12px;
            border-radius: 50%;
            background: rgba(255,255,255,0.5);
            cursor: pointer;
            transition: all 0.3s;
        }
        .banner-indicator.active {
            background: #FFB800;
            transform: scale(1.2);
        }

        /* ============== 分类标签（光栅流光 + 层次感） ============== */
        #tags-list {
            display: flex;
            justify-content: flex-start;
            flex-wrap: wrap;
            gap: 20px;
            margin-bottom: 30px;
            padding: 0 10px;
            align-items: center;
            border-bottom: 1px solid #2a2a2a;
            padding-bottom: 15px;
        }
        #tags-list .tag-item {
            font-size: 16px;
            font-weight: normal;
            color: #cccccc;
            cursor: pointer;
            white-space: nowrap;
            transition: all 0.3s ease;
            user-select: none;
            position: relative;
            padding: 6px 14px;
            border-radius: 6px;
            overflow: hidden;
        }
        #tags-list .tag-item::before {
            content: '';
            position: absolute;
            top: 0;
            left: -100%;
            width: 100%;
            height: 100%;
            background: linear-gradient(90deg, transparent, rgba(255,184,0,0.15), transparent);
            transition: left 0.5s;
        }
        #tags-list .tag-item:hover::before {
            left: 100%;
        }
        #tags-list .tag-item.active {
            color: #FFB800 !important;
            font-weight: bold;
            background: rgba(255,184,0,0.1);
            box-shadow: 0 0 10px rgba(255,184,0,0.2);
        }
        #tags-list .tag-item:hover {
            color: #ffffff;
            background: rgba(255,255,255,0.05);
        }

        /* ============== 光栅电影卡片 ============== */
        .movie-grid {
            display: grid;
            grid-template-columns: repeat(auto-fill, minmax(220px, 1fr));
            gap: 30px;
            perspective: 1500px;
        }
        .movie-card-wrapper {
            perspective: 1500px;
            width: 100%;
            height: 330px;
            position: relative;
            cursor: pointer;
        }
        .movie-card {
            width: 100%;
            height: 100%;
            position: relative;
            transform-style: preserve-3d;
            transition: transform 0.8s cubic-bezier(0.25, 0.46, 0.45, 0.94);
            border-radius: 12px;
            overflow: hidden;
            box-shadow: 0 10px 30px rgba(0,0,0,0.4);
        }
        .movie-card.flipped {
            transform: rotateY(180deg);
        }
        .card-face {
            position: absolute;
            width: 100%;
            height: 100%;
            backface-visibility: hidden;
            border-radius: 12px;
            overflow: hidden;
        }
        .card-front {
            background: #000;
            z-index: 2;
        }
        .card-front img {
            width: 100%;
            height: 100%;
            object-fit: cover;
        }
        .card-border {
            position: absolute;
            top: 6px;
            left: 6px;
            right: 6px;
            bottom: 6px;
            border: 2px solid rgba(255,184,0,0.7);
            border-radius: 10px;
            pointer-events: none;
            z-index: 3;
        }
        .card-border::before {
            content: '';
            position: absolute;
            top: 0;
            left: 0;
            width: 100%;
            height: 100%;
            background: linear-gradient(45deg, transparent 30%, rgba(255,184,0,0.3) 50%, transparent 70%);
            animation: shine 3s infinite;
        }
        @keyframes shine {
            0% { transform: translateX(-100%) translateY(-100%) rotate(45deg); }
            100% { transform: translateX(100%) translateY(100%) rotate(45deg); }
        }
        .card-signature {
            position: absolute;
            bottom: 8px;
            right: 15px;
            font-size: 18px;
            font-weight: bold;
            color: rgba(255,255,255,0.2);
            font-style: italic;
            z-index: 4;
            transform: rotate(3deg);
        }
        .card-back {
            background: linear-gradient(135deg, #2a2a5a 0%, #1a1a3a 100%);
            transform: rotateY(180deg);
            z-index: 1;
            padding: 20px;
            display: flex;
            flex-direction: column;
            justify-content: center;
            color: #fff;
        }
        .back-title {
            font-size: 18px;
            font-weight: bold;
            margin-bottom: 10px;
            text-align: center;
            white-space: nowrap;
            overflow: hidden;
            text-overflow: ellipsis;
        }
        .back-score {
            color: #FFB800;
            font-size: 16px;
            text-align: center;
            margin-bottom: 15px;
        }
        .back-desc {
            font-size: 13px;
            color: rgba(255,255,255,0.8);
            line-height: 1.6;
            overflow: hidden;
            display: -webkit-box;
            -webkit-line-clamp: 6;
            -webkit-box-orient: vertical;
        }
        .back-play-btn {
            margin-top: 15px;
            background: #FFB800;
            color: #191a24;
            border: none;
            padding: 8px 20px;
            border-radius: 20px;
            font-size: 14px;
            font-weight:bold;
            cursor: pointer;
            align-self: center;
            transition: background 0.3s;
        }
        .back-play-btn:hover {
            background: #e5a700;
        }

        /* ============== 加载更多按钮（黄色） ============== */
        .load-more {
            text-align: center;
            margin: 50px 0;
        }
        .load-more button {
            background: #FFB800;
            color: #191a24;
            border: none;
            padding: 10px 30px;
            border-radius: 4px;
            font-weight:bold;
            cursor: pointer;
            transition: all 0.3s;
        }
        .load-more button:hover {
            background: #e5a700;
            transform: scale(1.05);
        }

        /* ============== 搜索联想 ============== */
        .suggest {
            position: absolute;
            top: 40px;
            left: 0;
            width: 100%;
            background: #191a24;
            border-radius: 8px;
            box-shadow: 0 5px 15px rgba(0,0,0,0.3);
            z-index: 999;
            max-height: 400px;
            overflow-y: auto;
            display: none;
        }
        #search-result {
            list-style: none;
            padding: 0;
            margin: 0;
        }
        #search-result li {
            padding: 10px 15px;
            border-bottom: 1px solid #272938;
            cursor: pointer;
        }
        #search-result li:hover {
            background: #272938;
        }
        #search-result li a {
            display: flex;
            align-items: center;
            gap: 10px;
            color: #fff;
            text-decoration: none;
        }
        #search-result li img {
            width: 50px;
            height: 70px;
            object-fit: cover;
            border-radius: 4px;
        }
        ::-webkit-scrollbar {
            width: 6px;
            height: 6px;
        }
        ::-webkit-scrollbar-thumb {
            background: #333;
            border-radius: 3px;
        }
    </style>
</head>
<body>

<!-- ============== 顶部导航栏 ============== -->
<div class="top-nav">
    <div class="logo">智影随行</div>
    <div class="search-box">
        <input type="text" id="inp-query" class="search-input" placeholder="搜索电影...">
<%--        <button class="search-btn">🔍</button>--%>
        <div class="suggest" id="search-suggest">
            <ul id="search-result"></ul>
        </div>
    </div>
    <div class="top-right">
        <a href="${basePath}" class="nav-btn"> 首页 </a>
        <c:choose>
            <c:when test="${empty sessionScope.user}">
                <a href="${basePath}page/login" class="login-btn">登录</a>
            </c:when>
            <c:otherwise>
                <a href="${basePath}page/profile">${sessionScope.user.username}</a>
                <a href="${basePath}page/logout">退出</a>
            </c:otherwise>
        </c:choose>
    </div>
</div>

<!-- ============== 左侧导航栏 ============== -->
<div class="left-sidebar">
    <div class="sidebar-item active">
        <i>🎬</i> 电影
    </div>
</div>

<!-- ============== 主内容区 ============== -->
<div class="main-content">
    <!-- ============== 轮播Banner ============== -->
    <div class="banner" id="banner">
        <div class="banner-wrapper">
            <video class="banner-video active"
                   src="${basePath}assets/img/movies/93.mp4"
                   muted loop autoplay playsinline></video>
            <video class="banner-video"
                   src="${basePath}assets/img/movies/91.mp4"
                   muted loop playsinline></video>
            <video class="banner-video"
                   src="${basePath}assets/img/movies/92.mp4"
                   muted loop playsinline></video>
        </div>

        <div class="banner-content active">
            <div class="banner-title">飞驰人生3</div>
            <button class="banner-play-btn" onclick="window.open('https://www.iqiyi.com/', '_blank')">立即播放</button>
        </div>
        <div class="banner-content">
            <div class="banner-title">疯狂动物城2</div>
            <button class="banner-play-btn" onclick="window.open('https://www.iqiyi.com/', '_blank')">立即播放</button>
        </div>
        <div class="banner-content">
            <div class="banner-title">惊天魔盗团</div>
            <button class="banner-play-btn" onclick="window.open('https://www.iqiyi.com/', '_blank')">立即播放</button>
        </div>

        <div class="banner-close">× 关闭推荐</div>

        <div class="banner-indicators">
            <div class="banner-indicator active" data-index="0"></div>
            <div class="banner-indicator" data-index="1"></div>
            <div class="banner-indicator" data-index="2"></div>
        </div>
    </div>

    <!-- ============== 分类标签 ============== -->
    <div id="tags-list">
        <div class="tag-item active" value="0">全部</div>
        <c:forEach var="item" items="${sessionScope.category}" varStatus="i">
            <div class="tag-item" value="${i.count}" data-eng="${item.category}">${item.category}</div>
        </c:forEach>
    </div>

    <!-- ============== 光栅电影列表 ============== -->
    <div class="movie-grid" id="list">
        <c:forEach var="item" items="${sessionScope.movie}">
            <div class="movie-card-wrapper" data-movieid="${item.movieid}">
                <div class="movie-card">
                    <!-- 卡面：海报 -->
                    <div class="card-face card-front">
                        <img src="${basePath}assets/img/movies/${item.movieid}.png"
                             onerror="this.onerror=null; this.src='${basePath}assets/img/movies/default.jpg'">
                        <div class="card-border"></div>
                        <div class="card-signature">智影随行</div>
                    </div>
                    <!-- 卡背：电影信息 -->
                    <div class="card-face card-back">
                        <div class="back-title">${item.moviename}</div>
                        <div class="back-score">★ ${item.averating}</div>
                        <div class="back-desc">${fn:substring(item.description, 0, 200)}${fn:length(item.description) > 200 ? '...' : ''}</div>
                        <button class="back-play-btn" onclick="window.open('https://www.iqiyi.com/so/q_${item.moviename}', '_blank')">立即播放</button>
                    </div>
                </div>
            </div>
        </c:forEach>
    </div>

    <div class="load-more">
        <button id="loadmore">加载更多</button>
    </div>
</div>

<script type="text/tmpl" id="subject-tmpl">
    <div class="movie-card-wrapper" data-movieid="{id}">
        <div class="movie-card">
            <div class="card-face card-front">
                <img src="${basePath}assets/img/movies/{id}.png"
                     onerror="this.onerror=null; this.src='${basePath}assets/img/movies/default.jpg'">
                <div class="card-border"></div>
                <div class="card-signature">智影随行</div>
            </div>
            <div class="card-face card-back">
                <div class="back-title">{title}</div>
                <div class="back-score">★ {rate}</div>
                <div class="back-desc">{desc}</div>
                <button class="back-play-btn" onclick="window.open('https://www.iqiyi.com/so/q_{title}', '_blank')">立即播放</button>
            </div>
        </div>
    </div>
</script>

<script type="text/tmpl" id="movie-tmpl">
    <li>
        <a value="{id}" onclick="$.post('${basePath}Customer/Description',{id:$(this).attr('value')},function(){location.href='${basePath}MovieDescription'})">
            <img src="{cover}" onerror="this.onerror=null; this.src='${basePath}assets/img/movies/default.jpg'">
            <div>
                <div>电影名称：{moviename}</div>
                <div>评分：{averating}</div>
            </div>
        </a>
    </li>
</script>

<script>
    $(function(){
        // ==============================================
        // 轮播Banner逻辑
        // ==============================================
        let currentIndex = 0;
        const videos = document.querySelectorAll('.banner-video');
        const contents = document.querySelectorAll('.banner-content');
        const dots = document.querySelectorAll('.banner-indicator');
        const totalSlides = videos.length;

        $(window).on('load', function() {
            videos[0].currentTime = 0;
            videos[0].play().catch(e => console.log('自动播放被拦截:', e));
        });

        setInterval(() => {
            goToSlide((currentIndex + 1) % totalSlides);
        }, 5000);

        dots.forEach(dot => {
            dot.addEventListener('click', () => {
                goToSlide(parseInt(dot.dataset.index));
            });
        });

        function goToSlide(index) {
            videos[currentIndex].pause();
            videos[currentIndex].currentTime = 0;

            videos.forEach(v => v.classList.remove('active'));
            contents.forEach(c => c.classList.remove('active'));
            dots.forEach(d => d.classList.remove('active'));

            videos[index].classList.add('active');
            contents[index].classList.add('active');
            dots[index].classList.add('active');

            videos[index].currentTime = 0;
            videos[index].play().catch(err => {
                console.log('视频播放失败:', err);
            });

            currentIndex = index;
        }

        // ==============================================
        // 光栅卡片翻转动画
        // ==============================================
        $(document).on('mouseenter', '.movie-card-wrapper', function() {
            $(this).find('.movie-card').addClass('flipped');
        }).on('mouseleave', '.movie-card-wrapper', function() {
            $(this).find('.movie-card').removeClass('flipped');
        });

        $(document).on('click', '.movie-card-wrapper', function(e) {
            if ($(e.target).hasClass('back-play-btn')) return;
            const movieId = $(this).data('movieid');
            $.post('${basePath}Customer/Description', {id: movieId}, function(){
                location.href='${basePath}MovieDescription';
            });
        });

        // ==============================================
        // 类型自动翻译
        // ==============================================
        function convertToChinese(){
            const typeMap = {
                "Action": "动作",
                "Adventure": "冒险",
                "Animation": "动画",
                "Children": "儿童",
                "Comedy": "喜剧",
                "Crime": "犯罪",
                "Documentary": "纪录片",
                "Drama": "剧情",
                "Fantasy": "奇幻",
                "Horror": "恐怖",
                "Musical": "音乐",
                "Mystery": "悬疑",
                "Romance": "爱情",
                "Sci-Fi": "科幻",
                "Thriller": "惊悚",
                "War": "战争",
                "Western": "西部"
            };

            $("#tags-list .tag-item").each(function(){
                const engStr = $(this).data("eng");
                if(!engStr || engStr === "全部") return;
                const engArr = engStr.split("|");
                const cnArr = engArr.map(eng => typeMap[eng] || eng);
                const cnStr = cnArr.join("·");
                $(this).text(cnStr);
            });
        }
        convertToChinese();

        // 格式化评分
        function changeTwoDecimal_f(x) {
            var f_x = parseFloat(x);
            return isNaN(f_x) ? 0 : f_x.toFixed(1);
        }

        // ==============================================
        // 分类点击切换
        // ==============================================
        $("#tags-list .tag-item").click(function () {
            $("#tags-list .tag-item").removeClass("active");
            $(this).addClass("active");
            $("#list").empty();
            var typeVal = $(this).attr("value");

            $.post("${basePath}typesortmovie", {
                molimit: 0,
                type: typeVal,
                sort: ""
            }, function (data) {
                if (data.status === 200 && data.data.length > 0) {
                    $.each(data.data, function (i, item) {
                        var html = $("#subject-tmpl").html();
                        html = html.replace(/{id}/g, item.movieid);
                        html = html.replace(/{title}/g, item.moviename);
                        html = html.replace(/{rate}/g, changeTwoDecimal_f(item.averating));
                        var desc = item.description ? item.description.substring(0, 200) + (item.description.length > 200 ? '...' : '') : '暂无简介';
                        html = html.replace(/{desc}/g, desc);
                        $("#list").append(html);
                    });
                } else {
                    $("#list").html("<p style='text-align:center;color:#999;grid-column:1/-1;'>暂无该类型影片</p>");
                }
            });
        });

        // ==============================================
        // 加载更多
        // ==============================================
        $("#loadmore").click(function () {
            $.post("${basePath}loadingmore", {
                molimit: $("#list .movie-card-wrapper").length,
                type: $("#tags-list .tag-item.active").attr("value")
            }, function (data) {
                if (data.status == 200 && data.data.length > 0) {
                    $.each(data.data, function (i, item) {
                        var html = $("#subject-tmpl").html();
                        html = html.replace(/{id}/g, item.movieid);
                        html = html.replace(/{title}/g, item.moviename);
                        html = html.replace(/{rate}/g, changeTwoDecimal_f(item.averating));
                        var desc = item.description ? item.description.substring(0, 200) + (item.description.length > 200 ? '...' : '') : '暂无简介';
                        html = html.replace(/{desc}/g, desc);
                        $("#list").append(html);
                    });
                } else {
                    alert("没有更多影片了");
                }
            });
        });

        // ==============================================
        // 搜索联想
        // ==============================================
        $("#inp-query").on("focus keyup", function () {
            const w = $(this).width() + 'px';
            $("#search-suggest").css({ width: w }).show();
            const kw = $(this).val().trim();

            if (kw.length === 0) {
                $("#search-result").empty();
                return;
            }

            $.post("${basePath}search", { search_text: kw }, function (data) {
                if (data.status === 200 && data.data.length) {
                    let html = "";
                    $.each(data.data, function (i, item) {
                        var realImg = "${basePath}assets/img/movies/" + item.movieid + ".png";
                        html += $("#movie-tmpl").html()
                            .replace(/{id}/g, item.movieid)
                            .replace(/{cover}/g, realImg)
                            .replace(/{moviename}/g, item.moviename)
                            .replace(/{averating}/g, changeTwoDecimal_f(item.averating));
                    });
                    $("#search-result").html(html);
                } else {
                    $("#search-result").html("<li style='padding:10px;color:#999;'>暂无相关结果</li>");
                }
            });
        });

        $(document).click(function(e){
            if(!$(e.target).closest(".search-box").length){
                $("#search-suggest").hide();
            }
        });

        // ==============================================
        // 关闭Banner
        // ==============================================
        $(".banner-close").click(function(){
            $(".banner").hide();
        });
    });
</script>
</body>
</html>