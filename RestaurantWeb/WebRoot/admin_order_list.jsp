<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.restaurant.model.Order" %>

<%
    String uri = request.getRequestURI();
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>订单管理</title>
    <style>
        body { font-family: Arial; background:#fafafa; }

        .top-actions {
            padding: 12px;
            background:#fff;
            border:1px solid #ddd;
            border-radius:6px;
            margin-bottom:14px;
        }

        table { border-collapse: collapse; width:100%; background:#fff; }
        th, td { border:1px solid #ddd; padding:8px; }
        th { background:#f4f4f4; }

        .btn {
            display:inline-block;
            padding:6px 12px;
            margin-right:6px;
            border:1px solid #ccc;
            border-radius:4px;
            background:#fff;
            color:#333;
            text-decoration:none;
        }
        .btn:hover { background:#f5f5f5; }

        .btn-primary { border-color:#8ab4f8; color:#1a73e8; }
        .active {
            background:#1a73e8;
            color:#fff;
            border-color:#1a73e8;
        }
    </style>
</head>
<body>

<h2>订单管理（管理员）</h2>

<div class="top-actions">
    <a class="btn <%= uri.contains("/admin/menu") ? "btn-primary" : "" %>"
       href="<%= request.getContextPath() %>/admin/menu">
        菜品管理
    </a>

    <a class="btn <%= uri.contains("/admin/orders") ? "active" : "btn-primary" %>"
       href="<%= request.getContextPath() %>/admin/orders">
        订单管理
    </a>
</div>

<table>
    <tr>
        <th>订单ID</th>
        <th>用户ID</th>
        <th>总价</th>
        <th>状态</th>
        <th>时间</th>
        <th>操作</th>
    </tr>

<%
    List<Order> orders = (List<Order>) request.getAttribute("orders");
    if (orders != null) {
        for (Order o : orders) {
%>
<tr>
    <td><%= o.getId() %></td>
    <td><%= o.getUserId() %></td>
    <td><%= o.getTotalPrice() %></td>
    <td><%= o.getStatus() %></td>
    <td><%= o.getCreateTime() %></td>
    <td>
    <a class="btn btn-primary"
       href="<%= request.getContextPath() %>/admin/order/detail?id=<%= o.getId() %>">
        详情
    </a>

    <% if ("待处理".equals(o.getStatus())) { %>
        <a class="btn btn-danger"
           href="<%= request.getContextPath() %>/admin/order/cash?id=<%= o.getId() %>"
           onclick="return confirm('确认已完成收银？');">
            收银
        </a>
    <% } %>
</td>

</tr>
<%
        }
    }
%>
</table>

</body>
</html>
