<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<c:set var="basePath" value="${pageContext.request.contextPath}/"/>
<!DOCTYPE html>
<html lang="zh" data-theme="light">

<head>
    <meta charset="utf-8"/>
    <title>个人中心 · 309工作室</title>
    <link rel="SHORTCUT ICON" href="${basePath}assets/img/knowU.jpg"/>
    <link rel="prefetch" href="${basePath}assets/img/user_cover_image.jpg"/>
    <script src="${basePath}assets/js/jquery.js"></script>
    <script src="${basePath}assets/js/bootstrap.min.js"></script>
    <script src="${basePath}assets/js/star-rating.min.js" type="text/javascript"></script>
    <link href="${basePath}assets/css/star-rating.css" media="all" rel="stylesheet" type="text/css"/>
    <link href="${basePath}assets/css/bootstrap.css" rel="stylesheet">
    <link href="${basePath}assets/css/SuggestList.css" rel="stylesheet" type="text/css">

    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: "Microsoft YaHei", sans-serif;
            background-color: #0a0a12 !important;
            color: #fff !important;
            overflow-x: hidden;
        }

        /* 导航栏统一暗黑风格 */
        .navbar {
            background: rgba(10, 10, 18, 0.9) !important;
            backdrop-filter: blur(12px);
            -webkit-backdrop-filter: blur(12px);
            border: none;
            border-bottom: 1px solid rgba(255,215,0,0.1);
            margin-bottom: 0;
            height: 60px;
        }
        .navbar-brand {
            color: #fff !important;
            font-weight: bold;
            text-shadow: 0 0 10px rgba(255,215,0,0.3);
            transition: all 0.2s;
            padding: 10px 15px;
        }
        .navbar-brand:hover {
            color: #ffd700 !important;
            text-shadow: 0 0 15px rgba(255,215,0,0.5);
        }
        .dream {
            color: rgba(255,255,255,0.8) !important;
            font-weight: 500;
            text-decoration: none;
            transition: all 0.2s;
            padding: 8px 12px;
        }
        .dream:hover {
            color: #ffd700 !important;
            text-shadow: 0 0 10px rgba(255,215,0,0.5);
        }
        .home-btn {
            color: #fff !important;
            padding: 8px 16px;
            border-radius: 20px;
            background: rgba(255,215,0,0.15);
            transition: all 0.2s;
            text-decoration: none;
            margin-right: 10px;
            font-weight: 500;
        }
        .home-btn:hover {
            background: rgba(255,215,0,0.3);
            color: #ffd700 !important;
        }
        .movie-btn {
            color: #fff !important;
            padding: 8px 16px;
            border-radius: 20px;
            background: rgba(255,215,0,0.15);
            transition: all 0.2s;
            text-decoration: none;
            margin-right: 10px;
            font-weight: 500;
        }
        .movie-btn:hover {
            background: rgba(255,215,0,0.3);
            color: #ffd700 !important;
        }

        /* 搜索框统一风格 */
        .search-box {
            flex: 1;
            max-width: 500px;
            position: relative;
            margin: 0 30px;
        }

        .search-input {
            width: 100%;
            height: 40px;
            border-radius: 20px;
            background: rgba(255, 255, 255, 0.15);
            border: 1px solid rgba(255, 255, 255, 0.1);
            color: #fff;
            padding: 0 45px 0 20px;
            outline: none;
            font-size: 16px;
            transition: all 0.3s;
        }

        .search-input:focus {
            border-color: #ffd700;
            box-shadow: 0 0 15px rgba(255, 215, 0, 0.3);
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

        /* 搜索建议框样式 */
        .suggest {
            position: absolute;
            top: 45px;
            left: 0;
            right: 0;
            background: rgba(26, 26, 58, 0.95);
            border: 1px solid rgba(255, 215, 0, 0.3);
            border-radius: 12px;
            max-height: 400px;
            overflow-y: auto;
            z-index: 10000;
            box-shadow: 0 10px 30px rgba(0, 0, 0, 0.5);
            display: none;
        }

        .suggest ul {
            list-style: none;
            margin: 0;
            padding: 0;
        }

        .suggest li {
            border-bottom: 1px solid rgba(255, 255, 255, 0.1);
            transition: background 0.3s;
        }

        .suggest li:last-child {
            border-bottom: none;
        }

        .suggest li:hover {
            background: rgba(255, 215, 0, 0.1);
        }

        /* 主体内容距离顶部 */
        .App-main {
            margin-top: 80px;
            padding: 0 20px;
        }

        /* 卡片风格 */
        .Card {
            background: rgba(15, 15, 30, 0.7) !important;
            backdrop-filter: blur(20px);
            border-radius: 16px;
            border: 1px solid rgba(255, 255, 255, 0.1);
            box-shadow: 0 10px 40px rgba(0, 0, 0, 0.4);
            overflow: hidden;
            margin-bottom: 25px;
        }

        /* 标签页样式 */
        .nav-tabs {
            border: none !important;
            background: rgba(255, 255, 255, 0.05);
            border-radius: 12px;
            padding: 5px;
            margin-bottom: 20px;
        }

        .nav-tabs > li {
            width: 33.333% !important;
            text-align: center;
        }

        .nav-tabs > li > a {
            color: rgba(255, 255, 255, 0.7) !important;
            border: none !important;
            border-radius: 8px;
            transition: all 0.3s;
            margin: 0 2px;
        }

        .nav-tabs > li.active > a {
            background: #ffd700 !important;
            color: #0a0a12 !important;
            font-weight: bold;
        }

        .nav-tabs > li > a:hover {
            background: rgba(255, 215, 0, 0.2);
            color: #ffd700 !important;
        }

        /* 列表项目 */
        .List-item {
            padding: 15px;
            border-bottom: 1px solid rgba(255, 255, 255, 0.1);
            transition: background 0.3s;
        }

        .List-item:hover {
            background: rgba(255, 255, 255, 0.05);
        }

        .List-headerText {
            color: #ffd700;
            font-weight: bold;
            font-size: 18px;
            padding: 15px 20px;
            margin: 0;
        }

        /* 文字颜色 */
        .pl2 a {
            color: #fff !important;
            font-weight: 500;
            font-size: 16px;
        }

        .pl {
            color: rgba(255, 255, 255, 0.6) !important;
            font-size: 13px;
        }

        .rating_nums {
            color: #ffd700;
            font-weight: bold;
        }

        /* 头像 */
        .Avatar {
            border: 3px solid rgba(255, 215, 0, 0.4);
            box-shadow: 0 0 20px rgba(255, 215, 0, 0.3);
        }

        /* 按钮 */
        .Button--blue {
            background: linear-gradient(135deg, #ffd700, #ffb800);
            border: none !important;
            color: #000 !important;
            font-weight: bold;
            border-radius: 20px;
            padding: 8px 20px;
            transition: all 0.3s;
        }

        .Button--blue:hover {
            transform: scale(1.05);
            box-shadow: 0 0 15px rgba(255, 215, 0, 0.4);
        }

        /* 右侧推荐 */
        .Profile-lightItem {
            display: flex;
            justify-content: space-between;
            padding: 12px 20px;
            color: #fff;
            border-bottom: 1px solid rgba(255, 255, 255, 0.1);
            transition: background 0.3s;
        }

        .Profile-lightItem:hover {
            background: rgba(255, 255, 255, 0.05);
            color: #ffd700;
            text-decoration: none;
        }

        .Profile-lightItemValue {
            color: #ffd700;
            font-weight: bold;
        }

        /* 空状态 */
        .empty-tip {
            text-align: center;
            color: #999;
            padding: 30px 0;
        }

        img[src*="assets/img"]:not([src='']):not([src^='data:']):not([src^='http']) {
            background: #222;
            min-height: 75px;
            object-fit: cover;
        }

        /* 滚动条 */
        ::-webkit-scrollbar {
            width: 6px;
        }

        ::-webkit-scrollbar-track {
            background: rgba(255, 255, 255, 0.05);
        }

        ::-webkit-scrollbar-thumb {
            background: #ffd700;
            border-radius: 3px;
        }
    </style>

    <script type="text/javascript">
        window.onload = function () {
            $("input[name='allstar']").rating({
                    showClear: false,
                    size: 'xs',
                    showCaption: false,
                    readonly: true
                }
            );
        }
    </script>
</head>

<body class="Entry-body">
<div id="root">
    <nav class="navbar navbar-default" role="navigation">
        <div style="display: flex; align-items: center; width: 100%; padding: 0 15px;">
            <a class="navbar-brand" href="${basePath}">智影随行</a>

            <a class="movie-btn" href="${basePath}" style="margin-right: 10px; margin-left: 20px;"> 首页 </a>
            <a class="movie-btn" href="${basePath}index" style="margin-right: 20px;">🎬 选电影</a>

            <div class="search-box" style="margin: 0 20px;">
                <input type="text" id="inp-query" class="search-input" placeholder="搜索电影、演员...">
                <button class="search-btn">🔍</button>
                <div class="suggest" id="search-suggest">
                    <ul id="search-result"></ul>
                </div>
            </div>

            <div style="margin-left: auto; display: flex; align-items: center; gap: 15px;">
                <c:if test="${sessionScope.user == null}">
                    <a class="dream" href="${basePath}page/register">注册</a>
                    <a class="dream" href="${basePath}page/login">登录</a>
                </c:if>

                <c:if test="${sessionScope.user != null}">
                    <a class="dream" href="${basePath}page/profile">${sessionScope.user.username}</a>
                    <a class="dream" href="${basePath}page/logout">退出</a>
                </c:if>
            </div>
        </div>
    </nav>

    <main role="main" class="App-main">
        <div>
            <div id="ProfileHeader" class="ProfileHeader">
                <div class="Card">
                    <div class="ProfileHeader-userCover">
                        <div class="UserCoverEditor">
                            <div>
                                <div class="UserCover">
                                    <div class="VagueImage UserCover-image">
                                        <img src="${basePath}assets/img/user_cover_image.jpg"
                                             onerror="this.src='${basePath}assets/img/user_cover_image.jpg'">
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>

                    <div class="ProfileHeader-wrapper">
                        <div class="ProfileHeader-main" style="margin-bottom: 0px;">
                            <div class="UserAvatarEditor ProfileHeader-avatar" style="top:-57px;margin-left: 20px;">
                                <div class="UserAvatar">
                                    <c:choose>
                                        <c:when test="${not empty sessionScope.user.avatar}">
                                            <img class="Avatar Avatar--large UserAvatar-inner" width="160" height="160"
                                                 src="${basePath}${sessionScope.user.avatar}"
                                                 onerror="this.src='${basePath}assets/img/user_avatar.jpg'"/>
                                        </c:when>
                                        <c:otherwise>
                                            <img class="Avatar Avatar--large UserAvatar-inner" width="160" height="160"
                                                 src="${basePath}assets/img/user_avatar.jpg"/>
                                        </c:otherwise>
                                    </c:choose>
                                </div>
                            </div>

                            <div class="ProfileHeader-content">
                                <div class="ProfileHeader-contentHead">
                                    <h1 class="ProfileHeader-title">
                                        <span class="ProfileHeader-name">${sessionScope.user.username}</span>
                                    </h1>
                                </div>

                                <div class="ProfileHeader-contentFooter">
                                    <div class="ProfileButtonGroup ProfileHeader-buttons" style="bottom: 30px;">
                                        <a href="#" class="Button Button--blue" data-toggle="modal" data-target="#userEditDialog" onclick="editUser(${sessionScope.user.userid})">
                                            编辑个人资料
                                        </a>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>

            <div class="Profile-main">
                <div class="Profile-mainColumn">
                    <div class="Card ProfileMain" id="ProfileMain">
                        <div class="ProfileMain-header">
                            <ul class="nav nav-tabs" role="tablist">
                                <li role="presentation" class="active"><a href="#film-info" data-toggle="tab">喜欢</a></li>
                                <li role="presentation"><a id="reviewsId" href="#reviews" data-toggle="tab">已评价</a></li>
                                <li role="presentation"><a href="#comments" data-toggle="tab">我的评论</a></li>
                            </ul>

                            <div class="tab-content">
                                <!-- 我喜欢的电影 -->
                                <div class="tab-pane fade active in" id="film-info">
                                    <div class="List-header">
                                        <h4 class="List-headerText">我喜欢的电影</h4>
                                    </div>
                                    <div>
                                        <c:if test="${empty sessionScope.movies}">
                                            <p class="empty-tip">你还没有收藏任何电影哦~</p>
                                        </c:if>
                                        <c:if test="${sessionScope.movies != null}">
                                            <c:forEach var="item" items="${sessionScope.movies}">
                                                <div class="List-item">
                                                    <table width="100%">
                                                        <tr class="item">
                                                            <td width="100" valign="top">
                                                                <a class="nbg" value="${item.movieid}" onclick='javascript:$.post("${basePath}Customer/Description",{id:$(this).attr("value")}, function (data) {
                                                                        if (data=="success") location.href = "${basePath}MovieDescription"})'>
                                                                    <img src="${basePath}assets/img/movies/${item.movieid}.png" width="75" alt="${item.moviename}"
                                                                         onerror="this.src='${basePath}assets/img/default_movie.png'"/>
                                                                </a>
                                                            </td>
                                                            <td valign="top">
                                                                <div class="pl2">
                                                                    <a value="${item.movieid}" onclick='javascript:$.post("${basePath}Customer/Description",{id:$(this).attr("value")}, function (data) {
                                                                            if (data=="success") location.href = "${basePath}MovieDescription"})'>
                                                                            ${item.moviename}
                                                                    </a>
                                                                    <p class="pl"><fmt:formatDate value="${item.showyear}" pattern="yyyy-MM-dd"/>上映</p>
                                                                    <p class="pl">导演：${item.director}</p>
                                                                    <div class="star clearfix">
                                                                        <span class="allstar40"></span>
                                                                        <span class="rating_nums">${item.averating}</span>
                                                                        <span class="pl">(${item.numrating}人评价)</span>
                                                                    </div>
                                                                </div>
                                                            </td>
                                                        </tr>
                                                    </table>
                                                </div>
                                            </c:forEach>
                                        </c:if>
                                    </div>
                                </div>

                                <!-- 已评价 -->
                                <div class="tab-pane fade" id="reviews">
                                    <div class="List-header">
                                        <h4 class="List-headerText">我评价过的电影</h4>
                                    </div>
                                    <div>
                                        <c:if test="${empty sessionScope.reviews}">
                                            <p class="empty-tip">你还没有评价任何电影哦~</p>
                                        </c:if>
                                        <c:if test="${sessionScope.reviews != null}">
                                            <c:forEach var="item" items="${sessionScope.reviews}">
                                                <div class="List-item">
                                                    <table width="100%">
                                                        <tr class="item">
                                                            <td width="100" valign="top">
                                                                <a value="${item.movieid}" onclick='javascript:$.post("${basePath}Customer/Description",{id:$(this).attr("value")}, function (data) {
                                                                        if (data=="success") location.href = "${basePath}MovieDescription"})'>
                                                                    <img src="${basePath}assets/img/movies/${item.movieid}.png" width="75"
                                                                         onerror="this.src='${basePath}assets/img/default_movie.png'"/>
                                                                </a>
                                                            </td>
                                                            <td valign="top">
                                                                <div class="pl2">
                                                                    <div><input name="allstar" value="${item.star}"></div>
                                                                    <div><b>你的评分:</b> <span>${item.star}分</span></div>
                                                                    <fmt:formatDate value="${item.reviewtime}" pattern="yyyy-MM-dd"/>
                                                                </div>
                                                            </td>
                                                        </tr>
                                                    </table>
                                                </div>
                                            </c:forEach>
                                        </c:if>
                                    </div>
                                </div>

                                <!-- 我的评论 ====================== 这里修复图片不显示 ====================== -->
                                <div class="tab-pane fade" id="comments">
                                    <div class="List-header">
                                        <h4 class="List-headerText">我发表的评论</h4>
                                    </div>
                                    <div>
                                        <c:if test="${empty sessionScope.userComments}">
                                            <p class="empty-tip">你还没有发表任何评论哦~</p>
                                        </c:if>
                                        <c:if test="${not empty sessionScope.userComments}">
                                            <c:forEach var="comment" items="${sessionScope.userComments}">
                                                <div class="List-item">
                                                    <table width="100%">
                                                        <tr class="item">
                                                            <td width="100" valign="top">
                                                                <img src="${basePath}assets/img/movies/${comment.movieId}.png" width="75"
                                                                     onerror="this.onerror=null;this.src='${basePath}assets/img/default_movie.png'"/>
                                                            </td>
                                                            <td valign="top">
                                                                <div class="pl2">
                                                                    <div style="font-size:14px; line-height:1.6; padding:5px 0; color:#fff;">
                                                                            ${comment.content}
                                                                    </div>
                                                                </div>
                                                            </td>
                                                        </tr>
                                                    </table>
                                                </div>
                                                <hr style="margin:10px 0; border-top:1px solid #333;">
                                            </c:forEach>
                                        </c:if>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>

                <div class="Profile-sideColumn">
                    <div class="Card">
                        <div class="Card-header Profile-sideColumnTitle">
                            <div class="Card-headerText" style="color:#ffd700; font-weight:bold;">推荐电影</div>
                        </div>
                    </div>
                    <div class="Profile-lightList">
                        <c:if test="${empty sessionScope.TopDefaultMovie}">
                            <p class="empty-tip">暂无推荐</p>
                        </c:if>
                        <c:if test="${sessionScope.TopDefaultMovie != null}">
                            <c:forEach var="item" items="${sessionScope.TopDefaultMovie}">
                                <a class="Profile-lightItem" onclick='javascript:$.post("${basePath}Customer/Description",{id:$(this).attr("value")}, function (data) {
                                        if (data=="success") location.href = "${basePath}MovieDescription"})' value="${item.movieid}">
                                    <span class="Profile-lightItemName">${item.moviename}</span>
                                    <span class="Profile-lightItemValue">${item.averating}分</span>
                                </a>
                            </c:forEach>
                        </c:if>
                    </div>
                </div>
            </div>
        </div>
    </main>
