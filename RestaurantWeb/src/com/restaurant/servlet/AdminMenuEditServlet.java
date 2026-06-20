package com.restaurant.servlet;

import com.restaurant.dao.MenuDao;
import com.restaurant.model.Menu;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/menu/edit")
public class AdminMenuEditServlet extends HttpServlet {

    private MenuDao menuDao = new MenuDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        Menu menu = menuDao.findById(id);

        req.setAttribute("menu", menu);
        req.getRequestDispatcher("/admin_menu_edit.jsp")
           .forward(req, resp);
    }
}
