<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>登录</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">
    <h2>用户登录</h2>
    <form action="login" method="post">
        <input type="text" name="username" placeholder="用户名" required/>
        <input type="password" name="password" placeholder="密码" required/>
        <input type="submit" value="登录"/>
    </form>
    <div style="margin-top: 15px; font-size: 14px; color: #666;">
    <p><strong>测试账号说明：</strong></p>
    <p>👤 普通用户：<b>zhangsan</b> / <b>123456</b></p>
    <p>🛠 管理员：<b>admin</b> / <b>admin123</b></p>
</div>
    
    <div class="msg">
        <% String msg = (String) request.getAttribute("msg");
           if (msg != null) { out.print(msg); } %>
    </div>
    <p>没有账号？<a href="register.jsp">去注册</a></p>
</div>
</body>
</html>
