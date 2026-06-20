<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
<title>用户登录</title>
<style>
body { font-family: Arial; background:#f5f5f5; }
.box { width:300px; margin:120px auto; padding:20px; background:#fff; }
input { width:100%; padding:8px; margin:8px 0; }
button { width:100%; padding:8px; }
</style>
</head>
<body>
<div class="box">
<h3>在线求职系统登录</h3>
<form action="login" method="post">
<input name="username" placeholder="用户名">
<input type="password" name="password" placeholder="密码">
<button type="submit">登录</button>
</form>
<p style="font-size:12px;color:#666;">
测试账号：admin / admin<br>
普通用户可自行注册登录
</p>
<p style="color:red">${error}</p>
<a href="register.jsp">没有账号？注册</a>
</div>
</body>
</html>
