<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.Map" %>
<%@ page import="com.restaurant.model.CartItem" %>
<%@ page import="java.math.BigDecimal" %>

<%
    Map<Integer, CartItem> cart =
        (Map<Integer, CartItem>) session.getAttribute("cart");
    BigDecimal total = new BigDecimal("0");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>购物车</title>
    <style>
        body {
            font-family: Arial, Helvetica, sans-serif;
            padding: 16px;
        }
        table {
            border-collapse: collapse;
            width: 100%;
            margin-top: 10px;
        }
        th, td {
            border: 1px solid #ddd;
            padding: 8px;
            text-align: center;
        }
        th {
            background: #f4f4f4;
        }
        .btn {
            padding: 6px 12px;
            border: 1px solid #ccc;
            background: #fff;
            cursor: pointer;
            border-radius: 4px;
        }
        .actions {
            margin-top: 16px;
        }
    </style>
</head>
<body>

<h2>我的购物车</h2>

<table>
    <tr>
        <th>菜品名称</th>
        <th>单价</th>
        <th>数量</th>
        <th>小计</th>
        <th>操作</th>
    </tr>

<%
    if (cart != null && !cart.isEmpty()) {
        for (CartItem item : cart.values()) {
            total = total.add(item.getTotalPrice());
%>
    <tr>
        <td><%= item.getMenu().getName() %></td>
        <td>￥<%= item.getMenu().getPrice() %></td>
        <td><%= item.getQuantity() %></td>
        <td>￥<%= item.getTotalPrice() %></td>
        <td>
            <a href="<%= request.getContextPath() %>/cart?action=remove&menuId=<%= item.getMenu().getId() %>">
                删除
            </a>
        </td>
    </tr>
<%
        }
    } else {
%>
    <tr>
        <td colspan="5">购物车为空</td>
    </tr>
<%
    }
%>
</table>

<h3>总价：￥<%= total %></h3>

<div class="actions">
    <a class="btn" href="<%= request.getContextPath() %>/user/menu">继续点餐</a>

    <%-- 只有购物车不为空时才允许提交订单 --%>
    <% if (cart != null && !cart.isEmpty()) { %>
        <form action="<%= request.getContextPath() %>/order/submit"
              method="post"
              style="display:inline;">
            <button class="btn" type="submit">提交订单</button>
        </form>
    <% } %>
</div>

</body>
</html>
