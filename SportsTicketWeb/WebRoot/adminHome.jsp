<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page session="true" %>
<html>
<head>
    <title>管理员首页</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">
    <h2>欢迎, ${sessionScope.admin.username}</h2>
    <div class="nav">
        <a href="eventList">赛事管理</a>
        <a href="logout">退出登录</a>
    </div>
</div>
</body>
</html>
