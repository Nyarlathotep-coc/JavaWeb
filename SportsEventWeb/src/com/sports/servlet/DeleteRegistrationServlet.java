package com.sports.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.sports.dao.RegistrationDao;
import com.sports.model.User;

@WebServlet("/user/deleteRegistration")
public class DeleteRegistrationServlet extends HttpServlet {
    private RegistrationDao dao = new RegistrationDao();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        User user = (User) request.getSession().getAttribute("user");
        if(user == null){
            response.sendRedirect(request.getContextPath() + "/user_login.jsp");
            return;
        }

        int eventId = Integer.parseInt(request.getParameter("eventId"));
        dao.delete(user.getId(), eventId);

        response.sendRedirect(request.getContextPath() + "/user/myRegistrations");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doPost(request, response);
    }
}

