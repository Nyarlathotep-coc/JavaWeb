<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.ticket.model.Order" %>
<%@ page session="true" %>
<html>
<head>
    <title>我的订单</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">
    <h2>我的订单</h2>

    <div class="nav">
        <a href="userHome.jsp">首页</a>
        <a href="userEventList">赛事列表</a>
        <a href="logout">退出登录</a>
    </div>

    <div class="msg">
        <%= request.getAttribute("msg") != null ? request.getAttribute("msg") : "" %>
    </div>

    <table>
        <tr>
            <th>ID</th>
            <th>票ID</th>
            <th>赛事ID</th>
            <th>数量</th>
            <th>总价</th>
            <th>下单时间</th>
        </tr>
        <%
            List<Order> orders = (List<Order>) request.getAttribute("orders");
            if (orders != null) {
                for (Order o : orders) {
        %>
        <tr>
            <td><%= o.getId() %></td>
            <td><%= o.getTicketId() %></td>
            <td><%= o.getEventId() %></td>
            <td><%= o.getAmount() %></td>
            <td><%= o.getTotalPrice() %></td>
            <td><%= o.getOrderDate() %></td>
        </tr>
        <%
                }
            }
        %>
    </table>
</div>
</body>
</html>
