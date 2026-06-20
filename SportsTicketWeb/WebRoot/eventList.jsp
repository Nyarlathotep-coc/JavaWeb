<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page session="true" %>
<%@ page import="java.util.List" %>
<%@ page import="com.ticket.model.Event" %>
<html>
<head>
    <title>赛事列表</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">
    <h2>赛事列表</h2>
    <div class="nav">
        <a href="addEvent">添加赛事</a>
        <a href="adminHome.jsp">首页</a>
        <a href="logout">退出登录</a>
    </div>

    <table>
        <tr>
            <th>ID</th>
            <th>名称</th>
            <th>日期</th>
            <th>地点</th>
            <th>票价</th>
            <th>描述</th>
            <th>操作</th>
        </tr>
        <%
            List<Event> events = (List<Event>)request.getAttribute("events");
            if (events != null) {
                for(Event e : events) {
        %>
        <tr>
            <td><%=e.getId()%></td>
            <td><%=e.getName()%></td>
            <td><%=e.getEventDate()%></td>
            <td><%=e.getLocation()%></td>
            <td><%=e.getPrice()%></td>
            <td><%=e.getDescription()%></td>
            <td>
                <a href="updateEvent?id=<%=e.getId()%>">编辑</a> |
                <a href="deleteEvent?id=<%=e.getId()%>" onclick="return confirm('确认删除?')">删除</a>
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
