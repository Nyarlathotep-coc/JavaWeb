package com.sports.servlet;

import com.sports.dao.EventDao;
import com.sports.model.Event;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/user/event")
public class UserEventServlet extends HttpServlet {
    private EventDao dao = new EventDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Event> list = dao.findAll();
        request.setAttribute("eventList", list);
        request.getRequestDispatcher("/user_event_list.jsp").forward(request, response);
    }
}
