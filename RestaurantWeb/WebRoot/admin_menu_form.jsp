<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.restaurant.model.Menu" %>
<%@ page import="com.restaurant.model.User" %>
<%
    User u = (User) session.getAttribute("currentUser");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>餐饮管理系统</title>
    <style>
        body { font-family: Arial, Helvetica, sans-serif; margin:0; padding:0; }
        .topbar { background:#333; color:#fff; padding:10px 16px; }
        .container { padding:16px; }
        a { color: #0066cc; text-decoration: none; }
        table { border-collapse: collapse; width:100%; }
        th, td { border:1px solid #ddd; padding:8px; }
        th { background:#f4f4f4; }
        .btn { padding:6px 10px; border-radius:4px; border:1px solid #ccc; background:#fff; cursor:pointer; }
    </style>
</head>
<body>
<div class="topbar">
    <span>餐饮管理系统</span>
    <span style="float:right">
        <% if (u != null) { %>
            欢迎，<%= u.getFullName() != null ? u.getFullName() : u.getUsername() %> |
            <a style="color:#fff;" href="<%= request.getContextPath() %>/logout">退出</a>
        <% } else { %>
            <a style="color:#fff;" href="<%= request.getContextPath() %>/login">登录</a>
        <% } %>
    </span>
</div>
<div class="container">

<%
    Menu m = (Menu) request.getAttribute("menu");
    boolean edit = m != null;
%>
<h2><%= edit ? "编辑菜品" : "新增菜品" %></h2>
<form method="post" action="<%= request.getContextPath() %>/admin/menu">
    <% if (edit) { %>
        <input type="hidden" name="id" value="<%= m.getId() %>">
    <% } %>
    <div>
        名称：<br>
        <input type="text" name="name" value="<%= edit ? m.getName() : "" %>" required style="width:400px;">
    </div>
    <div>
        分类：<br>
        <input type="text" name="category" value="<%= edit ? m.getCategory() : "" %>" style="width:200px;">
    </div>
    <div>
        价格：<br>
        <input type="text" name="price" value="<%= edit && m.getPrice() != null ? m.getPrice() : "0" %>" style="width:120px;">
    </div>
    <div>
        库存：<br>
        <input type="number" name="stock" value="<%= edit ? m.getStock() : "0" %>" style="width:120px;">
    </div>
    <div>
        描述：<br>
        <textarea name="description" rows="4" cols="60"><%= edit ? m.getDescription() : "" %></textarea>
    </div>
    <div style="margin-top:8px;">
        <button type="submit">保存</button>
        <a href="<%= request.getContextPath() %>/admin/menu">返回</a>
    </div>
</form>

</div>
</body>
</html>
