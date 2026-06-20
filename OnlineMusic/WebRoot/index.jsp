<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.music.model.User" %>
<%@ page import="java.util.List" %>
<%@ page import="com.music.model.Music" %>
<%
    User user = (User) session.getAttribute("currentUser");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }
    List<Music> musicList = (List<Music>) request.getAttribute("musicList");
%>
<html>
<head>
    <title>首页</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<form action="search" method="get" style="margin:10px 0;">
    <input type="text" name="keyword" placeholder="搜索歌名或歌手">
    <button type="submit">搜索</button>
</form>

<div class="topbar">
    <h2>欢迎，<%= user.getNickname() %>！</h2>
    <a href="logout">退出</a>
    <a href="upload">上传音乐</a>
    <a href="favoriteList">我的收藏</a>
    <a href="topCharts.jsp">推荐热曲top4</a> <!-- 新增入口 -->
</div>


<h3>音乐列表</h3>
<table>
    <tr>
        <th>封面</th>
        <th>歌名</th>
        <th>歌手</th>
        <th>专辑</th>
        <th>操作</th>
    </tr>
    <%
        if (musicList != null && !musicList.isEmpty()) {
            for (Music m : musicList) {
    %>
    <tr>
        <td><img src="<%= m.getCoverUrl() %>" alt="封面"/></td>
        <td><%= m.getTitle() %></td>
        <td><%= m.getArtist() %></td>
        <td><%= m.getAlbum() %></td>
        <td>
            <a href="play?url=<%= m.getUrl() %>">播放</a> |
            <a href="favorite?musicId=<%= m.getId() %>">收藏</a>
        </td>
    </tr>
    <%
            }
        } else {
    %>
    <tr>
        <td colspan="5">暂无音乐</td>
    </tr>
    <%
        }
    %>
</table>
</body>
</html>
