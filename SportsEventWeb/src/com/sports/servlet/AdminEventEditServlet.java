package com.sports.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.sports.dao.EventDao;
import com.sports.model.Event;

@WebServlet("/admin/event/edit")
public class AdminEventEditServlet extends HttpServlet {

    private EventDao dao = new EventDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        Event e = dao.findById(id);

        request.setAttribute("event", e);
        request.getRequestDispatcher("/admin_event_edit.jsp")
               .forward(request, response);
    }
}

