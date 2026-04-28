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
    <title>电影管理 | 电影后台管理系统</title>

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
                    <li><a href="${pageContext.request.contextPath}/movie/list" class="active"><i class="fa fa-film"></i> 电影管理</a></li>
                    <li><a href="${pageContext.request.contextPath}/user/list"><i class="fa fa-users"></i> 用户管理</a></li>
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
                <h1 class="page-header">电影管理</h1>
            </div>
        </div>

        <div class="panel panel-default">
            <div class="panel-body">
                <form class="form-inline" action="${pageContext.request.contextPath}/movie/list" method="get">
                    <div class="form-group">
                        <label>电影名称</label>
                        <input type="text" class="form-control" name="movieName" value="${searchMovieName}" placeholder="电影名">
                    </div>
                    <div class="form-group">
                        <label>电影类型</label>
                        <select class="form-control" name="categoryId">
                            <option value="0">--请选择--</option>
                            <c:forEach items="${categoryList}" var="ca">
                                <option value="${ca.categoryid}" <c:if test="${ca.categoryid == searchCategoryId}">selected</c:if>>${ca.category}</option>
                            </c:forEach>
                        </select>
                    </div>
                    <button type="submit" class="btn btn-primary"><i class="fa fa-search"></i> 查询</button>
                    <a class="btn btn-success" data-toggle="modal" data-target="#movieAddDialog"><i class="fa fa-plus"></i> 添加电影</a>
                </form>
            </div>
        </div>

        <div class="panel panel-default">
            <div class="panel-heading"><i class="fa fa-film"></i> 电影列表</div>
            <div class="panel-body">
                <table class="table table-hover table-striped">
                    <thead>
                    <tr>
                        <th>ID</th><th>电影名</th><th>上映年份</th><th>类型</th><th>导演</th><th>评分</th><th>评价人数</th><th>海报</th><th>操作</th>
                    </tr>
                    </thead>
                    <tbody align="center">
                    <c:forEach items="${pageData.rows}" var="row">
                        <tr>
                            <td>${row.movieid}</td>
                            <td>${row.moviename}</td>
                            <td>${row.showyear}</td>
                            <td>${row.categoryname}</td>
                            <td>${row.director}</td>
                            <td>${row.averating}</td>
                            <td>${row.numrating}</td>
                            <td><img src="${row.picture}" style="max-width:60px;max-height:80px;" onerror="this.src='${pageContext.request.contextPath}/assets/img/default.png'"></td>
                            <td>
                                <button class="btn btn-sm btn-primary" onclick="editMovie(${row.movieid})" data-toggle="modal" data-target="#movieEditDialog"><i class="fa fa-pencil"></i> 修改</button>
                                <button class="btn btn-sm btn-danger" onclick="deleteMovie(${row.movieid})"><i class="fa fa-trash"></i> 删除</button>
                            </td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty pageData.rows}">
                        <tr>
                            <td colspan="9" style="text-align:center; color:#999; padding:30px;">暂无数据</td>
                        </tr>
                    </c:if>
                    </tbody>
                </table>
                <div class="text-right">
                    <dream:page url="${pageContext.request.contextPath}/movie/list" />
                </div>
            </div>
        </div>
    </div>
</div>

<!-- 电影修改弹窗 -->
<div class="modal fade" id="movieEditDialog">
    <div class="modal-dialog modal-lg">
        <div class="modal-content">
            <div class="modal-header">
                <button type="button" class="close" data-dismiss="modal">&times;</button>
                <h4 class="modal-title">修改电影信息</h4>
            </div>
            <div class="modal-body">
                <form id="edit_movie_form" class="form-horizontal">
                    <input type="hidden" id="edit_movieid" name="movieid"/>
                    <div class="form-group"><label class="col-sm-2 control-label">电影名称</label><div class="col-sm-10"><input type="text" class="form-control" id="edit_movieName" name="moviename"></div></div>
                    <div class="form-group"><label class="col-sm-2 control-label">上映年份</label><div class="col-sm-10"><input class="form_datetime form-control" type="text" id="edit_showyear" name="showyear"></div></div>
                    <div class="form-group"><label class="col-sm-2 control-label">海报URL</label><div class="col-sm-10"><input type="text" class="form-control" id="edit_picture" name="picture"></div></div>
                    <div class="form-group"><label class="col-sm-2 control-label">评价人数</label><div class="col-sm-10"><input type="text" class="form-control" id="edit_numrating" name="numrating"></div></div>
                    <div class="form-group"><label class="col-sm-2 control-label">导演</label><div class="col-sm-10"><input type="text" class="form-control" id="edit_director" name="director"></div></div>
                    <div class="form-group"><label class="col-sm-2 control-label">主演</label><div class="col-sm-10"><input type="text" class="form-control" id="edit_leadactors" name="leadactors"></div></div>
                    <div class="form-group"><label class="col-sm-2 control-label">评分</label><div class="col-sm-10"><input type="text" class="form-control" id="edit_averating" name="averating"></div></div>
                    <div class="form-group"><label class="col-sm-2 control-label">详情</label><div class="col-sm-10"><input type="text" class="form-control" id="edit_description" name="description"></div></div>
                    <div class="form-group"><label class="col-sm-2 control-label">类型</label><div class="col-sm-10"><select multiple class="form-control" id="catagoryId" name="categoryId"><c:forEach items="${categoryList}" var="ca"><option value="${ca.categoryid}">${ca.category}</option></c:forEach></select></div></div>
                </form>
                <form id="edit_picture_form" enctype="multipart/form-data" class="form-horizontal">
                    <div class="form-group"><label class="col-sm-2 control-label">上传海报</label><div class="col-sm-10"><input type="file" name="file" id="image1"><a href="javascript:uploadImg1()" class="btn btn-success">上传</a></div></div>
                </form>
            </div>
            <div class="modal-footer">
                <button class="btn btn-default" data-dismiss="modal">取消</button>
                <button class="btn btn-primary" onclick="UPDATE.updateMovie()">保存修改</button>
            </div>
        </div>
    </div>
