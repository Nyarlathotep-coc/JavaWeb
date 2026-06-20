<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>添加赛事</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">
    <h2>添加赛事</h2>
    <div class="msg">${msg}</div>
    <form action="addEvent" method="post">
        <input type="text" name="name" placeholder="赛事名称" required><br>
        <input type="date" name="eventDate" placeholder="日期" required><br>
        <input type="text" name="location" placeholder="地点" required><br>
        <input type="number" step="0.01" name="price" placeholder="票价" required><br>
        <input type="text" name="description" placeholder="描述"><br>
        <button type="submit">添加</button>
    </form>
    <div class="nav">
        <a href="eventList">返回列表</a>
    </div>
</div>
</body>
</html>
