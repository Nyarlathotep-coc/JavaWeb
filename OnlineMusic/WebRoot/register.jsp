<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>注册</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">
    <h2>用户注册</h2>
    <form action="register" method="post">
        <input type="text" name="username" placeholder="用户名" required/>
        <input type="password" name="password" placeholder="密码" required/>
        <input type="text" name="nickname" placeholder="昵称" required/>
        <input type="submit" value="注册"/>
    </form>
    <div class="msg">
        <% String msg = (String) request.getAttribute("msg");
           if (msg != null) { out.print(msg); } %>
    </div>
    <p>已有账号？<a href="login.jsp">去登录</a></p>
</div>
</body>
</html>
