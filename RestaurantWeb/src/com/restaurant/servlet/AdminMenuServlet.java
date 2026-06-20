package com.restaurant.servlet;

import com.restaurant.dao.MenuDao;
import com.restaurant.model.Menu;
import com.restaurant.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@WebServlet("/admin/menu")
public class AdminMenuServlet extends HttpServlet {
    private MenuDao menuDao = new MenuDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 权限检查
        User u = (User) req.getSession().getAttribute("currentUser");
        if (u == null || !"admin".equals(u.getRole())) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        String action = req.getParameter("action");
        if (action == null || action.isEmpty()) action = "list";

        switch (action) {
            case "addForm":
                req.getRequestDispatcher("/admin_menu_form.jsp").forward(req, resp);
                break;
            case "editForm":
                int id = Integer.parseInt(req.getParameter("id"));
                Menu m = menuDao.findById(id);
                req.setAttribute("menu", m);
                req.getRequestDispatcher("/admin_menu_form.jsp").forward(req, resp);
                break;
            case "delete":
                int delId = Integer.parseInt(req.getParameter("id"));
                menuDao.delete(delId);
                resp.sendRedirect(req.getContextPath() + "/admin/menu");
                break;
            default:
                List<Menu> list = menuDao.listAll();
                req.setAttribute("menus", list);
                req.getRequestDispatcher("/admin_menu_list.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 处理新增与修改
        User u = (User) req.getSession().getAttribute("currentUser");
        if (u == null || !"admin".equals(u.getRole())) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        req.setCharacterEncoding("UTF-8");
        String idStr = req.getParameter("id");
        String name = req.getParameter("name");
        String category = req.getParameter("category");
        String description = req.getParameter("description");
        String priceStr = req.getParameter("price");
        String stockStr = req.getParameter("stock");

        Menu m = new Menu();
        m.setName(name);
        m.setCategory(category);
        m.setDescription(description);
        try {
            m.setPrice(new BigDecimal(priceStr));
        } catch (Exception e) {
            m.setPrice(new BigDecimal("0"));
        }
        try {
            m.setStock(Integer.parseInt(stockStr));
        } catch (Exception e) {
            m.setStock(0);
        }

        if (idStr == null || idStr.isEmpty()) {
            // 新增
            menuDao.add(m);
        } else {
            m.setId(Integer.parseInt(idStr));
            menuDao.update(m);
        }
        resp.sendRedirect(req.getContextPath() + "/admin/menu");
    }
}
