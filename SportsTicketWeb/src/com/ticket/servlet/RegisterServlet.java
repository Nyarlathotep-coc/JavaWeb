package com.ticket.servlet;

import com.ticket.dao.UserDao;
import com.ticket.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String email = request.getParameter("email");

        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setEmail(email);
        user.setRole("user"); // 默认普通用户

        UserDao dao = new UserDao();
        boolean success = dao.register(user);

        if (success) {
            request.setAttribute("msg", "注册成功，请登录");
            request.getRequestDispatcher("/userLogin.jsp").forward(request, response);
        } else {
            request.setAttribute("msg", "用户名已存在");
            request.getRequestDispatcher("/register.jsp").forward(request, response);
        }
    }
}
