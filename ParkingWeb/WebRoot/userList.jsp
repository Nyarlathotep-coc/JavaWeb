<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*, com.parking.model.ParkingRecord" %>
<html>
<head>
    <title>我的停车记录</title>
    <link rel="stylesheet" href="css/style.css">
    <style>
        /* 小提示样式 */
        .tip {
            text-align: center;
            margin-bottom: 15px;
            font-weight: bold;
            color: #FF4500;
        }
        .duration {
            font-size: 0.9em;
            color: #555;
        }
    </style>
</head>
<body>
<div class="container">
<h2>我的停车记录</h2>

<%
    // 安全获取属性，避免 NullPointerException
    Number hourlyRateObj = (Number)request.getAttribute("hourlyRate");
    double hourlyRate = (hourlyRateObj != null) ? hourlyRateObj.doubleValue() : 5.0;

    Number inPlaceCountObj = (Number)request.getAttribute("inPlaceCount");
    int inPlaceCount = (inPlaceCountObj != null) ? inPlaceCountObj.intValue() : 0;

    Number totalTimesObj = (Number)request.getAttribute("totalTimes");
    int totalTimes = (totalTimesObj != null) ? totalTimesObj.intValue() : 0;

    Number totalFeeObj = (Number)request.getAttribute("totalFee");
    double totalFee = (totalFeeObj != null) ? totalFeeObj.doubleValue() : 0.0;

    Number totalParkingHoursObj = (Number)request.getAttribute("totalParkingHours");
    int totalParkingHours = (totalParkingHoursObj != null) ? totalParkingHoursObj.intValue() : 0;

    Number totalParkingMinutesObj = (Number)request.getAttribute("totalParkingMinutes");
    int totalParkingMinutes = (totalParkingMinutesObj != null) ? totalParkingMinutesObj.intValue() : 0;

    List<ParkingRecord> records = (List<ParkingRecord>)request.getAttribute("records");

    // 随机停车小贴士
    String[] tips = {
        "今日提示：晚上7点后车位较少，建议早些出行",
        "今日提示：雨天停车注意安全",
        "今日提示：高峰期请错峰停车，避免拥堵",
        "今日提示：会员可享受5%折扣"
    };
    Random rand = new Random();
    String tip = tips[rand.nextInt(tips.length)];

    boolean hasUnExited = false; // 用于最近出场提醒
    if(records != null){
        for(ParkingRecord r : records){
            if("未出场".equals(r.getStatus())){
                hasUnExited = true;
                break;
            }
        }
    }
%>

<!-- 最近出场提醒 -->
<% if(hasUnExited){ %>
    <div class="tip">提醒：您还有车辆未出场，预计费用 <%=hourlyRate%> 元/小时</div>
<% } %>

<!-- 随机停车小贴士 -->
<div class="tip"><%= tip %></div>

<!-- 小创意功能：统计信息 -->
<div class="stats">
    <p>当前在场车辆数：<strong><%=inPlaceCount%></strong></p>
    <p>历史停车次数：<strong><%=totalTimes%></strong></p>
    <p>总消费：<strong><%=totalFee%> 元</strong></p>
    <p>历史累计停车时长：<strong><%=totalParkingHours%>h <%=totalParkingMinutes%>m</strong></p>
</div>

<table>
    <tr>
        <th>车牌号</th>
        <th>入场时间</th>
        <th>出场时间</th>
        <th>预计费用</th>
        <th>实际费用</th>
        <th>停车时长</th>
        <th>状态</th>
        <th>车型</th>
        <th>会员折扣</th>
    </tr>
    <%
        if(records != null){
            for(ParkingRecord r : records){
                String estimatedFee = "-";
                String durationStr = "-";
                if("未出场".equals(r.getStatus()) && r.getEntryTime() != null){
                    long diffMs = new Date().getTime() - r.getEntryTime().getTime();
                    double hours = Math.ceil(diffMs / (1000.0 * 60 * 60));
                    estimatedFee = String.format("%.2f", hours * hourlyRate);

                    long diffMinutes = diffMs / (1000 * 60);
                    long h = diffMinutes / 60;
                    long m = diffMinutes % 60;
                    durationStr = h + "h " + m + "m";
                } else if(r.getEntryTime()!=null && r.getExitTime()!=null){
                    long diffMs = r.getExitTime().getTime() - r.getEntryTime().getTime();
                    long diffMinutes = diffMs / (1000 * 60);
                    long h = diffMinutes / 60;
                    long m = diffMinutes % 60;
                    durationStr = h + "h " + m + "m";
                }
    %>
    <tr>
        <td><%=r.getCarNumber()%></td>
        <td><%=r.getEntryTime()!=null?r.getEntryTime():"-" %></td>
        <td><%=r.getExitTime()!=null?r.getExitTime():"-" %></td>
        <td><%=estimatedFee %></td>
        <td><%=r.getFee()%></td>
        <td class="duration"><%=durationStr%></td>
        <td><%=r.getStatus()!=null?r.getStatus():"-" %></td>
        <td><%=r.getCarType()!=null?r.getCarType():"-" %></td>
        <td><%=r.isMember()?"享受会员优惠":"-" %></td>
    </tr>
    <%
            }
        }
    %>
</table>

<a href="userLogin.jsp" class="return-home">退出登录</a>
</div>
</body>
</html>
