<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.ticket.model.Event" %>
<html>
<head>
    <title>修改赛事</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">
    <h2>修改赛事</h2>
    <div class="msg">${msg}</div>
    <%
        Event e = (Event) request.getAttribute("event");
    %>
    <form action="updateEvent" method="post">
        <input type="hidden" name="id" value="<%=e.getId()%>">
        <input type="text" name="name" value="<%=e.getName()%>" placeholder="赛事名称" required><br>
        <input type="date" name="eventDate" value="<%=e.getEventDate()%>" placeholder="日期" required><br>
        <input type="text" name="location" value="<%=e.getLocation()%>" placeholder="地点" required><br>
        <input type="number" step="0.01" name="price" value="<%=e.getPrice()%>" placeholder="票价" required><br>
        <input type="text" name="description" value="<%=e.getDescription()%>" placeholder="描述"><br>
        <button type="submit">更新</button>
    </form>
    <div class="nav">
        <a href="eventList">返回列表</a>
    </div>
</div>
</body>
</html>
