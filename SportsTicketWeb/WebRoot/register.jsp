<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>用户注册</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<div class="container">
    <h2>用户注册</h2>

    <!-- 提示信息 -->
    <div class="msg">
        <%= request.getAttribute("msg") == null ? "" : request.getAttribute("msg") %>
    </div>

    <form action="<%=request.getContextPath()%>/RegisterServlet" method="post">
        <input type="text" name="username" placeholder="用户名" required><br>
        <input type="password" name="password" placeholder="密码" required><br>
        <input type="email" name="email" placeholder="邮箱"><br>
        <button type="submit">注册</button>
    </form>

    <p style="text-align:center;">
        已有账号？
        <a href="login.jsp">返回登录</a>
    </p>
</div>

</body>
</html>
