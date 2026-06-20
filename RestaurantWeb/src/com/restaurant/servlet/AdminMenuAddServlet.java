package com.restaurant.servlet;

import com.restaurant.dao.MenuDao;
import com.restaurant.model.Menu;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;

@WebServlet("/admin/menu/add")
public class AdminMenuAddServlet extends HttpServlet {

    private MenuDao menuDao = new MenuDao();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        Menu m = new Menu();
        m.setName(req.getParameter("name"));
        m.setCategory(req.getParameter("category"));
        m.setDescription(req.getParameter("description"));
        m.setPrice(new BigDecimal(req.getParameter("price")));
        m.setStock(Integer.parseInt(req.getParameter("stock")));

        menuDao.add(m);

        // 回到菜单管理页
        resp.sendRedirect(req.getContextPath() + "/admin/menu");
    }
}
