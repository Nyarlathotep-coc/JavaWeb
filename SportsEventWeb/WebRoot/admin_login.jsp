<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>管理员登录</title>
    <style>
        body { background:#eee; font-family:Arial; }
        .box { width:300px; margin:120px auto; background:#fff; padding:20px; }
        input { width:100%; margin:8px 0; padding:6px; }
        button { width:100%; padding:8px; background:#f44336; color:#fff; }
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
    <h3 align="center">管理员登录</h3>

    <form action="adminLogin" method="post">
        <input type="text" name="username" placeholder="管理员账号">
        <input type="password" name="password" placeholder="密码">
        <button type="submit">登录</button>
    </form>

    <div class="msg">${msg}</div>

    <div class="tip">
        <strong>测试账号：</strong><br>
        管理员：admin<br>
        密码：admin123
    </div>
</div>

</body>
</html>
