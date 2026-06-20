<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>用户登录</title>
    <style>
        body { background:#eef; font-family:Arial; }
        .box { width:300px; margin:120px auto; background:#fff; padding:20px; }
        input { width:100%; margin:8px 0; padding:6px; }
        button { width:100%; padding:8px; background:#2196F3; color:#fff; }
        .msg { color:red; text-align:center; }
        .tip {
            margin-top: 15px;
            padding: 10px;
            background: #f5f5f5;
            font-size: 13px;
            color: #555;
        }
    </style>
</head>
<body>

<div class="box">
    <h3 align="center">用户登录</h3>

    <form action="userLogin" method="post">
        <input type="text" name="username" placeholder="用户名">
        <input type="password" name="password" placeholder="密码">
        <button type="submit">登录</button>
    </form>

    <div class="msg">${msg}</div>

    <div class="tip">
        <strong>测试账号：</strong><br>
        用户名：user1<br>
        密码：123456
    </div>
    <a href="register.jsp">注册新账号</a>
    
</div>

</body>
</html>