</div>

<!-- 编辑资料弹窗 -->
<div class="modal fade" id="userEditDialog" tabindex="-1" role="dialog">
    <div class="modal-dialog" role="document">
        <div class="modal-content" style="background:#151525; color:#fff; border-radius:12px;">
            <div class="modal-header">
                <button type="button" class="close" data-dismiss="modal" aria-label="Close" style="color:#fff;">
                    <span aria-hidden="true">&times;</span>
                </button>
                <h4 class="modal-title">修改用户信息</h4>
            </div>
            <div class="modal-body">
                <form class="form-horizontal" id="edit_user_form" enctype="multipart/form-data">
                    <div class="form-group">
                        <label class="col-sm-2 control-label">用户密码</label>
                        <div class="col-sm-10">
                            <input type="password" class="form-control" id="edit_password" name="password" style="background:#222; color:#fff; border:1px solid #444;">
                        </div>
                    </div>
                    <div class="form-group">
                        <label class="col-sm-2 control-label">用户邮箱</label>
                        <div class="col-sm-10">
                            <input type="text" class="form-control" id="edit_email" name="email" style="background:#222; color:#fff; border:1px solid #444;">
                        </div>
                    </div>
                    <div class="form-group">
                        <label class="col-sm-2 control-label">上传头像</label>
                        <div class="col-sm-10">
                            <input type="file" class="form-control" name="avatarFile" accept="image/*">
                        </div>
                    </div>
                </form>
            </div>
            <div class="modal-footer">
                <button type="button" class="btn btn-default" data-dismiss="modal">关闭</button>
                <button type="button" class="btn btn-primary" onclick="UPDATE.updateUser()">保存修改</button>
            </div>
        </div>
    </div>
