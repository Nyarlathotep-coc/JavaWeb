<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>车主注册</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">
<h2>车主注册</h2>
<form action="userRegister" method="post">
    <label>用户名：</label>
    <input type="text" name="username" required><br><br>
    <label>密码：</label>
    <input type="password" name="password" required><br><br>
    <label>车牌号：</label>
    <input type="text" name="carNumber" required><br><br>
    <button type="submit">注册</button>
</form>
<p style="color:red; text-align:center;">
    <%= request.getAttribute("msg") != null ? request.getAttribute("msg") : "" %>
</p>
<p style="text-align:center;">
    <a href="userLogin.jsp">返回登录</a>
</p>
</div>
</body>
</html>
