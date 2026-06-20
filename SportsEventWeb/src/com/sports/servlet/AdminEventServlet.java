package com.sports.servlet;

import com.sports.dao.EventDao;
import com.sports.model.Event;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

@WebServlet("/admin/event")
public class AdminEventServlet extends HttpServlet {
    private EventDao dao = new EventDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("delete".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            dao.delete(id);
            response.sendRedirect("event");
            return;
        } else if ("edit".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            Event e = dao.findById(id);
            request.setAttribute("editEvent", e);
            request.getRequestDispatcher("/admin_event_manage.jsp").forward(request, response);
            return;
        }
        request.setAttribute("eventList", dao.findAll());
        request.getRequestDispatcher("/admin_event_manage.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String idStr = request.getParameter("id");
        String name = request.getParameter("name");
        String location = request.getParameter("location");
        String dateStr = request.getParameter("eventDate");
        String description = request.getParameter("description");

        Event e = new Event();
        e.setName(name);
        e.setLocation(location);
        e.setDescription(description);

        if (dateStr != null && !dateStr.isEmpty()) {
            try {
                Date date = new SimpleDateFormat("yyyy-MM-dd").parse(dateStr);
                e.setEventDate(date);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

        if (idStr != null && !idStr.isEmpty()) {
            e.setId(Integer.parseInt(idStr));
            dao.update(e);
        } else {
            dao.add(e);
        }

        response.sendRedirect("event");
    }
}
