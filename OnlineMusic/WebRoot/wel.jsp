<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>在线音乐系统</title>
    <style>
        body {
            font-family: Arial;
            background-color: #f5f5f5;
        }
        .box {
            width: 400px;
            margin: 120px auto;
            background: #fff;
            padding: 30px;
            border: 1px solid #ddd;
            border-radius: 6px;
            text-align: center;
        }
        h2 {
            margin-bottom: 20px;
        }
        a {
            display: block;
            margin: 15px 0;
            padding: 12px;
            background-color: #3498db;
            color: white;
            text-decoration: none;
            border-radius: 4px;
        }
        a.admin {
            background-color: #2c3e50;
        }
        a:hover {
            opacity: 0.85;
        }
    </style>
</head>
<body>

<div class="box">
    <h2>在线音乐播放系统</h2>
    <a href="login.jsp">用户登录</a>
    <a href="login.jsp" class="admin">管理员登录</a>
</div>

</body>
</html>
