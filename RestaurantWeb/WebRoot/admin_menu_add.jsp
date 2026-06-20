<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>新增菜品</title>
    <style>
        body {
            font-family: Arial, Helvetica, sans-serif;
            background: #f6f7fb;
            margin: 0;
            padding: 0;
        }
        .topbar {
            background: #333;
            color: #fff;
            padding: 12px 20px;
        }
        .container {
            max-width: 500px;
            margin: 30px auto;
            background: #fff;
            padding: 20px 24px;
            border-radius: 6px;
            box-shadow: 0 4px 10px rgba(0,0,0,.08);
        }
        h2 {
            margin-top: 0;
            text-align: center;
        }
        .form-group {
            margin-bottom: 14px;
        }
        label {
            display: block;
            margin-bottom: 6px;
            font-weight: bold;
        }
        input, textarea {
            width: 100%;
            padding: 8px;
            box-sizing: border-box;
            border: 1px solid #ccc;
            border-radius: 4px;
        }
        textarea {
            resize: vertical;
        }
        .btn {
            display: inline-block;
            padding: 8px 16px;
            border-radius: 4px;
            border: none;
            cursor: pointer;
            text-decoration: none;
        }
        .btn-submit {
            background: #409eff;
            color: #fff;
            width: 100%;
            font-size: 16px;
        }
        .btn-back {
            margin-top: 10px;
            display: block;
            text-align: center;
            color: #409eff;
        }
    </style>
</head>
<body>

<div class="topbar">餐饮管理系统 - 新增菜品</div>

<div class="container">
    <h2>新增菜品</h2>

    <form method="post" action="<%= request.getContextPath() %>/admin/menu/add">
        <div class="form-group">
            <label>菜品名称</label>
            <input type="text" name="name" required>
        </div>

        <div class="form-group">
            <label>分类</label>
            <input type="text" name="category">
        </div>

        <div class="form-group">
            <label>描述</label>
            <textarea name="description" rows="3"></textarea>
        </div>

        <div class="form-group">
            <label>价格</label>
            <input type="number" name="price" step="0.01" required>
        </div>

        <div class="form-group">
            <label>库存</label>
            <input type="number" name="stock" required>
        </div>

        <button type="submit" class="btn btn-submit">保存</button>
    </form>

    <a href="<%= request.getContextPath() %>/admin/menu" class="btn-back">
        ← 返回菜品管理
    </a>
</div>

</body>
</html>
