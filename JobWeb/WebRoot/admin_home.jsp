<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*,com.job.model.Job" %>
<jsp:useBean id="dao" class="com.job.dao.JobDao" />
<html>
<head>
<title>管理员主页</title>
<style>
table { width:100%; border-collapse:collapse; }
td,th { border:1px solid #ccc; padding:8px; }
</style>
</head>
<body>

<body>

<!-- 顶部导航条 -->
<%@ page import="com.job.model.User" %>
<%
User u = (User) session.getAttribute("user");
%>
<div style="background:#333;color:#fff;padding:10px 20px;
display:flex;justify-content:space-between;">
    <div>在线求职系统（管理员）</div>
    <div>
        欢迎你，<%=u.getUsername()%> |
        <a href="logout" style="color:#fff;">退出登录</a>
    </div>
</div>

<h3>职位管理</h3>
<a href="job_add.jsp">发布职位</a> |
<a href="resumeList">查看简历</a>

<table>
<tr>
<th>职位</th><th>公司</th><th>薪资</th><th>操作</th>
</tr>

<%
List<Job> list = dao.findAll();
for(Job j : list){
%>
<tr>
<td><%=j.getTitle()%></td>
<td><%=j.getCompany()%></td>
<td><%=j.getSalary()%></td>
<td>
<a href="job_edit.jsp?id=<%=j.getId()%>">编辑</a>
<a href="jobDelete?id=<%=j.getId()%>">删除</a>
</td>
</tr>
<%}%>

</table>
</body>
</html>
