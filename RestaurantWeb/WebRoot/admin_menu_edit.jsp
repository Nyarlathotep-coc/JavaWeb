<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.restaurant.model.Menu" %>

<%
    Menu m = (Menu) request.getAttribute("menu");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>编辑菜品</title>
    <style>
        body {
            font-family: Arial, Helvetica, sans-serif;
            padding: 20px;
        }
        .form-box {
            width: 400px;
            border: 1px solid #ddd;
            padding: 20px;
            border-radius: 6px;
        }
        .form-box h2 {
            margin-top: 0;
        }
        .form-box label {
            display: block;
            margin-top: 10px;
        }
        .form-box input {
            width: 100%;
            padding: 6px;
            margin-top: 4px;
            box-sizing: border-box;
        }
        .btn {
            margin-top: 16px;
            padding: 6px 12px;
            border: 1px solid #ccc;
            background: #fff;
            cursor: pointer;
            border-radius: 4px;
        }
    </style>
</head>
<body>

<div class="form-box">
    <h2>编辑菜品</h2>

    <form action="<%= request.getContextPath() %>/admin/menu/update" method="post">
        <input type="hidden" name="id" value="<%= m.getId() %>">

        <label>名称</label>
        <input type="text" name="name" value="<%= m.getName() %>" required>

        <label>分类</label>
        <input type="text" name="category" value="<%= m.getCategory() %>">

        <label>描述</label>
        <input type="text" name="description" value="<%= m.getDescription() %>">

        <label>价格</label>
        <input type="text" name="price" value="<%= m.getPrice() %>" required>

        <label>库存</label>
        <input type="text" name="stock" value="<%= m.getStock() %>" required>

        <button class="btn" type="submit">保存修改</button>
        <a class="btn" href="<%= request.getContextPath() %>/admin/menu">返回</a>
    </form>
</div>

</body>
</html>
