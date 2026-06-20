<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
<title>用户注册</title>
<style>
body { font-family: Arial; background:#f5f5f5; }
.box { width:300px; margin:120px auto; padding:20px; background:#fff; }
input { width:100%; padding:8px; margin:8px 0; }
button { width:100%; padding:8px; }
</style>
</head>
<body>
<div class="box">
<h3>用户注册</h3>
<form action="register" method="post">
<input name="username" placeholder="用户名">
<input type="password" name="password" placeholder="密码">
<button type="submit">注册</button>
</form>
<p style="color:red">${error}</p>
</div>
</body>
</html>
