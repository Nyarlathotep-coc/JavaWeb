<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*,com.job.model.Job" %>
<html>
<head>
<title>用户首页</title>
<style>
body { font-family: Arial; }
table { width:100%; border-collapse:collapse; }
td,th { border:1px solid #ccc; padding:8px; }
</style>
</head>
<body>

<%@ page import="com.job.model.User" %>
<%
User u = (User) session.getAttribute("user");
%>

<div style="
    background:#333;
    color:#fff;
    padding:10px 20px;
    display:flex;
    justify-content:space-between;
    align-items:center;
">
    <div style="font-size:18px;">
        在线求职系统
    </div>

    <div style="font-size:14px;">
        欢迎你，
        <span style="color:#4caf50;">
            <%= (u != null ? u.getUsername() : "") %>
        </span>
        |
        <a href="logout" style="color:#fff;text-decoration:none;">
            退出登录
        </a>
    </div>
</div>


<h3>职位列表</h3>
<table>
<tr>
<th>职位</th><th>公司</th><th>薪资</th><th>操作</th>
</tr>

<%
List<Job> list = (List<Job>)request.getAttribute("jobList");
if(list != null){
for(Job j : list){
%>
<tr>
<td><%=j.getTitle()%></td>
<td><%=j.getCompany()%></td>
<td><%=j.getSalary()%></td>
<td>
<form action="resumeAdd" method="post">
<input type="hidden" name="jobId" value="<%=j.getId()%>">
<input name="content" placeholder="简历内容">
<button type="submit">投递</button>
</form>
</td>
</tr>
<%}}%>

</table>

<!-- 我的投递按钮（放在表单下方） -->
<div style="margin-top:15px;text-align:right;">
    <a href="myApply"
       style="
           display:inline-block;
           padding:8px 20px;
           background:#4caf50;
           color:#fff;
           text-decoration:none;
           border-radius:4px;
       ">
        我的投递
    </a>
</div>


</body>
</html>
