package com.ticket.servlet;

import com.ticket.dao.EventDao;
import com.ticket.model.Event;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/addEvent")
public class AddEventServlet extends HttpServlet {
    private EventDao eventDao = new EventDao();

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	
    	response.setContentType("text/html;charset=UTF-8");
    	request.setCharacterEncoding("UTF-8");


        String name = request.getParameter("name");
        String eventDate = request.getParameter("eventDate");
        String location = request.getParameter("location");
        double price = Double.parseDouble(request.getParameter("price"));
        String description = request.getParameter("description");

        Event e = new Event();
        e.setName(name);
        e.setEventDate(eventDate);
        e.setLocation(location);
        e.setPrice(price);
        e.setDescription(description);

        if (eventDao.add(e)) {
            response.sendRedirect("eventList");
        } else {
            request.setAttribute("msg", "ÃÌº” ß∞‹");
            request.getRequestDispatcher("addEvent.jsp").forward(request, response);
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	
    	response.setContentType("text/html;charset=UTF-8");
    	request.setCharacterEncoding("UTF-8");
        request.getRequestDispatcher("addEvent.jsp").forward(request, response);
    }
}
