<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page session="false" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>登录 - 餐饮管理系统</title>
</head>
<body>
<div style="width:360px;margin:80px auto;">
    <h2>登录</h2>
    <form method="post" action="<%= request.getContextPath() %>/login">
        <div>
            用户名：<br>
            <input type="text" name="username" required style="width:100%;padding:8px;">
        </div>
        <div style="margin-top:8px;">
            密码：<br>
            <input type="password" name="password" required style="width:100%;padding:8px;">
        </div>
        <div style="margin-top:12px;">
            <button type="submit">登录</button>
        </div>
        <div style="color:red;margin-top:12px;">
            <%= request.getAttribute("error") != null ? request.getAttribute("error") : "" %>
        </div>
    </form>
    <div style="margin-top:12px;color:#666;font-size:12px;">示例账号：管理员 admin/admin123 普通 user/user123</div>
<div style="margin-top:12px;">
    <a class="btn" href="<%= request.getContextPath() %>/register.jsp">
        注册新账号
    </a>
</div>
</div>
</body>
</html>
