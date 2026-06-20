<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.ticket.model.Ticket" %>
<%@ page import="com.ticket.model.Event" %>
<%@ page session="true" %>
<html>
<head>
    <title>票务列表</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">
    <%
        Event event = (Event) request.getAttribute("event");
    %>
    <h2>票务列表 - <%= event != null ? event.getName() : "" %></h2>

    <div class="msg">${msg}</div>

    <div class="nav">
        <a href="userEventList">返回赛事列表</a>
        <a href="userHome.jsp">首页</a>
        <a href="userTickets">我的订单</a>
        <a href="logout">退出登录</a>
    </div>

    <table>
        <tr>
            <th>ID</th>
            <th>座位号</th>
            <th>价格</th>
            <th>状态</th>
            <th>操作</th>
        </tr>
        <%
            List<Ticket> tickets = (List<Ticket>) request.getAttribute("tickets");
            if (tickets != null) {
                for (Ticket t : tickets) {
        %>
        <tr>
            <td><%= t.getId() %></td>
            <td><%= t.getSeatNumber() %></td>
            <td><%= t.getPrice() %></td>
            <td><%= t.getStatus() %></td>
            <td>
                <%
                    if ("available".equals(t.getStatus())) {
                %>
                <form action="buyTicket" method="post" style="display:inline;">
                    <input type="hidden" name="ticketId" value="<%= t.getId() %>">
                    <input type="number" name="amount" value="1" min="1" style="width:50px;">
                    <button type="submit">购买</button>
                </form>
                <%
                    } else {
                        out.print("已售出");
                    }
                %>
            </td>
        </tr>
        <%
                }
            }
        %>
    </table>
</div>
</body>
</html>
