<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>上传音乐</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">
    <h2>上传音乐</h2>
    <form action="upload" method="post" enctype="multipart/form-data">
        <input type="text" name="title" placeholder="歌名" required/>
        <input type="text" name="artist" placeholder="歌手"/>
        <input type="text" name="album" placeholder="专辑"/>
        <label>音乐文件：</label>
        <input type="file" name="musicFile" accept="audio/*" required/>
        <label>封面图片：</label>
        <input type="file" name="coverFile" accept="image/*" required/>
        <input type="submit" value="上传"/>
    </form>
</div>
</body>
</html>
