<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>音乐播放</title>
    <style>
        body { font-family: Arial; text-align: center; margin-top: 50px; }
        audio { width: 60%; }
    </style>
</head>
<body>

<h2>正在播放</h2>

<audio controls autoplay>
    <source src="<%= request.getAttribute("musicUrl") %>" type="audio/mpeg">
    浏览器不支持音频播放
</audio>

<br><br>
<a href="index">返回音乐库</a>

</body>
</html>
