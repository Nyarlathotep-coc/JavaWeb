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
import java.util.List;

@WebServlet("/user/menu")
public class UserMenuServlet extends HttpServlet {
    private MenuDao menuDao = new MenuDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User u = (User) req.getSession().getAttribute("currentUser");
        if (u == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        List<Menu> list = menuDao.listAll();
        req.setAttribute("menus", list);
        req.getRequestDispatcher("/user_menu.jsp").forward(req, resp);
    }
}
