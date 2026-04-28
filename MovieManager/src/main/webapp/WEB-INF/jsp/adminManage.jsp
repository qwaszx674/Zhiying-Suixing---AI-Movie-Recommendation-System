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
    <title>管理员管理 | 电影后台管理系统</title>

    <link href="<%=basePath%>assets/css/bootstrap.min.css" rel="stylesheet">
    <link href="<%=basePath%>assets/css/metisMenu.min.css" rel="stylesheet">
    <link href="<%=basePath%>assets/css/dataTables.bootstrap.css" rel="stylesheet">
    <link href="<%=basePath%>assets/css/sb-admin-2.css" rel="stylesheet">
    <link href="<%=basePath%>assets/css/font-awesome.min.css" rel="stylesheet">
    <link href="<%=basePath%>assets/css/boot-crm.css" rel="stylesheet">

    <style>
        body { background: #f5f7fa; font-family: "Microsoft YaHei"; }
        .page-header { border-left: 4px solid #367fa9; padding-left: 15px; color: #2c3b50; font-weight: 600; }
        .panel { border-radius: 8px; box-shadow: 0 2px 10px rgba(0,0,0,0.05); border: none; }
        .panel-heading { background: linear-gradient(to right, #367fa9, #4a89c9) !important; color: #fff !important; border-top-left-radius:8px; border-top-right-radius:8px; }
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
                    <li><a href="${pageContext.request.contextPath}/user/list"><i class="fa fa-users"></i> 用户管理</a></li>
                    <shiro:hasRole name="admin">
                        <li><a href="${pageContext.request.contextPath}/admin/list" class="active"><i class="fa fa-user-secret"></i> 管理员管理</a></li>
                    </shiro:hasRole>
                </ul>
            </div>
        </div>
    </nav>

    <div id="page-wrapper">
        <div class="row">
            <div class="col-lg-12">
                <h1 class="page-header">管理员管理</h1>
            </div>
        </div>

        <div class="panel panel-default">
            <div class="panel-body">
                <form class="form-inline" action="${pageContext.request.contextPath}/admin/list" method="get">
                    <div class="form-group">
                        <label>用户名</label>
                        <input type="text" class="form-control" name="adminname" value="${searchAdminName}" placeholder="输入用户名">
                    </div>
                    <button type="submit" class="btn btn-primary"><i class="fa fa-search"></i> 查询</button>
                    <a class="btn btn-success" data-toggle="modal" data-target="#adminAddDialog"><i class="fa fa-plus"></i> 添加管理员</a>
                </form>
            </div>
        </div>

        <div class="panel panel-default">
            <div class="panel-heading"><i class="fa fa-list"></i> 管理员列表</div>
            <div class="panel-body">
                <table class="table table-hover table-striped">
                    <thead>
                    <tr>
                        <th>ID</th><th>用户名</th><th>密码</th><th>角色</th><th>操作</th>
                    </tr>
                    </thead>
                    <tbody align="center">
                    <c:forEach items="${pageData.rows}" var="row">
                        <tr>
                            <td>${row.adminid}</td>
                            <td>${row.adminname}</td>
                            <td>${row.adminpassword}</td>
                            <td>
                                <c:if test="${row.role == 0}"><span class="label label-danger">超级管理员</span></c:if>
                                <c:if test="${row.role == 1}"><span class="label label-primary">普通管理员</span></c:if>
                            </td>
                            <td>
                                <button class="btn btn-sm btn-primary" onclick="editAdmin(${row.adminid})" data-toggle="modal" data-target="#adminEditDialog"><i class="fa fa-pencil"></i> 修改</button>
                                <button class="btn btn-sm btn-danger" onclick="deleteAdmin(${row.adminid})"><i class="fa fa-trash"></i> 删除</button>
                            </td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty pageData.rows}">
                        <tr>
                            <td colspan="5" style="text-align:center; color:#999; padding:30px;">暂无数据</td>
                        </tr>
                    </c:if>
                    </tbody>
                </table>
                <div class="text-right">
                    <dream:page url="${pageContext.request.contextPath}/admin/list" />
                </div>
            </div>
        </div>
    </div>
</div>

<!-- 修改弹窗 -->
<div class="modal fade" id="adminEditDialog">
    <div class="modal-dialog">
        <div class="modal-content">
            <div class="modal-header">
                <button type="button" class="close" data-dismiss="modal">&times;</button>
                <h4 class="modal-title">修改管理员信息</h4>
            </div>
            <div class="modal-body">
                <form id="edit_admin_form" class="form-horizontal">
                    <input type="hidden" id="edit_adminid" name="adminid"/>
                    <div class="form-group">
                        <label class="col-sm-2 control-label">用户名</label>
                        <div class="col-sm-10">
                            <input type="text" class="form-control" id="edit_adminname" name="adminname" placeholder="6-12位">
                        </div>
                    </div>
                    <div class="form-group">
                        <label class="col-sm-2 control-label">密码</label>
                        <div class="col-sm-10">
                            <input type="text" class="form-control" id="edit_adminpassword" name="adminpassword" placeholder="6-12位">
                        </div>
                    </div>
                    <div class="form-group">
                        <label class="col-sm-2 control-label">角色</label>
                        <div class="col-sm-10">
                            <select class="form-control" id="edit_role" name="role">
                                <option value="0">超级管理员</option>
                                <option value="1">普通管理员</option>
                            </select>
                        </div>
                    </div>
                </form>
            </div>
            <div class="modal-footer">
                <button class="btn btn-default" data-dismiss="modal">取消</button>
                <button class="btn btn-primary" onclick="UPDATEADMIN.update()">保存修改</button>
            </div>
        </div>
    </div>
</div>

<!-- 添加弹窗 -->
<div class="modal fade" id="adminAddDialog">
    <div class="modal-dialog">
        <div class="modal-content">
            <div class="modal-header">
                <button type="button" class="close" data-dismiss="modal">&times;</button>
                <h4 class="modal-title">添加管理员</h4>
            </div>
            <div class="modal-body">
                <form id="add_admin_form" class="form-horizontal">
                    <div class="form-group">
                        <label class="col-sm-2 control-label">账号</label>
                        <div class="col-sm-10">
                            <input type="text" class="form-control" id="add_adminName" name="adminname" placeholder="6-12位">
                        </div>
                    </div>
                    <div class="form-group">
                        <label class="col-sm-2 control-label">密码</label>
                        <div class="col-sm-10">
                            <input type="password" class="form-control" id="add_adminPassword" name="adminpassword" placeholder="6-12位">
                        </div>
                    </div>
                </form>
            </div>
            <div class="modal-footer">
                <button class="btn btn-default" data-dismiss="modal">取消</button>
                <button class="btn btn-success" onclick="ADDADMIN.add()">确认添加</button>
            </div>
        </div>
    </div>
</div>

<script src="${pageContext.request.contextPath}/js/jquery.min.js"></script>
<script src="${pageContext.request.contextPath}/js/bootstrap.min.js"></script>
<script src="${pageContext.request.contextPath}/js/metisMenu.min.js"></script>
<script src="${pageContext.request.contextPath}/js/sb-admin-2.js"></script>
<script src="${pageContext.request.contextPath}/js/common.js"></script>

<script>
    function editAdmin(id) {
        $.get("${pageContext.request.contextPath}/admin/edit", {adminId:id}, function(data){
            $("#edit_adminid").val(data.adminid);
            $("#edit_adminname").val(data.adminname);
            $("#edit_adminpassword").val(data.adminpassword);
            $("#edit_role").val(data.role);
        });
    }

    var ADDADMIN = {
        checkInput:function(){
            let n=$("#add_adminName").val(),p=$("#add_adminPassword").val();
            if(!n||n.length<6||n.length>12){alert("账号6-12位");return false;}
            if(!p||p.length<6||p.length>12){alert("密码6-12位");return false;}
            return true;
        },
        add:function(){
            if(this.checkInput()){
                $.post("${pageContext.request.contextPath}/admin/add", $("#add_admin_form").serialize(), function(){
                    alert("添加成功");
                    location.reload();
                });
            }
        }
    };

    var UPDATEADMIN = {
        checkInput:function(){
            let n=$("#edit_adminname").val(),p=$("#edit_adminpassword").val(),r=$("#edit_role").val();
            if(!n||n.length<6||n.length>12){alert("账号6-12位");return false;}
            if(!p||p.length<6||p.length>12){alert("密码6-12位");return false;}
            if(r === "" || r === undefined){alert("请选择角色");return false;}
            return true;
        },
        update:function(){
            if(this.checkInput()){
                $.post("${pageContext.request.contextPath}/admin/update", $("#edit_admin_form").serialize(), function(){
                    alert("修改成功");
                    location.reload();
                });
            }
        }
    };

    function deleteAdmin(id){
        if(confirm("确定删除？")){
            $.post("${pageContext.request.contextPath}/admin/delete", {adminId:id}, function(){
                alert("删除成功");
                location.reload();
            });
        }
    }
</script>
</body>
</html>
