<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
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
        th, td { border:1px solid #ddd; padding:8px; text-align:center; }
        th { background:#f4f4f4; }
        .btn {
            padding:6px 10px;
            border-radius:4px;
            border:1px solid #ccc;
            background:#fff;
            cursor:pointer;
        }
        .right {
            float:right;
        }
    </style>
</head>
<body>

<div class="topbar">
    <span>餐饮管理系统</span>
    <span class="right">
        <% if (u != null) { %>
            欢迎，<%= u.getFullName() != null ? u.getFullName() : u.getUsername() %> |
            <a style="color:#fff;" href="<%= request.getContextPath() %>/cart">查看购物车</a> |
            <a style="color:#fff;" href="<%= request.getContextPath() %>/logout">退出</a>
        <% } else { %>
            <a style="color:#fff;" href="<%= request.getContextPath() %>/login">登录</a>
        <% } %>
    </span>
</div>

<div class="container">

<h2>菜品列表（用户端）</h2>

<table>
    <thead>
    <tr>
        <th>名称</th>
        <th>分类</th>
        <th>描述</th>
        <th>价格</th>
        <th>库存</th>
        <th>操作</th>
    </tr>
    </thead>

    <tbody>
    <%
        List<Menu> menus = (List<Menu>) request.getAttribute("menus");
        if (menus != null) {
            for (Menu m : menus) {
    %>
    <tr>
        <td><%= m.getName() %></td>
        <td><%= m.getCategory() %></td>
        <td><%= m.getDescription() %></td>
        <td>￥<%= m.getPrice() %></td>
        <td><%= m.getStock() %></td>
        <td>
            <% if (m.getStock() > 0) { %>
                <a class="btn"
                   href="<%= request.getContextPath() %>/cart?action=add&menuId=<%= m.getId() %>">
                    加入购物车
                </a>
            <% } else { %>
                已售罄
            <% } %>
        </td>
    </tr>
    <%
            }
        }
    %>
    </tbody>
</table>

</div>

</body>
</html>
