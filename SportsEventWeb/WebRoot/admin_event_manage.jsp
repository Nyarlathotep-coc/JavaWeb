<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*, com.sports.model.Event" %>
<%@ page import="com.sports.model.Admin" %>
<%
    Admin admin = (Admin) session.getAttribute("admin");
%>

<html>
<head>
    <title>赛事管理</title>
    <style>
        body { font-family:Arial; }
        table { width:90%; margin:20px auto; border-collapse:collapse; }
        th,td { border:1px solid #aaa; padding:6px; text-align:center; }
        th { background:#4CAF50; color:#fff; }
        .form-box { width:90%; margin:20px auto; }
        input { margin:5px; padding:5px; }
        .top-header {
            width: 100%;
            height: 50px;
            background-color: #000;
            color: #fff;
            padding: 12px 0;
            box-sizing: border-box;
        }
        .top-header .left { float: left; margin-left: 5%; font-weight: bold; }
        .top-header .right { float: right; margin-right: 10%; }
        .top-header .right a {
            color: #fff;
            text-decoration: none;
            margin-left: 10px;
            padding: 5px 10px;
            background-color: #f44336;
            border-radius: 3px;
        }
        .top-header::after { content: ""; display: block; clear: both; }
        
    </style>
</head>
<body>

<div class="top-header">
    <div class="left">在线体育赛事管理系统（管理员端）</div>
    <div class="right">
       欢迎你，
<strong><%= admin != null ? admin.getUsername() : "管理员" %></strong>
<a href="<%=request.getContextPath()%>/user/logout">退出登录</a>

    </div>
</div>


<h2 align="center">赛事管理</h2>

<div class="form-box">
    <form action="event" method="post">
        <%
            com.sports.model.Event edit = (com.sports.model.Event)request.getAttribute("editEvent");
        %>
        名称：<input name="name" value="<%= edit != null ? edit.getName() : "" %>">
        地点：<input name="location" value="<%= edit != null ? edit.getLocation() : "" %>">
        日期：<input type="date" name="eventDate" value="<%= edit != null ? new java.text.SimpleDateFormat("yyyy-MM-dd").format(edit.getEventDate()) : "" %>">
        说明：<input name="description" value="<%= edit != null ? edit.getDescription() : "" %>">
        <% if(edit != null){ %>
            <input type="hidden" name="id" value="<%=edit.getId()%>">
            <button type="submit">更新赛事</button>
        <% } else { %>
            <button type="submit">添加赛事</button>
        <% } %>
    </form>
</div>


<table>
<tr>
    <th>ID</th><th>名称</th><th>地点</th><th>日期</th><th>操作</th>
</tr>

<%
    List<Event> list = (List<Event>)request.getAttribute("eventList");
    if(list != null){
        for(Event e : list){
%>
<tr>
    <td><%=e.getId()%></td>
    <td><%=e.getName()%></td>
    <td><%=e.getLocation()%></td>
    <td><%=e.getEventDate()%></td>
    <td>
    <a href="event?action=delete&id=<%=e.getId()%>">删除</a>
    <a href="<%=request.getContextPath()%>/admin/event/edit?id=<%=e.getId()%>">编辑</a>

</td>

</tr>
<% }} %>
</table>

<a href="<%=request.getContextPath()%>/athlete">进入运动员管理</a>


</body>
</html>
