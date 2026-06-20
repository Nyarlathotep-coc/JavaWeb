package com.restaurant.servlet;

import com.restaurant.dao.MenuDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/menu/delete")
public class AdminMenuDeleteServlet extends HttpServlet {

    private MenuDao menuDao = new MenuDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        menuDao.delete(id);

        // 删除完成后返回菜单列表
        resp.sendRedirect(req.getContextPath() + "/admin/menu");
    }
}
