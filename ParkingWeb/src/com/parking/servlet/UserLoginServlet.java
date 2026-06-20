package com.parking.servlet;

import com.parking.dao.UserDao;
import com.parking.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/userLogin")
public class UserLoginServlet extends HttpServlet {
    private UserDao dao = new UserDao();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        User user = dao.login(username, password);
        if(user != null){
            HttpSession session = request.getSession();
            session.setAttribute("user", user);
            response.sendRedirect("userRecords"); // 登录成功跳转车主记录页
        } else {
            request.setAttribute("msg", "用户名或密码错误");
            request.getRequestDispatcher("userLogin.jsp").forward(request, response);
        }
    }
}
