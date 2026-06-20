<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*, com.parking.model.ParkingRecord" %>
<html>
<head>
    <title>停车记录列表</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">
<a href="logout" style="float:right; margin-top:-50px;">退出登录</a>
    <h2>停车记录列表</h2>

    <!-- 统计 -->
    <div class="stats">
        <p>当前在场车辆数：<strong><%=request.getAttribute("inPlaceCount")%></strong></p>
        <p>今日入场车辆数：<strong><%=request.getAttribute("todayInCount")%></strong></p>
        <p>今日收入：<strong><%=request.getAttribute("todayIncome")%></strong></p>
    </div>

    <!-- 筛选 -->
    <form method="get" action="parkingStats">
        <input type="text" name="carNumber" placeholder="车牌号" value="<%=request.getAttribute("filterCar")%>">
        <select name="status">
            <option value="">全部</option>
            <option value="未出场" <%= "未出场".equals(request.getAttribute("filterStatus")) ? "selected" : "" %>>未出场</option>
            <option value="已出场" <%= "已出场".equals(request.getAttribute("filterStatus")) ? "selected" : "" %>>已出场</option>
        </select>
        <button type="submit">筛选</button>
        <a href="parkingStats">重置</a>
    </form>

    <!-- 表格 -->
    <table>
        <tr>
            <th>ID</th>
            <th>车牌号</th>
            <th>入场时间</th>
            <th>出场时间</th>
            <th>费用</th>
            <th>状态</th>
            <th>车型</th>
            <th>会员</th>
            <th>操作</th>
        </tr>
        <%
            List<ParkingRecord> records = (List<ParkingRecord>)request.getAttribute("records");
            if(records != null){
                for(ParkingRecord r : records){
        %>
        <tr>
            <td><%=r.getId()%></td>
            <td><%=r.getCarNumber()%></td>
            <td><%=r.getEntryTime()%></td>
            <td><%=r.getExitTime()!=null?r.getExitTime():"-" %></td>
            <td><%=r.getFee()%></td>
            <td class="<%= "未出场".equals(r.getStatus()) ? "status-unchecked" : "" %>"><%=r.getStatus()%></td>
            <td><%=r.getCarType()!=null?r.getCarType():"-" %></td>
            <td><%=r.isMember()?"是":"否"%></td>
            <td>
                <%
                    if("未出场".equals(r.getStatus())){
                %>
                <form action="updateParking" method="post" style="display:inline;">
                    <input type="hidden" name="id" value="<%=r.getId()%>">
                    <button type="submit">出场结算</button>
                </form>
                <%
                    }
                %>
                <a class="delete-link" href="deleteParking?id=<%=r.getId()%>" onclick="return confirm('确定删除吗？');">删除</a>
            </td>
        </tr>
        <%
                }
            }
        %>
    </table>

    <a href="index.jsp" class="return-home">返回首页</a>
    
    
</div>
</body>
</html>
