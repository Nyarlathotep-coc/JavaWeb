<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.restaurant.model.OrderItem" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>订单详情</title>
    <style>
        body { font-family: Arial; }
        table { border-collapse: collapse; width:100%; }
        th, td { border:1px solid #ccc; padding:8px; }
        th { background:#f4f4f4; }
    </style>
</head>
<body>

<h2>订单详情</h2>

<!-- 🔴 补充：返回入口 -->
<p>
    <a href="<%= request.getContextPath() %>/admin/orders">返回订单列表</a>
</p>

<table>
    <tr>
        <th>菜品名称</th>
        <th>单价</th>
        <th>数量</th>
    </tr>

<%
    List<OrderItem> items = (List<OrderItem>) request.getAttribute("items");
    if (items != null) {
        for (OrderItem i : items) {
%>
    <tr>
        <td><%= i.getMenuName() %></td>
        <td><%= i.getPrice() %></td>
        <td><%= i.getQuantity() %></td>
    </tr>
<%
        }
    }
%>
</table>

</body>
</html>
