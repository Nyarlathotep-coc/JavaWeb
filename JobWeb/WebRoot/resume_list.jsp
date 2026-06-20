<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*,com.job.model.Resume" %>
<html>
<head>
<title>简历列表</title>
<style>
table { width:100%; border-collapse:collapse; }
td,th { border:1px solid #ccc; padding:8px; }
</style>
</head>
<body>

<h3>简历信息</h3>
<table>
<tr>
<th>用户</th><th>职位名称</th><th>简历内容</th>
</tr>

<%
List<Resume> list = (List<Resume>)request.getAttribute("resumeList");
for(Resume r : list){
%>
<tr>
<td><%=r.getUsername()%></td>
<td><%=r.getJobTitle()%></td>
<td><%=r.getContent()%></td>
</tr>
<%}%>

</table>

</body>
</html>
