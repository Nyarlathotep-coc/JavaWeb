<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*, com.sports.model.Event" %>
<html>
<head>
    <title>我的报名</title>
    <style>
        body { font-family: Arial; background: #f5f5f5; }
        table { width: 80%; margin: 20px auto; border-collapse: collapse; }
        table, th, td { border: 1px solid #ccc; }
        th, td { padding: 8px; text-align: center; }
        h2 { text-align: center; margin-top: 20px; }
        button { padding: 6px 12px; background: #f44336; color: #fff; border: none; cursor: pointer; }
    </style>
</head>
<body>

<h2>我的报名</h2>

<table>
    <tr>
        <th>赛事ID</th>
        <th>名称</th>
        <th>地点</th>
        <th>日期</th>
        <th>说明</th>
        <th>操作</th>
    </tr>
    <%
        List<Event> myEvents = (List<Event>) request.getAttribute("myEvents");
        if(myEvents != null && !myEvents.isEmpty()){
            for(Event e : myEvents){
    %>
    <tr>
        <td><%=e.getId()%></td>
        <td><%=e.getName()%></td>
        <td><%=e.getLocation()%></td>
        <td><%=e.getEventDate()%></td>
        <td><%=e.getDescription()%></td>
        <td>
            <form action="<%=request.getContextPath()%>/user/deleteRegistration" method="post" style="display:inline;">
                <input type="hidden" name="eventId" value="<%= e.getId() %>">
                <button type="submit">取消报名</button>
            </form>
        </td>
    </tr>
    <% 
            }
        } else {
    %>
    <tr>
        <td colspan="6">你还没有报名任何赛事</td>
    </tr>
    <% } %>
</table>

<div style="text-align: center; margin-top: 20px;">
    <a href="<%=request.getContextPath()%>/user/event">返回赛事列表</a>
</div>

</body>
</html>
