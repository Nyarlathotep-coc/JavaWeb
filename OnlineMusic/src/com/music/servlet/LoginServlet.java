package com.music.servlet;

import com.music.dao.UserDao;
import com.music.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private UserDao userDao = new UserDao();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        User user = userDao.getUserByUsername(username);
        if (user != null && user.getPassword().equals(password)) {
            HttpSession session = request.getSession();
            session.setAttribute("currentUser", user);
            
            // 新增角色分流
            if ("admin".equals(user.getRole())) {
                response.sendRedirect("adminIndex.jsp"); // 管理员首页
            } else {
                response.sendRedirect("index"); // 用户首页
            }
        } else {
            request.setAttribute("msg", "用户名或密码错误！");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }

    }
}
