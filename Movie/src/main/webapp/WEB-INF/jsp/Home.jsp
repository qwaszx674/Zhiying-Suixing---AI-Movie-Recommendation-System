<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<c:set var="base" value="${pageContext.request.contextPath}"/>
<html>
<head>
    <title>智影随行 · 首页</title>
    <script src="${base}/assets/js/jquery.js"></script>
    <script src="${base}/assets/js/bootstrap.min.js"></script>
    <link rel="SHORTCUT ICON" href="${base}/assets/img/knowU.jpg"/>
    <link href="${base}/assets/css/bootstrap.css" rel="stylesheet">

    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }
        body {
            font-family: "Microsoft YaHei", sans-serif;
            background-color: #0a0a12;
            color: #fff;
            overflow-x: hidden;
        }

        /* ============== 顶部导航栏（电影质感优化） ============== */
        .top-nav {
            height: 60px;
            background: rgba(10, 10, 18, 0.85);
            backdrop-filter: blur(12px);
            -webkit-backdrop-filter: blur(12px);
            position: fixed;
            top: 0;
            left: 0;
            right: 0;
            z-index: 9999;
            display: flex;
            align-items: center;
            padding: 0 20px;
            border: none;
            box-shadow: 0 2px 20px rgba(0,0,0,0.5);
        }
        .logo {
            font-size: 20px;
            font-weight: bold;
            color: #fff;
            margin-right: 30px;
            text-shadow: 0 0 10px rgba(255,255,255,0.3);
        }
        .search-box {
            flex: 1;
            max-width: 500px;
            position: relative;
        }
        .search-input {
            width: 100%;
            height: 40px;
            border-radius: 20px;
            background: rgba(255, 255, 255, 0.15);
            border: 1px solid rgba(255,255,255,0.1);
            color: #fff;
            padding: 0 45px 0 20px;
            outline: none;
            font-size: 16px;
            transition: all 0.3s;
        }
        .search-input:focus {
            border-color: #ffd700;
            box-shadow: 0 0 15px rgba(255,215,0,0.3);
        }
        .search-input::placeholder {
            color: rgba(255, 255, 255, 0.6);
        }
        .search-btn {
            position: absolute;
            right: 0;
            top: 0;
            height: 40px;
            width: 45px;
            background: transparent;
            border: none;
            color: rgba(255, 255, 255, 0.6);
            cursor: pointer;
            font-size: 18px;
        }
        .top-right {
            display: flex;
            align-items: center;
            gap: 15px;
            margin-left: auto;
        }
        .top-right a {
            color: rgba(255, 255, 255, 0.8);
            text-decoration: none;
            font-size: 14px;
            transition: color 0.2s;
        }
        .top-right a:hover {
            color: #ffd700;
            text-shadow: 0 0 10px rgba(255,215,0,0.5);
        }
        .login-btn {
            background: linear-gradient(135deg, #ffd700, #ffb800);
            color: #0a0a12 !important;
            padding: 8px 20px;
            border-radius: 20px;
            font-weight: bold;
            border: none;
            transition: all 0.3s;
        }
        .login-btn:hover {
            transform: scale(1.05);
            box-shadow: 0 0 20px rgba(255,215,0,0.5);
        }

        /* ============== 星空背景容器（电影氛围拉满） ============== */
        .banner-container {
            width: 100vw;
            min-height: 100vh;
            position: relative;
            overflow: hidden;
            background: radial-gradient(ellipse at center, #1a1a3a 0%, #0a0a12 70%);
            padding-top: 80px;
            display: flex;
            flex-direction: column;
            align-items: center;
            justify-content: center;
        }

        /* ============== 布局容器：海报绝对居中 ============== */
        .main-content-row {
            display: flex;
            align-items: center;
            justify-content: center;
            gap: 80px;
            width: 100%;
            max-width: 1600px;
            padding: 0 60px;
            z-index: 10;
            margin-top: 80px;
            position: relative;
            pointer-events: none;
        }

        /* ============== 海报容器：剧中核心 ============== */
        .card-wrapper {
            position: relative;
            z-index: 20;
            perspective: 1500px;
            display: flex;
            flex-direction: column;
            align-items: center;
            transform: none;
            pointer-events: auto;
            flex-shrink: 0;
        }
        .card-container {
            width: 450px;
            height: 640px;
            position: relative;
            transform-style: preserve-3d;
            transition: transform 1.2s cubic-bezier(0.25, 0.46, 0.45, 0.94);
            cursor: pointer;
            box-shadow: 0 30px 100px rgba(0,0,0,0.8);
            z-index: 21;
            overflow: hidden;
        }
        .card-img {
            width: 100%;
            height: 100%;
            object-fit: cover;
            display: block;
        }
        .card-container.flipped {
            transform: rotateY(180deg);
        }

        /* ============== AI 对话框：精简小巧版 ============== */
        .ai-chat-container {
            width: 420px;
            height: 640px;
            background: rgba(15, 15, 30, 0.7) !important;
            backdrop-filter: blur(20px) saturate(180%);
            -webkit-backdrop-filter: blur(20px) saturate(180%);
            border-radius: 20px;
            border: 1px solid rgba(255, 255, 255, 0.15) !important;
            display: flex;
            flex-direction: column;
            box-shadow: 0 20px 50px rgba(0,0,0,0.5);
            overflow: hidden;
            transition: all 0.4s cubic-bezier(0.175, 0.885, 0.32, 1.275);
            position: relative;
            pointer-events: auto !important;
            flex-shrink: 0;
        }
        .ai-chat-container:hover {
            height: 660px;
            background: rgba(15, 15, 30, 0.85) !important;
            border-color: rgba(255, 215, 0, 0.4) !important;
            transform: translateY(-5px);
            box-shadow: 0 25px 60px rgba(0,0,0,0.6);
        }
        .chat-header {
            padding: 18px;
            background: rgba(255, 255, 255, 0.05);
            border-bottom: 1px solid rgba(255, 255, 255, 0.1);
            display: flex;
            align-items: center;
            gap: 12px;
        }
        .chat-header h3 {
            margin: 0;
            font-size: 18px;
            color: #fff;
            font-weight: bold;
        }
        .ai-avatar {
            width: 36px;
            height: 36px;
            font-size: 20px;
        }
        .chat-messages {
            flex: 1;
            padding: 15px;
            gap: 12px;
            overflow-y: auto;
            overflow-x: hidden;
            scroll-behavior: smooth;
            display: flex;
            flex-direction: column;
        }
        .chat-messages::-webkit-scrollbar {
            width: 6px;
        }
        .chat-messages::-webkit-scrollbar-track {
            background: rgba(255, 255, 255, 0.05);
            border-radius: 3px;
        }
        .chat-messages::-webkit-scrollbar-thumb {
            background: rgba(255, 215, 0, 0.5);
            border-radius: 3px;
        }
        .chat-messages::-webkit-scrollbar-thumb:hover {
            background: rgba(255, 215, 0, 0.8);
        }
        .message {
            font-size: 15px;
            padding: 12px 16px;
            margin-bottom: 12px;
            max-width: 85%;
            word-wrap: break-word;
            line-height: 1.6;
        }
        .message.user {
            background: linear-gradient(135deg, #ffd700, #ffb800);
            color: #0a0a12;
            border-radius: 16px 16px 4px 16px;
            align-self: flex-end;
            margin-left: auto;
        }
        .message.ai {
            background: rgba(255, 255, 255, 0.1);
            color: #ffffff;
            border-radius: 16px 16px 16px 4px;
            align-self: flex-start;
            border: 1px solid rgba(255, 255, 255, 0.1);
        }
        .chat-input-area {
            padding: 12px;
            gap: 8px;
            display: flex;
            align-items: center;
        }
        .chat-input {
            padding: 8px 12px;
            font-size: 13px;
        }
        .send-btn {
            width: 36px;
            height: 36px;
        }
        /* 缩小快速标签 */
        .q-tag {
            padding: 3px 10px;
            font-size: 11px;
        }
        .chat-input {
            flex: 1;
            background: rgba(0, 0, 0, 0.4) !important;
            border: 1px solid rgba(255, 255, 255, 0.2) !important;
            border-radius: 12px;
            padding: 12px 18px;
            color: #ffffff !important;
            outline: none;
            transition: all 0.3s;
            font-size: 16px;
        }
        .chat-input::placeholder {
            color: rgba(255, 255, 255, 0.5);
        }
        .send-btn {
            background: linear-gradient(135deg, #ffd700, #ffb800) !important;
            color: #0a0a12 !important;
            border: none;
            width: 48px;
            height: 48px;
            border-radius: 12px;
            cursor: pointer;
            display: flex;
            align-items: center;
            justify-content: center;
            transition: all 0.3s;
            box-shadow: 0 4px 15px rgba(255,215,0,0.3);
        }
        .send-btn:hover {
            transform: scale(1.1);
            filter: brightness(1.1);
        }

        /* ============== 底部切换栏：居中对齐 ============== */
        .banner-thumbs {
            position: relative;
            z-index: 2;
            display: flex;
            gap: 25px;
            align-items: center;
            margin-top: 60px;
            justify-content: center;
            width: 100%;
        }
        .thumb-item {
            width: 140px;
            height: 200px;
            border-radius: 12px;
            overflow: hidden;
            cursor: pointer;
            transition: all 0.4s cubic-bezier(0.175, 0.885, 0.32, 1.275);
            opacity: 0.5;
            border: 2px solid transparent;
            box-shadow: 0 8px 25px rgba(0,0,0,0.4);
        }
        .thumb-item.active {
            opacity: 1;
            border-color: #ffd700;
            transform: scale(1.12) translateY(-8px);
            box-shadow: 0 15px 35px rgba(255,215,0,0.3);
        }

        /* ============== 统计栏：居中对齐 ============== */
        .stats-bar {
            display: flex;
            gap: 100px;
            margin-top: 60px;
            z-index: 2;
            justify-content: center;
            width: 100%;
        }
        .stat-item div:first-child {
            font-size: 40px !important;
            text-shadow: 0 0 20px rgba(255,215,0,0.4);
        }
        .stat-item div:last-child {
            font-size: 15px !important;
            letter-spacing: 2px !important;
        }

        /* 这里的 dot 动画用于等待 AI 回复 */
        .typing {
            display: flex;
            gap: 4px;
            padding: 5px 10px;
        }
        .dot {
            width: 6px;
            height: 6px;
            background: #ffd700;
            border-radius: 50%;
            animation: bounce 1.4s infinite ease-in-out both;
        }
        .dot:nth-child(1) { animation-delay: -0.32s; }
        .dot:nth-child(2) { animation-delay: -0.16s; }
        /* ============== 其他装饰组件 ============== */
        .q-tag {
            background: rgba(255, 215, 0, 0.1);
            color: rgba(255, 215, 0, 0.8);
            border: 1px solid rgba(255, 215, 0, 0.2);
            padding: 6px 14px;
            border-radius: 20px;
            font-size: 14px;
            cursor: pointer;
            transition: all 0.3s;
        }
        .q-tag:hover {
            background: rgba(255, 215, 0, 0.3);
            transform: translateY(-2px);
            color: #ffd700;
        }
        .stat-item {
            transition: transform 0.3s;
        }
        .stat-item:hover {
            transform: translateY(-5px);
        }
        /* 星空动画背景 */
        .banner-container::before {
            content: '';
            position: absolute;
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
            z-index: 0;
        }
        @keyframes twinkle {
            0% { opacity: 0.3; }
            100% { opacity: 0.8; }
        }

        /* ============== 立即播放按钮（电影质感优化） ============== */
        .play-btn {
            background: linear-gradient(135deg, #ffd700, #ffb800);
            color: #0a0a12;
            border: none;
            padding: 16px 40px;
            border-radius: 30px;
            font-size: 18px;
            font-weight: bold;
            cursor: pointer;
            display: flex;
            align-items: center;
            gap: 10px;
            transition: all 0.3s;
            z-index: 5;
            box-shadow: 0 10px 30px rgba(255,215,0,0.4);
            margin-top: 25px;
        }
        .play-btn:hover {
            transform: scale(1.08);
            box-shadow: 0 15px 40px rgba(255,215,0,0.6);
        }

        /* ============== 底部小图切换栏（电影质感优化） ============== */
        .banner-thumbs {
            position: relative;
            z-index: 2;
            display: flex;
            gap: 15px;
            align-items: center;
            margin-top: 30px;
        }
        .thumb-item {
            width: 100px;
            height: 150px;
            border-radius: 8px;
            overflow: hidden;
            cursor: pointer;
            transition: all 0.3s;
            opacity: 0.6;
            border: 2px solid transparent;
            box-shadow: 0 5px 15px rgba(0,0,0,0.3);
        }
        .thumb-item.active {
            opacity: 1;
            border-color: #ffd700;
            transform: scale(1.1);
            box-shadow: 0 0 20px rgba(255,215,0,0.5);
        }
        .thumb-item:hover {
            opacity: 1;
            transform: scale(1.05);
        }
        .thumb-item img {
            width: 100%;
            height: 100%;
            object-fit: cover;
        }
        .thumb-arrow {
            background: rgba(255, 215, 0, 0.2);
            border: 1px solid rgba(255,215,0,0.3);
            color: #ffd700;
            width: 45px;
            height: 45px;
            border-radius: 50%;
            display: flex;
            align-items: center;
            justify-content: center;
            cursor: pointer;
            transition: all 0.3s;
            font-size: 18px;
        }
        .thumb-arrow:hover {
            background: rgba(255,215,0,0.3);
            transform: scale(1.1);
            box-shadow: 0 0 15px rgba(255,215,0,0.5);
        }

        /* ============== 搜索联想（电影质感优化） ============== */
        .suggest {
            position: absolute;
            top: 45px;
            left: 0;
            width: 100%;
            background: #1a1a3a;
            border-radius: 8px;
            box-shadow: 0 5px 20px rgba(0,0,0,0.5);
            z-index: 9999;
            max-height: 400px;
            overflow-y: auto;
            display: none;
            border: 1px solid rgba(255,215,0,0.2);
        }
        #search-result {
            list-style: none;
            padding: 0;
            margin: 0;
        }
        #search-result li {
            padding: 10px 15px;
            border-bottom: 1px solid #2a2a5a;
            cursor: pointer;
            transition: background 0.2s;
        }
        #search-result li:hover {
            background: #2a2a5a;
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
            background: #ffd700;
            border-radius: 3px;
        }
    </style>
</head>
<body>

<!-- ============== 顶部导航栏 ============== -->
<div class="top-nav">
    <div class="logo">智影随行</div>
    <div class="search-box">
        <input type="text" id="inp-query" class="search-input" placeholder="搜索电影、演员...">
<%--        <button class="search-btn">🔍</button>--%>
        <div class="suggest" id="search-suggest">
            <ul id="search-result"></ul>
        </div>
    </div>
    <div class="top-right">
        <a href="${base}/page/index" style="color:#fff; font-size:16px; font-weight:500; padding:10px 20px; border-radius:50px; background:rgba(255,215,0,0.15); backdrop-filter:blur(10px); transition:all 0.2s; text-decoration:none; margin-right:20px; display:inline-flex; align-items:center; gap:6px;">
            🎬 选电影
        </a>
        <c:choose>
            <c:when test="${empty sessionScope.user}">
                <a href="${base}/page/login" class="login-btn">登录</a>
            </c:when>
            <c:otherwise>
                <a href="${base}/page/profile" style="color:rgba(255,255,255,0.8); text-decoration:none; font-size:14px;">${sessionScope.user.username}</a>
                <a href="${base}/page/logout" style="color:rgba(255,255,255,0.8); text-decoration:none; font-size:14px;">退出</a>
            </c:otherwise>
        </c:choose>
    </div>
</div>

<!-- ============== 光栅卡轮播区（电影推荐质感） ============== -->
<div class="banner-container" id="bannerContainer">
    <div class="main-content-row">
        <!-- 光栅卡主体 -->
        <div class="card-wrapper">
            <div class="card-container" id="cardContainer">
                <!-- 卡背 -->
                <div class="card-face card-back"></div>
                <!-- 卡面 -->
                <div class="card-face card-front">
                    <img class="card-img" id="cardImg" src="${base}${sessionScope.TopDefaultMovie[0].backpost}" alt="电影海报">
                    <div class="card-border"></div>
                    <!-- 卡面信息（完整电影介绍） -->
                    <div class="card-info">
                        <div class="card-title" id="cardTitle">${sessionScope.TopDefaultMovie[0].moviename}</div>
                        <div class="card-meta">
                            <span>★ ${sessionScope.TopDefaultMovie[0].averating}</span>
                            <span>${sessionScope.TopDefaultMovie[0].typelist}</span>
                            <span>导演：${sessionScope.TopDefaultMovie[0].director}</span>
                        </div>
                        <div class="card-desc" id="cardDesc">${sessionScope.TopDefaultMovie[0].description}</div>
                    </div>
                    <!-- 签名底纹 -->
                    <div class="card-signature">智影随行</div>
                </div>
            </div>
            <!-- 立即播放按钮 -->
            <button class="play-btn" id="playBtn" data-mid="${sessionScope.TopDefaultMovie[0].movieid}">
                ▶ 立即播放
            </button>
        </div>

        <!-- AI 对话框 -->
        <div class="ai-chat-container">
            <div class="chat-header">
                <div class="ai-avatar">✨</div>
                <h3>豆包 AI 影评助理</h3>
            </div>
            <div class="chat-messages" id="chatMessages">
                <div class="message ai">
                    你好！我是豆包 AI 影评助理。关于这部电影《${sessionScope.TopDefaultMovie[0].moviename}》，你想聊点什么吗？或者让我为你推荐其他电影？
                </div>
            </div>
            <div class="chat-input-area">
                <input type="text" id="chatInput" class="chat-input" placeholder="输入您的问题...">
                <button class="send-btn" id="sendBtn">
                    <span class="glyphicon glyphicon-send"></span>
                </button>
            </div>
            <!-- 新增：快速建议标签 -->
            <div class="quick-tags" style="padding: 0 15px 15px; display: flex; gap: 6px; flex-wrap: wrap;">
                <span class="q-tag" onclick="setChatInput('推荐几部剧情片')">🎭 剧情</span>
                <span class="q-tag" onclick="setChatInput('推荐爱情电影')">❤️ 爱情</span>
                <span class="q-tag" onclick="setChatInput('有哪些高分喜剧？')">😂 喜剧</span>
                <span class="q-tag" onclick="setChatInput('想看悬疑片')">🧠 悬疑</span>
                <span class="q-tag" onclick="setChatInput('推荐动作电影')">💥 动作</span>
                <span class="q-tag" onclick="setChatInput('推荐动画电影')">🎨 动画</span>
            </div>
        </div>
    </div>

    <!-- 新增：平台数据统计栏 -->
    <div class="stats-bar">
        <div class="stat-item" style="text-align: center;">
            <div style="font-size: 32px; font-weight: bold; color: #ffd700;">12,400+</div>
            <div style="font-size: 13px; color: rgba(255,255,255,0.5); text-transform: uppercase; letter-spacing: 1px;">精品片源</div>
        </div>
        <div class="stat-item" style="text-align: center;">
            <div style="font-size: 32px; font-weight: bold; color: #ffd700;">850,000+</div>
            <div style="font-size: 13px; color: rgba(255,255,255,0.5); text-transform: uppercase; letter-spacing: 1px;">影迷评价</div>
        </div>
        <div class="stat-item" style="text-align: center;">
            <div style="font-size: 32px; font-weight: bold; color: #ffd700;">4.9/5.0</div>
            <div style="font-size: 13px; color: rgba(255,255,255,0.5); text-transform: uppercase; letter-spacing: 1px;">好评率</div>
        </div>
    </div>

    <!-- 底部小图切换栏 -->
    <div class="banner-thumbs">
        <div class="thumb-arrow" id="preThumb">
            <span class="glyphicon glyphicon-chevron-left"></span>
        </div>
        <c:forEach var="item" items="${sessionScope.TopDefaultMovie}" varStatus="i">
            <div class="thumb-item ${i.index == 0 ? 'active' : ''}" data-index="${i.index}">
                <img src="${base}${item.picture}" alt="${item.moviename}">
            </div>
        </c:forEach>
        <div class="thumb-arrow" id="nextThumb">
            <span class="glyphicon glyphicon-chevron-right"></span>
        </div>
    </div>
</div>

<script type="text/tmpl" id="movie-tmpl">
    <li>
        <a value="{id}" onclick='javascript:$.post("${base}/Customer/Description",{id:$(this).attr("value")}, function (data) {
            if (data=="success") { location.href = "${base}/MovieDescription"; }
        })'>
            <img src="{cover}" style="width:50px;height:70px">
            <div>
                <div>{moviename}</div>
                <div style="color:#ffd600;">★ {averating}</div>
            </div>
        </a>
    </li>
