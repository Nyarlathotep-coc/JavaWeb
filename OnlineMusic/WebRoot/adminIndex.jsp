<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.music.model.User" %>
<%@ page import="com.music.model.Music" %>
<%@ page import="com.music.dao.MusicDao" %>
<%@ page import="java.util.List" %>
<%
    User user = (User) session.getAttribute("currentUser");
    if (user == null || !"admin".equals(user.getRole())) {
        response.sendRedirect("login.jsp");
        return;
    }

    MusicDao musicDao = new MusicDao();
    List<Music> musicList = musicDao.getAllMusic();
%>
<html>
<head>
    <title>管理员首页</title>
    <style>
        body { font-family: Arial; }
        table { border-collapse: collapse; width: 90%; margin: 20px 0; }
        th, td { border: 1px solid #ccc; padding: 8px; text-align: center; }
        img { width: 50px; height: 50px; }
        .topbar { margin-bottom: 20px; }
        .topbar a { margin-right: 10px; }
    </style>
</head>
<body>

<div class="topbar">
    <h2>欢迎管理员：<%= user.getNickname() %></h2>
    <a href="logout">退出</a>
</div>

<h3>音乐管理列表</h3>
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
            <a href="deleteMusic?musicId=<%= m.getId() %>">删除</a>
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