</div>

<%--搜索--%>
<script>
    $("#inp-query").on("focus keyup", function () {
        const w = $(this).outerWidth() + 'px';
        $("#search-suggest").css({width: w}).show();
        const kw = $(this).val();
        if(kw.length === 0) {
            $("#search-result").empty();
            return;
        }
        $.post("${basePath}search", {search_text: kw}, function (data) {
            console.log('搜索结果:', data);
            if (data && data.status === 200 && data.data && data.data.length) {
                let html = "";
                $.each(data.data, function (i, item) {
                    html += $("#movie-tmpl").html()
                        .replace(/{id}/g, item.movieid)
                        .replace(/{cover}/g, item.picture || "${basePath}assets/img/default_movie.png")
                        .replace(/{moviename}/g, item.moviename)
                        .replace(/{averating}/g, item.averating || '暂无')
                        .replace(/{showyear}/g, item.showyear ? item.showyear.substring(0,10) : '未知')
                        .replace(/{director}/g, item.director || '未知');
                });
                $("#search-result").html(html);
            } else {
                $("#search-result").html("<li style='padding:10px;color:#999;'>暂无相关结果</li>");
            }
        }).fail(function(xhr, status, error) {
            console.error('搜索失败:', error);
            $("#search-result").html("<li style='padding:10px;color:#ff6b6b;'>搜索失败，请重试</li>");
        });
    });

    $(document).click(function(e){
        if(!$(e.target).closest(".search-box").length){
            $("#search-suggest").hide();
        }
    });
