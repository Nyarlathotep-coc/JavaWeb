<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>用户注册</title>
    <style>
        body {
            font-family: Arial;
            background:#fafafa;
            padding: 40px;
        }
        .box {
            width: 360px;
            margin: auto;
            background:#fff;
            padding: 20px;
            border:1px solid #ddd;
            border-radius:6px;
        }
        .box h2 {
            margin-top:0;
            text-align:center;
        }
        .box input {
            width:100%;
            padding:8px;
            margin-top:10px;
            box-sizing:border-box;
        }
        .btn {
            margin-top:16px;
            width:100%;
            padding:8px;
            border:1px solid #ccc;
            background:#fff;
            cursor:pointer;
        }
    </style>
</head>
<body>

<div class="box">
    <h2>用户注册</h2>

    <form action="<%= request.getContextPath() %>/register" method="post">
        <input type="text" name="username" placeholder="用户名" required>
        <input type="password" name="password" placeholder="密码" required>
        <input type="text" name="fullName" placeholder="姓名">
        <button class="btn" type="submit">注册</button>
    </form>

    <p style="text-align:center;margin-top:10px;">
        <a href="<%= request.getContextPath() %>/login.jsp">已有账号？去登录</a>
    </p>
</div>

</body>
</html>
