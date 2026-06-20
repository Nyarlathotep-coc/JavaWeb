package com.sports.servlet;

import com.sports.dao.RegistrationDao;
import com.sports.model.Registration;
import com.sports.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/registerEvent")
public class RegistrationServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        User user = (User) request.getSession().getAttribute("user");
        if (user == null) {
        	response.sendRedirect(request.getContextPath() + "/user_login.jsp");
            return;
        }

        int eventId = Integer.parseInt(request.getParameter("eventId"));

        Registration r = new Registration();
        r.setUserId(user.getId());
        r.setEventId(eventId);

        new RegistrationDao().add(r);

        response.sendRedirect(request.getContextPath() + "/user/event");
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}
