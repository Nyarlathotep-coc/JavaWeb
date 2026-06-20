<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.sports.model.Event" %>
<%
    Event e = (Event) request.getAttribute("event");
%>
<html>
<head>
    <title>编辑赛事</title>
    <style>
        body { font-family: Arial; background: #f5f5f5; }
        .box { width: 400px; margin: 50px auto; background: #fff; padding: 20px; }
        input { width: 100%; margin: 8px 0; padding: 6px; }
        button { padding: 8px 15px; background: #4CAF50; color: #fff; border: none; }
    </style>
</head>
<body>

<div class="box">
    <h3>编辑赛事</h3>
    <form action="<%=request.getContextPath()%>/admin/event" method="post">
        <input type="hidden" name="id" value="<%=e.getId()%>">

        名称：
        <input name="name" value="<%=e.getName()%>">

        地点：
        <input name="location" value="<%=e.getLocation()%>">

        日期：
        <input type="date" name="eventDate"
               value="<%=new java.text.SimpleDateFormat("yyyy-MM-dd").format(e.getEventDate())%>">

        说明：
        <input name="description" value="<%=e.getDescription()%>">

        <button type="submit">保存修改</button>
    </form>
</div>

</body>
</html>
