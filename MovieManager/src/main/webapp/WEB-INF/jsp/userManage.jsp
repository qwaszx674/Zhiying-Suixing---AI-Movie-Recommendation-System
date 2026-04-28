<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib prefix="dream" uri="http://dream.com/common/"%>
<%@ taglib prefix="shiro" uri="http://shiro.apache.org/tags" %>
<%
    String path = request.getContextPath();
    String basePath = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + path + "/";
%>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="utf-8">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>用户管理 | 电影后台管理系统</title>

    <link href="${pageContext.request.contextPath}/assets/css/bootstrap.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/assets/css/metisMenu.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/assets/css/dataTables.bootstrap.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/assets/css/sb-admin-2.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/assets/css/font-awesome.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/assets/css/boot-crm.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/assets/css/bootstrap-datetimepicker.min.css" rel="stylesheet">

    <style>
        body { background: #f5f7fa; font-family: "Microsoft YaHei"; }
        .page-header { border-left:4px solid #367fa9; padding-left:15px; color:#2c3b50; font-weight:600; }
        .panel { border-radius:8px; box-shadow:0 2px 10px rgba(0,0,0,0.05); border:none; }
        .panel-heading { background:linear-gradient(to right,#367fa9,#4a89c9) !important; color:#fff !important; }
        .table th { background:#f8f9fa; font-weight:600; }
        .table tbody tr:hover { background:#f1f7ff; }
        .btn { border-radius:4px; }
        .modal-content { border-radius:10px; box-shadow:0 5px 20px rgba(0,0,0,0.15); }
    </style>
</head>

<body>
<div id="wrapper">
    <nav class="navbar navbar-default navbar-static-top" style="margin-bottom:0">
        <div class="navbar-header">
            <a class="navbar-brand" href="${pageContext.request.contextPath}/movie/list"><i class="fa fa-film"></i> 电影后台管理系统</a>
        </div>
        <ul class="nav navbar-top-links navbar-right">
            <li class="dropdown">
                <a class="dropdown-toggle" data-toggle="dropdown"><i class="fa fa-user-circle"></i> 管理员 <i class="fa fa-caret-down"></i></a>
                <ul class="dropdown-menu dropdown-user">
                    <li><a href="${pageContext.request.contextPath}/logout"><i class="fa fa-sign-out"></i> 退出登录</a></li>
                </ul>
            </li>
        </ul>
        <div class="navbar-default sidebar">
            <div class="sidebar-nav navbar-collapse">
                <ul class="nav" id="side-menu">
                    <li><a href="${pageContext.request.contextPath}/movie/list"><i class="fa fa-film"></i> 电影管理</a></li>
                    <li><a href="${pageContext.request.contextPath}/user/list" class="active"><i class="fa fa-users"></i> 用户管理</a></li>
                    <shiro:hasRole name="admin">
                        <li><a href="${pageContext.request.contextPath}/admin/list"><i class="fa fa-user-secret"></i> 管理员管理</a></li>
                    </shiro:hasRole>
                </ul>
            </div>
        </div>
    </nav>

    <div id="page-wrapper">
        <div class="row">
            <div class="col-lg-12">
                <h1 class="page-header">用户管理</h1>
            </div>
        </div>

        <div class="panel panel-default">
            <div class="panel-body">
                <form class="form-inline" action="${pageContext.request.contextPath}/user/list" method="get">
                    <div class="form-group">
                        <label>用户名</label>
                        <input type="text" class="form-control" name="username" value="${searchUsername}" placeholder="输入用户名">
                    </div>
                    <button type="submit" class="btn btn-primary"><i class="fa fa-search"></i> 查询</button>
                    <a class="btn btn-success" data-toggle="modal" data-target="#userAddDialog"><i class="fa fa-plus"></i> 添加用户</a>
                </form>
            </div>
        </div>

        <div class="panel panel-default">
            <div class="panel-heading"><i class="fa fa-users"></i> 用户列表</div>
            <div class="panel-body">
                <table class="table table-hover table-striped">
                    <thead>
                    <tr>
                        <th>ID</th><th>用户名</th><th>邮箱</th><th>注册时间</th><th>上次登录</th><th>操作</th>
                    </tr>
                    </thead>
                    <tbody align="center">
                    <c:forEach items="${pageData.rows}" var="row">
                        <tr>
                            <td>${row.userid}</td>
                            <td>${row.username}</td>
                            <td>${row.email}</td>
                            <td>${row.registertime}</td>
                            <td>${row.lastlogintime}</td>
                            <td>
                                <button class="btn btn-sm btn-primary" onclick="editUser(${row.userid})" data-toggle="modal" data-target="#userEditDialog"><i class="fa fa-pencil"></i> 修改</button>
                                <button class="btn btn-sm btn-danger" onclick="deleteUser(${row.userid})"><i class="fa fa-trash"></i> 删除</button>
                            </td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty pageData.rows}">
                        <tr>
                            <td colspan="6" style="text-align:center; color:#999; padding:30px;">暂无数据</td>
                        </tr>
                    </c:if>
                    </tbody>
                </table>
                <div class="text-right">
                    <dream:page url="${pageContext.request.contextPath}/user/list" />
                </div>
            </div>
        </div>
    </div>
</div>

<!-- 用户修改弹窗 -->
<div class="modal fade" id="userEditDialog">
    <div class="modal-dialog">
        <div class="modal-content">
            <div class="modal-header">
                <button type="button" class="close" data-dismiss="modal">&times;</button>
                <h4 class="modal-title">修改用户信息</h4>
            </div>
            <div class="modal-body">
                <form id="edit_user_form" class="form-horizontal">
                    <input type="hidden" id="edit_userid" name="userid"/>
                    <div class="form-group"><label class="col-sm-2 control-label">用户名</label><div class="col-sm-10"><input type="text" class="form-control" id="edit_username" name="username"></div></div>
                    <div class="form-group"><label class="col-sm-2 control-label">密码</label><div class="col-sm-10"><input type="text" class="form-control" id="edit_password" name="password" readonly></div></div>
                    <div class="form-group"><label class="col-sm-2 control-label">邮箱</label><div class="col-sm-10"><input type="text" class="form-control" id="edit_email" name="email"></div></div>
                    <div class="form-group"><label class="col-sm-2 control-label">注册时间</label><div class="col-sm-10"><input class="form_datetime form-control" type="text" id="edit_registertime" name="registertime"></div></div>
                    <div class="form-group"><label class="col-sm-2 control-label">登录时间</label><div class="col-sm-10"><input class="form_datetime form-control" type="text" id="edit_lastlogintime" name="lastlogintime"></div></div>
                </form>
            </div>
            <div class="modal-footer">
                <button class="btn btn-default" data-dismiss="modal">取消</button>
                <button class="btn btn-primary" onclick="UPDATE.updateUser()">保存修改</button>
            </div>
        </div>
    </div>
</div>

<!-- 用户添加弹窗 -->
<div class="modal fade" id="userAddDialog">
    <div class="modal-dialog">
        <div class="modal-content">
            <div class="modal-header">
                <button type="button" class="close" data-dismiss="modal">&times;</button>
                <h4 class="modal-title">添加用户</h4>
            </div>
            <div class="modal-body">
                <form id="add_user_form" class="form-horizontal">
                    <div class="form-group"><label class="col-sm-2 control-label">用户名</label><div class="col-sm-10"><input type="text" class="form-control" id="add_username" name="username"></div></div>
                    <div class="form-group"><label class="col-sm-2 control-label">密码</label><div class="col-sm-10"><input type="text" class="form-control" id="add_password" name="password"></div></div>
                    <div class="form-group"><label class="col-sm-2 control-label">邮箱</label><div class="col-sm-10"><input type="text" class="form-control" id="add_email" name="email"></div></div>
                    <div class="form-group"><label class="col-sm-2 control-label">注册时间</label><div class="col-sm-10"><input class="form_datetime form-control" type="text" id="add_registertime" name="registertime"></div></div>
                    <div class="form-group"><label class="col-sm-2 control-label">登录时间</label><div class="col-sm-10"><input class="form_datetime form-control" type="text" id="add_lastlogintime" name="lastlogintime"></div></div>
                </form>
            </div>
            <div class="modal-footer">
                <button class="btn btn-default" data-dismiss="modal">取消</button>
                <button class="btn btn-success" onclick="ADDUSER.addUser()">确认添加</button>
            </div>
        </div>
    </div>
</div>

<script src="${pageContext.request.contextPath}/js/jquery.min.js"></script>
<script src="${pageContext.request.contextPath}/js/bootstrap.min.js"></script>
<script src="${pageContext.request.contextPath}/js/metisMenu.min.js"></script>
<script src="${pageContext.request.contextPath}/js/jquery.dataTables.min.js"></script>
<script src="${pageContext.request.contextPath}/js/dataTables.bootstrap.min.js"></script>
<script src="${pageContext.request.contextPath}/js/bootstrap-datetimepicker.js"></script>
<script src="${pageContext.request.contextPath}/js/sb-admin-2.js"></script>
<script src="${pageContext.request.contextPath}/js/common.js"></script>

<script>
    $(".form_datetime").datetimepicker({ format: 'yyyy-mm-dd', minView: "month", autoclose: 1 });

    function editUser(id) {
        $.get("${pageContext.request.contextPath}/user/edit", {userId:id}, function(data){
            $("#edit_userid").val(data.userid);
            $("#edit_username").val(data.username);
            $("#edit_password").val(data.password);
            $("#edit_email").val(data.email);
            $("#edit_registertime").val(data.registertime);
            $("#edit_lastlogintime").val(data.lastlogintime);
        });
    }

    var ADDUSER = {
        checkInput:function(){
            let reg=/^\w+@\w+\.(com|net|cn|org)$/;
            if(!$("#add_username").val()||$("#add_username").val().length<4||$("#add_username").val().length>10){alert("用户名4-10位");return false;}
            if(!$("#add_password").val()||$("#add_password").val().length<8||$("#add_password").val().length>16){alert("密码8-16位");return false;}
            if(!reg.test($("#add_email").val())){alert("邮箱格式错误");return false;}
            return true;
        },
        addUser:function(){
            if(this.checkInput()){
                $.post("${pageContext.request.contextPath}/user/add", $("#add_user_form").serialize(), function(){
                    alert("添加成功");
                    location.reload();
                });
            }
        }
    };

    var UPDATE = {
        checkInput:function(){
            let reg=/^\w+@\w+\.(com|net|cn|org)$/;
            if(!$("#edit_username").val()||$("#edit_username").val().length<4||$("#edit_username").val().length>10){alert("用户名4-10位");return false;}
            if(!reg.test($("#edit_email").val())){alert("邮箱格式错误");return false;}
            return true;
        },
        updateUser:function(){
            if(this.checkInput()){
                $.post("${pageContext.request.contextPath}/user/update", $("#edit_user_form").serialize(), function(){
                    alert("修改成功");
                    location.reload();
                });
            }
        }
    };

    function deleteUser(id){
        if(confirm("确定删除该用户？")){
            $.post("${pageContext.request.contextPath}/user/delete", {userId:id}, function(){
                alert("删除成功");
                location.reload();
            });
        }
    }
</script>
</body>
</html>