<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*, com.sports.model.Event, com.sports.model.User" %>
<%
    User user = (User) session.getAttribute("user");
%>
<html>
<head>
    <title>赛事列表</title>
    <style>
        body { font-family: Arial; background: #f5f5f5; margin:0; padding:0; }
        table { width: 80%; margin: 20px auto; border-collapse: collapse; }
        table, th, td { border: 1px solid #ccc; }
        th, td { padding: 8px; text-align: center; }
        button { padding: 6px 12px; background: #4CAF50; color: #fff; border: none; cursor: pointer; }
        a.button-link { 
            display: inline-block; 
            padding: 6px 12px; 
            background: #2196F3; 
            color: #fff; 
            text-decoration: none; 
            border-radius: 3px; 
            margin: 0 5px; 
        }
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
        .top-bar { 
            width: 80%;           
            margin: 20px auto;    
            text-align: right;    
        }
    </style>
</head>
<body>

<!-- 顶部黑色横条 -->
<div class="top-header">
    <div class="left">在线体育赛事管理系统（用户端）</div>
    <div class="right">
        欢迎你，<strong><%=user != null ? user.getUsername() : "用户"%></strong>
        <a href="<%=request.getContextPath()%>/user/logout">退出登录</a>
    </div>
</div>


<h2 align="center">赛事列表</h2>

<table>
    <tr>
        <th>ID</th>
        <th>名称</th>
        <th>地点</th>
        <th>日期</th>
        <th>说明</th>
        <th>操作</th>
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
        <td><%=e.getDescription()%></td>
        <td>
            <form action="<%=request.getContextPath()%>/registerEvent" method="post">
                <input type="hidden" name="eventId" value="<%= e.getId() %>">
                <button type="submit">报名</button>
            </form>
        </td>
    </tr>
    <% } } %>
</table>

<div class="top-bar">
    <a href="<%=request.getContextPath()%>/user/myRegistrations" class="button-link">我的报名</a>
</div>

</body>
</html>
