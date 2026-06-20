<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.music.model.User" %>
<%@ page import="com.music.model.Music" %>
<%@ page import="java.util.ArrayList" %>
<%
    User user = (User) session.getAttribute("currentUser");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    // 写死排行榜
    ArrayList<Music> topList = new ArrayList<>();
    topList.add(new Music("稻香", "周杰伦", "稻香", "upload/稻香.mp3", "upload/稻香.jpg"));
    topList.add(new Music("晴天", "周杰伦", "晴天", "upload/晴天.mp3", "upload/晴天.jpg"));
    topList.add(new Music("如愿", "王菲", "如愿", "upload/如愿.mp3", "upload/如愿.jpg"));
    topList.add(new Music("无名的人", "毛不易", "无名的人", "upload/无名的人.mp3", "upload/无名的人.jpg"));
%>

<html>
<head>
    <title>推荐热曲top4</title>
    <style>
        body { font-family: Arial; }
        table { border-collapse: collapse; width: 80%; margin: 20px auto; }
        th, td { border: 1px solid #ccc; padding: 8px; text-align: center; }
        img { width: 50px; height: 50px; }
        h2 { text-align: center; }
        .topbar { text-align: center; margin-bottom: 20px; }
        .topbar a { margin: 0 10px; }
        button { padding: 4px 10px; }
        audio { width: 100%; margin-top: 20px; }
    </style>
</head>
<body>

<div class="topbar">
    <a href="index.jsp">首页</a>
    <a href="topCharts.jsp">排行榜</a>
    <a href="logout">退出</a>
</div>

<h2>推荐热曲 Top 4</h2>

<table>
    <tr>
        <th>封面</th>
        <th>歌名</th>
        <th>歌手</th>
        <th>专辑</th>
        <th>操作</th>
    </tr>
    <%
        for (int i=0; i<topList.size(); i++) {
            Music m = topList.get(i);
    %>
    <tr>
        <td><img src="<%= m.getCoverUrl() %>" alt="封面"/></td>
        <td><%= m.getTitle() %></td>
        <td><%= m.getArtist() %></td>
        <td><%= m.getAlbum() %></td>
        <td>
            <button onclick="playSong('<%= m.getUrl() %>')">播放</button>
        </td>
    </tr>
    <%
        }
    %>
</table>

<!-- 音乐播放器 -->
<audio id="audioPlayer" controls>
    您的浏览器不支持 audio 标签。
</audio>

<script>
    function playSong(url) {
        var player = document.getElementById('audioPlayer');
        player.src = url;
        player.play();
    }
</script>

</body>
</html>
