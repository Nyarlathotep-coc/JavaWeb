package com.ticket.servlet;

import com.ticket.dao.EventDao;
import com.ticket.model.Event;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/updateEvent")
public class UpdateEventServlet extends HttpServlet {
    private EventDao eventDao = new EventDao();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	
    	response.setContentType("text/html;charset=UTF-8");
    	request.setCharacterEncoding("UTF-8");

        int id = Integer.parseInt(request.getParameter("id"));
        Event event = eventDao.getById(id);
        request.setAttribute("event", event);
        request.getRequestDispatcher("updateEvent.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	
    	response.setContentType("text/html;charset=UTF-8");
    	request.setCharacterEncoding("UTF-8");

        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String eventDate = request.getParameter("eventDate");
        String location = request.getParameter("location");
        double price = Double.parseDouble(request.getParameter("price"));
        String description = request.getParameter("description");

        Event e = new Event();
        e.setId(id);
        e.setName(name);
        e.setEventDate(eventDate);
        e.setLocation(location);
        e.setPrice(price);
        e.setDescription(description);

        if (eventDao.update(e)) {
            response.sendRedirect("eventList");
        } else {
            request.setAttribute("msg", "¸üÐÂÊ§°Ü");
            request.getRequestDispatcher("updateEvent.jsp").forward(request, response);
        }
    }
}
