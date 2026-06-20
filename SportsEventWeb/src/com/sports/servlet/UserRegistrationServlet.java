package com.sports.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.sports.dao.RegistrationDao;
import com.sports.model.Event;
import com.sports.model.User;

@WebServlet("/user/myRegistrations")
public class UserRegistrationServlet extends HttpServlet {
    private RegistrationDao dao = new RegistrationDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        User user = (User) request.getSession().getAttribute("user");
        if(user == null){
            response.sendRedirect(request.getContextPath() + "/user_login.jsp");
            return;
        }

        List<Event> myEvents = dao.findEventsByUserId(user.getId());
        request.setAttribute("myEvents", myEvents);
        request.getRequestDispatcher("/user_registration_list.jsp").forward(request, response);
    }
}

