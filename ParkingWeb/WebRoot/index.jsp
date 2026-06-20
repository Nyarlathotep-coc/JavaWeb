<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.parking.dao.ParkingDao, com.parking.model.ParkingRecord, java.util.*, java.text.SimpleDateFormat" %>
<%
    ParkingDao dao = new ParkingDao();
    List<ParkingRecord> allRecords = dao.getAllRecords();

    int inPlaceCount = 0;
    int todayInCount = 0;
    double todayIncome = 0;

    Date now = new Date();
    SimpleDateFormat sdfDay = new SimpleDateFormat("yyyy-MM-dd");

    for(ParkingRecord r : allRecords){
        if("未出场".equals(r.getStatus())){
            inPlaceCount++;
        }
        if(sdfDay.format(r.getEntryTime()).equals(sdfDay.format(now))){
            todayInCount++;
        }
        if(r.getExitTime() != null && sdfDay.format(r.getExitTime()).equals(sdfDay.format(now))){
            todayIncome += r.getFee();
        }
    }
%>
<html>
<head>
    <title>停车场管理系统</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">
    <h1>停车场管理系统</h1>

    <!-- 统计信息卡片 -->
    <div class="stats-cards">
        <div class="card">当前在场车辆数<br><strong><%=inPlaceCount%></strong></div>
        <div class="card">今日入场车辆数<br><strong><%=todayInCount%></strong></div>
        <div class="card">今日收入（元）<br><strong><%=todayIncome%></strong></div>
    </div>

    <!-- 快捷操作 -->
    <div class="nav">
        <a href="add.jsp">添加入场记录</a>
        <a href="parkingStats">查看所有记录</a>
    </div>

    <!-- 按车牌号快速查询 -->
    <div class="search">
        <form method="get" action="parkingStats">
            <label>快速查询车牌号：</label>
            <input type="text" name="carNumber" placeholder="输入车牌号">
            <button type="submit">查询</button>
        </form>
    </div>
</div>

<style>
.stats-cards {
    display: flex;
    justify-content: space-around;
    margin: 20px 0;
}
.card {
    background-color: #f0f8ff;
    padding: 20px 30px;
    border-radius: 8px;
    text-align: center;
    font-weight: bold;
    font-size: 18px;
}
.nav a {
    display: inline-block;
    margin: 10px 20px;
    padding: 10px 20px;
    background-color: #4CAF50;
    color: #fff;
    text-decoration: none;
    border-radius: 5px;
}
.nav a:hover {
    background-color: #45a049;
}
.search {
    margin: 20px 0;
    text-align: center;
}
.search input[type="text"] {
    padding: 5px 10px;
    font-size: 16px;
}
.search button {
    padding: 6px 12px;
    font-size: 16px;
    background-color: #2196F3;
    color: #fff;
    border: none;
    border-radius: 4px;
}
.search button:hover {
    background-color: #0b7dda;
}
</style>
</body>
</html>
