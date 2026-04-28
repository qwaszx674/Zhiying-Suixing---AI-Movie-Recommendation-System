<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>
<!--
  ================================================
  管理员登录页面
  ================================================
  功能：提供管理员账户登录界面

  @author whk
  ================================================
-->
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>管理员登录</title>

    <!-- 引入基础样式表 -->
    <link href="${pageContext.request.contextPath}/assets/css/bootstrap.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/assets/css/style-login.css" rel="stylesheet" type="text/css"/>
    <link href="${pageContext.request.contextPath}/assets/css/style.css" rel="stylesheet">

    <!-- Font Awesome 图标库 -->
    <link rel="stylesheet" href="https://cdn.bootcdn.net/ajax/libs/font-awesome/4.7.0/css/font-awesome.min.css">

    <!-- 全屏背景样式 -->
    <style>
        html, body {
            height: 100% !important;
            margin: 0 !important;
            padding: 0 !important;
        }
        /* 设置登录页面背景图 */
        body {
            background-image: url("${pageContext.request.contextPath}/assets/123img/bg.png") !important;
            background-repeat: no-repeat !important;
            background-position: center center !important;
            background-size: cover !important;
            background-attachment: fixed !important;
        }
    </style>
</head>

<body>

<div class="container" style="margin-top: 10%">
    <div class="row">
        <div class="col-md-offset-3 col-md-6">
            <form class="form-horizontal" id="logForm_mod">
                <span class="heading">管理员登录</span>

                <!-- 用户名输入框 -->
                <div class="form-group">
                    <input type="text" class="form-control" id="loginAdminname" placeholder="账号" name="adminname">
                    <i class="fa fa-user"></i>
                </div>

                <!-- 密码输入框 -->
                <div class="form-group help">
                    <input type="password" class="form-control" id="loginAdminpassword" placeholder="密 码" name="adminpassword">
                    <i class="fa fa-lock"></i>
                    <a href="#" class="fa fa-question-circle"></a>
                </div>

                <!-- 登录按钮 -->
                <div class="form-group">
                    <button id="login" type="button" class="btn btn-default" onclick="ADMINLOGIN.login()">登录</button>
                </div>
            </form>
        </div>
    </div>
</div>

<!-- 引入 JavaScript 库 -->
<script src="${pageContext.request.contextPath}/assets/js/jquery.js" type="text/javascript"></script>
<script src="${pageContext.request.contextPath}/assets/js/bootstrap.min.js" type="text/javascript"></script>

<script type="text/javascript">
    /**
     * 管理员登录对象
     */
    var ADMINLOGIN = {
        /**
         * 校验输入框内容
         * @returns {boolean} 是否通过验证
         */
        checkInput:function() {
            if(!$("#loginAdminname").val()) {
                alert("请输入账号！");
                return false;
            }
            if(!$("#loginAdminpassword").val()) {
                alert("请输入密码！");
                return false;
            }
            return true;
        },

        /**
         * 执行登录请求
         */
        doLogin:function() {
            $.ajax({
                type: "POST",
                url: "${pageContext.request.contextPath}/login",
                data: $("#logForm_mod").serialize(),
                dataType: "json",
                success: function(data){
                    console.log("登录响应:", data);
                    if (data.status == 200) {
                        alert("登录成功！");
                        location.href = "${pageContext.request.contextPath}/movieManage";
                    } else {
                        alert("登录失败：" + (data.msg || "账号或密码错误"));
                    }
                },
                error: function(xhr, status, error) {
                    alert("服务器异常，请稍后重试");
                }
            });
        },

        /**
         * 触发登录流程
         */
        login:function() {
            if (this.checkInput()) {
                this.doLogin();
            }
        }
    };
</script>
</body>
</html>