</div>

<!-- 电影添加弹窗 -->
<div class="modal fade" id="movieAddDialog">
    <div class="modal-dialog modal-lg">
        <div class="modal-content">
            <div class="modal-header">
                <button type="button" class="close" data-dismiss="modal">&times;</button>
                <h4 class="modal-title">添加电影</h4>
            </div>
            <div class="modal-body">
                <form id="add_movie_form" class="form-horizontal">
                    <div class="form-group"><label class="col-sm-2 control-label">电影名称</label><div class="col-sm-10"><input type="text" class="form-control" id="add_movieName" name="moviename"></div></div>
                    <div class="form-group"><label class="col-sm-2 control-label">上映年份</label><div class="col-sm-10"><input class="form_datetime form-control" type="text" id="add_showyear" name="showyear"></div></div>
                    <div class="form-group"><label class="col-sm-2 control-label">海报URL</label><div class="col-sm-10"><input type="text" class="form-control" id="add_picture" name="picture"></div></div>
                    <div class="form-group"><label class="col-sm-2 control-label">评价人数</label><div class="col-sm-10"><input type="text" class="form-control" id="add_numrating" name="numrating"></div></div>
                    <div class="form-group"><label class="col-sm-2 control-label">导演</label><div class="col-sm-10"><input type="text" class="form-control" id="add_director" name="director"></div></div>
                    <div class="form-group"><label class="col-sm-2 control-label">主演</label><div class="col-sm-10"><input type="text" class="form-control" id="add_leadactors" name="leadactors"></div></div>
                    <div class="form-group"><label class="col-sm-2 control-label">评分</label><div class="col-sm-10"><input type="text" class="form-control" id="add_averating" name="averating"></div></div>
                    <div class="form-group"><label class="col-sm-2 control-label">详情</label><div class="col-sm-10"><input type="text" class="form-control" id="add_description" name="description"></div></div>
                    <div class="form-group"><label class="col-sm-2 control-label">类型</label><div class="col-sm-10"><select multiple class="form-control" id="add_catagoryId" name="categoryId"><c:forEach items="${categoryList}" var="ca"><option value="${ca.categoryid}">${ca.category}</option></c:forEach></select></div></div>
                </form>
                <form id="add_picture_form" enctype="multipart/form-data" class="form-horizontal">
                    <div class="form-group"><label class="col-sm-2 control-label">上传海报</label><div class="col-sm-10"><input type="file" name="file" id="image"><a href="javascript:uploadImg()" class="btn btn-success">上传</a></div></div>
                </form>
            </div>
            <div class="modal-footer">
                <button class="btn btn-default" data-dismiss="modal">取消</button>
                <button class="btn btn-success" onclick="ADDMOVIE.addMovie()">确认添加</button>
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

    function editMovie(id) {
        $.get("${pageContext.request.contextPath}/movie/edit", {movieId:id}, function(data){
            $("#edit_movieid").val(data.movieid);
            $("#edit_movieName").val(data.moviename);
            $("#edit_showyear").val(data.showyear);
            $("#edit_director").val(data.director);
            $("#edit_leadactors").val(data.leadactors);
            $("#edit_picture").val(data.picture);
            $("#edit_averating").val(data.averating);
            $("#edit_numrating").val(data.numrating);
            $("#catagoryId").val(data.categoryid);
            $("#edit_description").val(data.description);
        });
    }

    function uploadImg(){
        var formData = new FormData($("#add_picture_form")[0]);
        $.ajax({
            url:"${pageContext.request.contextPath}/movie/file/upload",
            type:"POST",
            data:formData,
            contentType: false,
            processData: false,
            success:function(data){
                alert("上传成功");
                $("#add_picture").val(data.url);
            }
        });
    }

    function uploadImg1(){
        var formData = new FormData($("#edit_picture_form")[0]);
        $.ajax({
            url:"${pageContext.request.contextPath}/movie/file/upload",
            type:"POST",
            data:formData,
            contentType: false,
            processData: false,
            success:function(data){
                alert("上传成功");
                $("#edit_picture").val(data.url);
            }
        });
    }

    var ADDMOVIE = {
        checkInput:function(){
            if(!$("#add_movieName").val()){alert("请输入电影名");return false;}
            if(!$("#add_showyear").val()){alert("请选择年份");return false;}
            if(!$("#add_picture").val()){alert("请输入海报");return false;}
            return true;
        },
        addMovie:function(){
            if(this.checkInput()){
                $.post("${pageContext.request.contextPath}/movie/add", $("#add_movie_form").serialize(), function(){
                    alert("添加成功");
                    location.reload();
                });
            }
        }
    };

    var UPDATE = {
        checkInput:function(){
            if(!$("#edit_movieName").val()){alert("请输入电影名");return false;}
            if(!$("#edit_showyear").val()){alert("请选择年份");return false;}
            return true;
        },
        updateMovie:function(){
            if(this.checkInput()){
                $.post("${pageContext.request.contextPath}/movie/update", $("#edit_movie_form").serialize(), function(){
                    alert("修改成功");
                    location.reload();
                });
            }
        }
    };

    function deleteMovie(id){
        if(confirm("确定删除该电影？")){
            $.post("${pageContext.request.contextPath}/movie/delete", {movieId:id}, function(){
                alert("删除成功");
                location.reload();
            });
        }
    }
</script>
</body>
</html>