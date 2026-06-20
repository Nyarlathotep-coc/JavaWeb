<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*,com.sports.model.Athlete" %>
<html>
<head>
    <title>运动员管理</title>
    <style>
        body { font-family:Arial; }
        table { width:90%; margin:20px auto; border-collapse:collapse; }
        th,td { border:1px solid #aaa; padding:6px; text-align:center; }
        th { background:#FF9800; color:#fff; }
    </style>
</head>
<body>

<h2 align="center">运动员管理</h2>

<form action="athlete" method="post" align="center">
    姓名<input name="name">
    性别<input name="gender">
    年龄<input name="age">
    项目<input name="sport">
    <button type="submit">添加</button>
</form>

<table>
<tr>
    <th>ID</th><th>姓名</th><th>性别</th><th>年龄</th><th>项目</th><th>操作</th>
</tr>

<%
    List<Athlete> list = (List<Athlete>)request.getAttribute("athleteList");
    if(list != null){
        for(Athlete a : list){
%>
<tr>
    <td><%=a.getId()%></td>
    <td><%=a.getName()%></td>
    <td><%=a.getGender()%></td>
    <td><%=a.getAge()%></td>
    <td><%=a.getSport()%></td>
    <td>
        <a href="athlete?action=delete&id=<%=a.getId()%>">删除</a>
    </td>
</tr>
<% }} %>
</table>

</body>
</html>
