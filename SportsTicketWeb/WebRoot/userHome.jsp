<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page session="true" %>
<html>
<head>
    <title>用户首页</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">
    <h2>欢迎, ${sessionScope.user.username}</h2>
    <div class="nav">
        <a href="userEventList">查看赛事</a>
        <a href="userTickets">我的订单</a>
        <a href="logout">退出登录</a>
    </div>
</div>
</body>
</html>
