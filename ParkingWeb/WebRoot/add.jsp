<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>添加入场记录</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">
<h2>添加入场记录</h2>
<form action="addParking" method="post">
    <label>车牌号：</label>
    <input type="text" name="carNumber" required><br><br>
    <label>车型：</label>
    <select name="carType">
        <option value="小车">小车</option>
        <option value="SUV">SUV</option>
        <option value="大车">大车</option>
    </select><br><br>
    <label>会员：</label>
    <input type="checkbox" name="isMember" value="1"> 是会员<br><br>
    <button type="submit">添加入场记录</button>
</form>
<a href="parkingStats" class="return-home">返回列表</a>
</div>
</body>
</html>
