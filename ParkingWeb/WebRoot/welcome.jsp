<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>停车场管理系统</title>
    <link rel="stylesheet" href="css/style.css">
    <style>
        .welcome-container {
            width: 400px;
            margin: 100px auto;
            text-align: center;
        }
        .welcome-container h1 {
            margin-bottom: 50px;
            color: #333;
        }
        .welcome-container a {
            display: block;
            margin: 20px 0;
            padding: 15px 0;
            background-color: #4CAF50;
            color: #fff;
            text-decoration: none;
            border-radius: 6px;
            font-size: 18px;
        }
        .welcome-container a:hover {
            background-color: #45a049;
        }
    </style>
</head>
<body>
<div class="welcome-container">
    <h1>欢迎使用停车场管理系统</h1>
    <a href="login.jsp">管理员登录</a>
    <a href="userLogin.jsp">车主登录</a>
</div>
</body>
</html>
