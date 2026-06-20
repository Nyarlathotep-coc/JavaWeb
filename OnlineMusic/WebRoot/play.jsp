<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.music.model.Music" %>
<%
    Music music = (Music) request.getAttribute("music");
    if (music == null) {
        response.sendRedirect("index");
        return;
    }
%>
<html>
<head>
    <title>播放 - <%= music.getTitle() %></title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="topbar">
    <a href="index">返回首页</a>
    <a href="favoriteList">我的收藏</a>
    <a href="logout">退出</a>
</div>

<h2>正在播放：<%= music.getTitle() %></h2>
<p>歌手：<%= music.getArtist() %></p>
<p>专辑：<%= music.getAlbum() %></p>
<img src="<%= music.getCoverUrl() %>" alt="封面" style="width:150px;height:150px;"/>
<br><br>
<audio controls autoplay>
    <source src="<%= music.getUrl() %>" type="audio/mpeg">
    您的浏览器不支持 audio 标签。
</audio>
</body>
</html>
