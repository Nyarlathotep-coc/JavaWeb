package com.job.servlet;

import com.job.dao.UserDao;
import com.job.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        User user = new User(username, password, "user");
        UserDao dao = new UserDao();

        if (dao.register(user)) {
            response.sendRedirect("login.jsp");
        } else {
            request.setAttribute("error", "注册失败，用户名可能已存在");
            request.getRequestDispatcher("register.jsp").forward(request, response);
        }
    }
}
