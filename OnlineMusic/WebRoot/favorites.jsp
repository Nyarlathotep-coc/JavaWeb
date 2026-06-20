<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.music.model.User" %>
<%@ page import="com.music.model.Music" %>
<%@ page import="java.util.List" %>
<%
    User user = (User) session.getAttribute("currentUser");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }
    List<Music> favoriteList = (List<Music>) request.getAttribute("favoriteList");
%>
<html>
<head>
    <title>我的收藏</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<h2><%= user.getNickname() %>的收藏</h2>
<p><a href="index">返回首页</a> | <a href="logout">退出</a></p>

<table>
    <tr>
        <th>封面</th>
        <th>歌名</th>
        <th>歌手</th>
        <th>专辑</th>
    </tr>
    <%
        if (favoriteList != null && !favoriteList.isEmpty()) {
            for (Music m : favoriteList) {
    %>
    <tr>
        <td><img src="<%= m.getCoverUrl() %>" alt="封面"/></td>
        <td><%= m.getTitle() %></td>
        <td><%= m.getArtist() %></td>
        <td><%= m.getAlbum() %></td>
    </tr>
    <%
            }
        } else {
    %>
    <tr>
        <td colspan="4">暂无收藏</td>
    </tr>
    <%
        }
    %>
</table>
</body>
</html>
