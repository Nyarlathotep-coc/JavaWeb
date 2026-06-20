<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>用户注册</title>
    <style>
        body { font-family: Arial; background: #f5f5f5; }
        .box {
            width: 350px;
            margin: 100px auto;
            padding: 20px;
            background: #fff;
            border: 1px solid #ccc;
        }
        input, button {
            width: 100%;
            margin: 8px 0;
            padding: 8px;
        }
        button {
            background: #4CAF50;
            color: #fff;
            border: none;
        }
    </style>
</head>
<body>

<div class="box">
    <h2 align="center">用户注册</h2>

    <form action="<%=request.getContextPath()%>/register" method="post">
        <input name="username" placeholder="用户名" required>
        <input type="password" name="password" placeholder="密码" required>
        <button type="submit">注册</button>
    </form>

    <p align="center">
        <a href="index.jsp">已有账号？去登录</a>
    </p>

    <p style="color:red; text-align:center;">
        <%= request.getAttribute("msg") == null ? "" : request.getAttribute("msg") %>
    </p>
</div>

</body>
</html>
