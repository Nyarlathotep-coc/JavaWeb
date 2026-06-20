<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.job.dao.JobDao,com.job.model.Job" %>
<%
int id = Integer.parseInt(request.getParameter("id"));
Job job = new JobDao().findById(id);
%>
<html>
<head>
<title>编辑职位</title>
</head>
<body>

<form action="jobUpdate" method="post">
<input type="hidden" name="id" value="<%=job.getId()%>">
<input name="title" value="<%=job.getTitle()%>">
<input name="company" value="<%=job.getCompany()%>">
<input name="salary" value="<%=job.getSalary()%>">
<textarea name="description"><%=job.getDescription()%></textarea>
<button type="submit">保存</button>
</form>

</body>
</html>
