<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.restaurant.model.Menu" %>

<%
    String uri = request.getRequestURI();
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>菜品管理</title>
    <style>
        body { font-family: Arial; background:#fafafa; }

        /* 顶部操作栏 */
        .top-actions {
            padding: 12px;
            background: #fff;
            border: 1px solid #ddd;
            border-radius: 6px;
            margin-bottom: 14px;
        }

        table {
            border-collapse: collapse;
            width:100%;
            background:#fff;
        }
        th, td {
            border:1px solid #ddd;
            padding:8px;
        }
        th {
            background:#f4f4f4;
        }

        /* 按钮 */
        .btn {
            display: inline-block;
            padding: 6px 12px;
            margin-right: 6px;
            border: 1px solid #ccc;
            border-radius: 4px;
            background: #fff;
            color: #333;
            text-decoration: none;
            cursor: pointer;
            font-size: 14px;
        }
        .btn:hover {
            background: #f5f5f5;
        }

        .btn-primary {
            border-color: #8ab4f8;
            color: #1a73e8;
        }

        .btn-danger {
            border-color: #e0a0a0;
            color: #a94442;
        }

        /* 当前页高亮 */
        .active {
            background: #1a73e8;
            color: #fff;
            border-color: #1a73e8;
        }
        
    </style>
</head>
<body>

<h2>菜品管理（管理员）</h2>

<div class="top-actions">
    <a class="btn <%= uri.contains("/admin/menu") ? "active" : "btn-primary" %>"
       href="<%= request.getContextPath() %>/admin/menu">
        菜品管理
    </a>

    <a class="btn <%= uri.contains("/admin/orders") ? "active" : "btn-primary" %>"
       href="<%= request.getContextPath() %>/admin/orders">
        订单管理
    </a>

    <a class="btn"
       href="<%= request.getContextPath() %>/admin/menu/addPage">
        新增菜品
    </a>

    <!-- 退出登录 -->
    <a class="btn btn-danger"
       style="float:right;"
       href="<%= request.getContextPath() %>/logout"
       onclick="return confirm('确定要退出登录吗？');">
        退出登录
    </a>
</div>


<table>
    <tr>
        <th>ID</th>
        <th>名称</th>
        <th>分类</th>
        <th>价格</th>
        <th>库存</th>
        <th>操作</th>
    </tr>

<%
    List<Menu> list = (List<Menu>) request.getAttribute("menus");
    if (list != null) {
        for (Menu m : list) {
%>
    <tr>
        <td><%= m.getId() %></td>
        <td><%= m.getName() %></td>
        <td><%= m.getCategory() %></td>
        <td><%= m.getPrice() %></td>
        <td><%= m.getStock() %></td>
        <td>
            <a class="btn btn-primary"
               href="<%= request.getContextPath() %>/admin/menu/edit?id=<%= m.getId() %>">
                编辑
            </a>
            <a class="btn btn-danger"
               href="<%= request.getContextPath() %>/admin/menu/delete?id=<%= m.getId() %>"
               onclick="return confirm('确认删除该菜品吗？');">
                删除
            </a>
        </td>
    </tr>
<%
        }
    }
%>
</table>

</body>
</html>
