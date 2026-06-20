package com.music.servlet;

import com.music.dao.UserDao;
import com.music.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private UserDao userDao = new UserDao();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String nickname = request.getParameter("nickname");

        User user = new User(username, password, nickname);
        boolean success = userDao.addUser(user);

        if (success) {
            response.sendRedirect("login.jsp");
        } else {
            request.setAttribute("msg", "注册失败，用户名可能已存在");
            request.getRequestDispatcher("register.jsp").forward(request, response);
        }
    }
}
