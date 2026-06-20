package com.restaurant.servlet;

import com.restaurant.dao.UserDao;
import com.restaurant.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private UserDao userDao = new UserDao();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        User u = new User();
        u.setUsername(req.getParameter("username"));
        u.setPassword(req.getParameter("password"));
        u.setFullName(req.getParameter("fullName"));
        u.setRole("user");   // 关键：注册的一定是普通用户

        userDao.addUser(u);

        // 注册成功，跳回登录
        resp.sendRedirect(req.getContextPath() + "/login.jsp");
    }
}
