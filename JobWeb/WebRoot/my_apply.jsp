<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*,com.job.model.Resume,com.job.model.User" %>

<%
User u = (User) session.getAttribute("user");
List<Resume> list = (List<Resume>) request.getAttribute("applyList");
%>

<html>
<head>
    <title>我的投递</title>
</head>
<body>

<!-- 顶部导航 -->
<div style="background:#333;color:#fff;padding:10px 20px;
display:flex;justify-content:space-between;">
    <div>在线求职系统</div>
    <div>
        欢迎你，<%=u.getUsername()%> |
        <a href="jobList" style="color:#fff;margin:0 10px;">返回职位列表</a> |
        <a href="logout" style="color:#fff;">退出登录</a>
    </div>
</div>

<h3>我的投递记录</h3>

<table border="1" width="80%" cellpadding="5">
    <tr>
        <th>投递用户</th>
        <th>职位名称</th>
        <th>简历内容</th>
    </tr>

<%
if (list != null) {
    for (Resume r : list) {
%>
    <tr>
        <td><%=r.getUsername()%></td>
        <td><%=r.getJobTitle()%></td>
        <td><%=r.getContent()%></td>
    </tr>
<%
    }
}
%>
</table>

</body>
</html>