</script>

<%--搜索模板--%>
<script type="text/tmpl" id="movie-tmpl">
    <li style="background:#1a1a3a; border-bottom:1px solid #2a2a5a;">
      <div>
         <a value="{id}" style="display:flex; padding:10px; text-decoration:none;" onclick='javascript:$.post("${basePath}Customer/Description",{id:$(this).attr("value")}, function (data) {
            if (data=="success") location.href = "${basePath}MovieDescription"})'>
         <div>
            <img src="{cover}" style="width:80px;height:120px; object-fit:cover;" onerror="this.src='${basePath}assets/img/default_movie.png'">
         </div>
         <div style="padding:12px; color:#fff;">
            <span>&nbsp;&nbsp;&nbsp;&nbsp;电影名称：{moviename}</span><br>
            <span>&nbsp;&nbsp;&nbsp;&nbsp;上映时间:{showyear}</span><br>
            <span>&nbsp;&nbsp;&nbsp;&nbsp;导演：{director}</span><br>
            <span style="color:#ffd700;">&nbsp;&nbsp;&nbsp;&nbsp;评分：{averating}</span>
         </div>
       </a>
   </div>
</script>

<script>
    function dateFormat(date, format) {
        date = new Date(date);
        var o = {
            'M+': date.getMonth() + 1,
            'd+': date.getDate()
        };
        if (/(y+)/.test(format))
            format = format.replace(RegExp.$1, (date.getFullYear() + '').substr(4 - RegExp.$1.length));
        for (var k in o)
            if (new RegExp('(' + k + ')').test(format))
                format = format.replace(RegExp.$1, RegExp.$1.length == 1 ? o[k] : ('00' + o[k]).substr(('' + o[k]).length));
        return format;
    }
</script>

<script type="text/javascript">
    function editUser(id) {
        $.ajax({
            type: "get",
            url: "${basePath}user/edit.action",
            data: {"id": id},
            success: function (data) {
                $("#edit_email").val(data.email);
            }
        });
    }

    var UPDATE = {
        checkInput: function () {
            if ($("#edit_password").val()) {
                if ($("#edit_password").val().length < 6 || $("#edit_password").val().length > 12) {
                    alert("密码必须在6-12之间！");
                    return false;
                }
            }
            return true;
        },
        updateUs: function () {
            var formData = new FormData($("#edit_user_form")[0]);
            formData.append("userid", "${sessionScope.user.userid}");

            $.ajax({
                url: "${basePath}user/update.action",
                type: "post",
                data: formData,
                processData: false,
                contentType: false,
                success: function (data) {
                    alert("用户信息修改成功！");
                    window.location.href = "${basePath}page/profile?time=" + new Date().getTime();
                },
                error: function(){
                    alert("修改失败，请稍后重试！");
                }
            });
        },
        updateUser: function () {
            if (this.checkInput()) {
                this.updateUs();
            }
        }
    }
</script>
</body>
</html>