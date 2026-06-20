<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>用户登录</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">
    <h2>用户登录</h2>
    <p style="text-align:center;color:#555;">测试账号：user1 密码：123456</p>
    <div class="msg">${msg}</div>
    <form action="userLogin" method="post">
        <input type="text" name="username" placeholder="用户名" required><br>
        <input type="password" name="password" placeholder="密码" required><br>
        <button type="submit">登录</button><br><br>
        <a href="register.jsp">立即注册</a>
    </form>
</div>
</body>
</html>
