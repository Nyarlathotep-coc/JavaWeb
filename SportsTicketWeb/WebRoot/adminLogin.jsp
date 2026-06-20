<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>管理员登录</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">
    <h2>管理员登录</h2>
    <p style="text-align:center;color:#555;">测试账号：admin 密码：123456</p>
    <div class="msg">${msg}</div>
    <form action="adminLogin" method="post">
        <input type="text" name="username" placeholder="用户名" required><br>
        <input type="password" name="password" placeholder="密码" required><br>
        <button type="submit">登录</button>
    </form>
</div>
</body>
</html>
