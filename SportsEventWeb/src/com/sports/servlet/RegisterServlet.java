package com.sports.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.sports.dao.UserDao;
import com.sports.model.User;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private UserDao userDao = new UserDao();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // 1. 判断用户名是否存在
        if (userDao.findByUsername(username) != null) {
            request.setAttribute("msg", "用户名已存在");
            request.getRequestDispatcher("/register.jsp").forward(request, response);
            return;
        }

        // 2. 注册
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setRole("user"); // 默认普通用户

        userDao.add(user);

        // 3. 注册成功 → 回登录页
        response.sendRedirect("index.jsp");
    }
}