</script>

<script>
    $(function(){
        // 电影数据（完全保留原后端逻辑）
        const movies = [
            <c:forEach var="item" items="${sessionScope.TopDefaultMovie}" varStatus="i">
            {
                id: ${item.movieid},
                name: "${item.moviename}",
                score: "${item.averating}",
                desc: "${item.description}",
                director: "${item.director}",
                type: "${item.typelist}",
                bg: "${base}${item.backpost}",
                cover: "${base}${item.picture}"
            }${i.last ? '' : ','}
            </c:forEach>
        ];
        let currentIndex = 0;
        const total = movies.length;
        const cardContainer = document.getElementById("cardContainer");

        // 抽卡翻转动画
        function flipCard() {
            cardContainer.classList.add("flipped");
            setTimeout(() => {
                cardContainer.classList.remove("flipped");
            }, 600);
        }

        // 更新光栅卡内容（完整电影介绍）
        function updateBanner(index) {
            var movie = movies[index];
            // 触发翻转动画
            flipCard();
            // 延迟更新内容，配合动画
            setTimeout(() => {
                // 更新海报
                document.getElementById("cardImg").src = movie.bg;
                // 更新标题
                document.getElementById("cardTitle").innerHTML = movie.name;
                // 更新元信息
                document.querySelector(".card-meta").innerHTML = "<span>★ " + movie.score + "</span><span>" + movie.type + "</span><span>导演：" + movie.director + "</span>";
                // 更新描述
                document.getElementById("cardDesc").innerHTML = movie.desc;
                // 更新播放按钮
                document.getElementById("playBtn").setAttribute("data-mid", movie.id);
                // 更新小图高亮
                var thumbs = document.getElementsByClassName("thumb-item");
                for (var i = 0; i < thumbs.length; i++) {
                    thumbs[i].className = thumbs[i].className.replace(" active", "");
                }
                thumbs[index].className += " active";
                currentIndex = index;
            }, 300);
        }

        // 下一个
        $("#nextThumb").click(function(){
            const nextIndex = (currentIndex + 1) % total;
            updateBanner(nextIndex);
        });

        // 上一个
        $("#preThumb").click(function(){
            const prevIndex = (currentIndex - 1 + total) % total;
            updateBanner(prevIndex);
        });

        // 点击小图切换
        $(".thumb-item").click(function(){
            const index = $(this).data("index");
            updateBanner(index);
        });

        // 自动轮播（带翻转动画）
        setInterval(function(){
            const nextIndex = (currentIndex + 1) % total;
            updateBanner(nextIndex);
        }, 8000);

        // 点击卡片手动翻牌
        $("#cardContainer").click(function(){
            flipCard();
        });

        // 播放按钮点击（完全保留原逻辑）
        $("#playBtn").click(function(){
            const mid = $(this).attr("data-mid");
            $.post("${base}/Customer/Description", {id: mid}, function(data){
                if(data === "success") {
                    location.href = "${base}/MovieDescription";
                }
            });
        });

        // ============== 搜索联想（完全保留原逻辑） ==============
        $("#inp-query").on("focus keyup", function () {
            const w = $(this).width() + 'px';
            $("#search-suggest").css({width: w}).show();
            const kw = $(this).val();
            if(kw.length === 0) {
                $("#search-result").empty();
                return;
            }
            $.post("${base}/search", {search_text: kw}, function (data) {
                if (data.status === 200 && data.data.length) {
                    let html = "";
                    $.each(data.data, function (i, item) {
                        html += $("#movie-tmpl").html()
                            .replace(/{id}/g, item.movieid)
                            .replace(/{cover}/g, item.picture || "${base}/assets/img/movies/default.jpg")
                            .replace(/{moviename}/g, item.moviename)
                            .replace(/{averating}/g, item.averating);
                    });
                    $("#search-result").html(html);
                // } else {
                //     $("#search-result").html("<li style='padding:10px;color:#999;'>暂无相关结果</li>");
                }
            });
        });

        // 点击其他区域隐藏搜索联想
        $(document).click(function(e){
            if(!$(e.target).closest(".search-box").length){
                $("#search-suggest").hide();
            }
        });

        // ============== AI 对话功能实现 ==============
        console.log("AI Chat initializing...");
        var $chatMessages = $('#chatMessages');
        var $chatInput = $('#chatInput');
        var $sendBtn = $('#sendBtn');

        if ($chatMessages.length === 0 || $chatInput.length === 0 || $sendBtn.length === 0) {
            console.error("Chat elements not found!");
        } else {
            console.log("Chat elements found successfully.");
        }

        var messageHistory = [
            { role: "system", content: "你是一个专业的电影影评助理，名叫豆包。你对电影有深刻的见解，说话幽默风趣，能根据用户的兴趣推荐电影并进行深度交流。" }
        ];

        function addMessage(content, role) {
            var msgDiv = $('<div class="message ' + role + '"></div>');
            msgDiv.text(content);
            $chatMessages.append(msgDiv);
            $chatMessages.scrollTop($chatMessages[0].scrollHeight);

            if (role !== 'system') {
                messageHistory.push({ role: role === 'ai' ? 'assistant' : 'user', content: content });
            }
        }

        function showTyping() {
            var typingDiv = $('<div class="message ai typing-container" id="typingIndicator"></div>');
            typingDiv.html('<div class="typing"><div class="dot"></div><div class="dot"></div><div class="dot"></div></div>');
            $chatMessages.append(typingDiv);
            $chatMessages.scrollTop($chatMessages[0].scrollHeight);
        }

        function hideTyping() {
            $('#typingIndicator').remove();
        }

        function sendMessage() {
            var text = $chatInput.val().trim();
            if (!text) return;

            console.log("Sending message:", text);
            addMessage(text, 'user');
            $chatInput.val('');
            showTyping();

            $.ajax({
                url: 'http://localhost:8000/chat',
                type: 'POST',
                contentType: 'application/json',
                data: JSON.stringify({ messages: messageHistory }),
                success: function(data) {
                    hideTyping();
                    if (data.status === 'success') {
                        addMessage(data.content, 'ai');
                    } else {
                        addMessage('抱歉，我暂时无法连接到大脑，请稍后再试。', 'ai');
                    }
                },
                error: function(xhr, status, error) {
                    console.error('Chat Error:', status, error);
                    hideTyping();
                    addMessage('网络连接失败，请确保 AI 服务已启动 (http://localhost:8005)。', 'ai');
                }
            });
        }

        $sendBtn.on('click', function(e) {
            e.preventDefault();
            sendMessage();
        });

        $chatInput.on('keypress', function(e) {
            if (e.which === 13) { // Enter key
                e.preventDefault();
                sendMessage();
            }
        });

        // 快速建议点击
        window.setChatInput = function(text) {
            $chatInput.val(text);
            $chatInput.focus();
        };
    });
</script>
</body>
</html>