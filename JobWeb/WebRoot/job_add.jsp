<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
<title>发布职位</title>
<style>
input,textarea { width:100%; margin:5px 0; }
</style>
</head>
<body>

<h3>发布职位</h3>
<form action="jobAdd" method="post">
<input name="title" placeholder="职位名称">
<input name="company" placeholder="公司名称">
<input name="salary" placeholder="薪资">
<textarea name="description" placeholder="职位描述"></textarea>
<button type="submit">发布</button>
</form>

</body>
</html>
