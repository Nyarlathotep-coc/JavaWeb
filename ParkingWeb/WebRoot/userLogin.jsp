<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>车主登录</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">
<h2>车主登录</h2>
<p style="text-align:center; color:red;">测试账号：用户名 user1 / 密码 123456 / 车牌号 浙A12345</p>
<form action="userLogin" method="post">
    <label>用户名：</label>
    <input type="text" name="username" required><br><br>
    <label>密码：</label>
    <input type="password" name="password" required><br><br>
    <button type="submit">登录</button>
</form>
<p style="color:red; text-align:center;">
    <%= request.getAttribute("msg") != null ? request.getAttribute("msg") : "" %>
</p>
<p style="text-align:center;">
    <a href="userRegister.jsp">注册账号</a>
</p>
</div>
</body>
</html>
