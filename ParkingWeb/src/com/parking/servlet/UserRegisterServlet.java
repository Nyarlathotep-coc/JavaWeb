package com.parking.servlet;

import com.parking.dao.UserDao;
import com.parking.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/userRegister")
public class UserRegisterServlet extends HttpServlet {
    private UserDao dao = new UserDao();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String carNumber = request.getParameter("carNumber");

        User u = new User();
        u.setUsername(username);
        u.setPassword(password);
        u.setCarNumber(carNumber);

        boolean success = dao.register(u);
        if(success){
            response.sendRedirect("userLogin.jsp");
        } else {
            request.setAttribute("msg", "注册失败，用户名可能已存在");
            request.getRequestDispatcher("userRegister.jsp").forward(request, response);
        }
    }
}
