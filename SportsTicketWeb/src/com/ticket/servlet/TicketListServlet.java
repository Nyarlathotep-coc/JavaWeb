package com.ticket.servlet;

import com.ticket.dao.TicketDao;
import com.ticket.model.Ticket;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/ticketList")
public class TicketListServlet extends HttpServlet {
    private TicketDao ticketDao = new TicketDao();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	
    	response.setContentType("text/html;charset=UTF-8");
    	request.setCharacterEncoding("UTF-8");

        int eventId = Integer.parseInt(request.getParameter("eventId"));
        List<Ticket> tickets = ticketDao.listByEvent(eventId);
        request.setAttribute("tickets", tickets);
        request.setAttribute("eventId", eventId);
        request.getRequestDispatcher("ticketList.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	response.setContentType("text/html;charset=UTF-8");
    	request.setCharacterEncoding("UTF-8");
        doGet(request, response);
    }
}
