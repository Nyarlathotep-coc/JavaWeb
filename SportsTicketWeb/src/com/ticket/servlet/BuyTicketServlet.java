package com.ticket.servlet;

import com.ticket.dao.OrderDao;
import com.ticket.dao.TicketDao;
import com.ticket.dao.EventDao;
import com.ticket.model.Order;
import com.ticket.model.Ticket;
import com.ticket.model.User;
import com.ticket.model.Event;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/buyTicket")
public class BuyTicketServlet extends HttpServlet {
    private TicketDao ticketDao = new TicketDao();
    private OrderDao orderDao = new OrderDao();
    private EventDao eventDao = new EventDao();

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect("userLogin.jsp");
            return;
        }

        int ticketId = Integer.parseInt(request.getParameter("ticketId"));
        int amount = Integer.parseInt(request.getParameter("amount"));

        Ticket ticket = ticketDao.getById(ticketId);
        if (ticket == null || !"available".equals(ticket.getStatus())) {
            Event event = ticket != null ? eventDao.getById(ticket.getEventId()) : null;
            List<Ticket> tickets = event != null ? ticketDao.listByEvent(event.getId()) : null;
            request.setAttribute("msg", "该票已被购买");
            request.setAttribute("tickets", tickets);
            request.setAttribute("event", event);
            request.getRequestDispatcher("ticketList.jsp").forward(request, response);
            return;
        }

        // 创建订单
        Order order = new Order();
        order.setUserId(user.getId());
        order.setTicketId(ticket.getId());
        order.setEventId(ticket.getEventId());
        order.setAmount(amount);
        order.setTotalPrice(ticket.getPrice() * amount);

        if (orderDao.add(order)) {
            // 更新票务状态为 sold
            ticketDao.updateStatus(ticketId, "sold");

            // 购票成功后仍停留在票务列表
            Event event = eventDao.getById(ticket.getEventId());
            List<Ticket> tickets = ticketDao.listByEvent(event.getId());
            request.setAttribute("msg", "购票成功");
            request.setAttribute("tickets", tickets);
            request.setAttribute("event", event);
            request.getRequestDispatcher("ticketList.jsp").forward(request, response);

        } else {
            Event event = eventDao.getById(ticket.getEventId());
            List<Ticket> tickets = ticketDao.listByEvent(event.getId());
            request.setAttribute("msg", "购买失败，请重试");
            request.setAttribute("tickets", tickets);
            request.setAttribute("event", event);
            request.getRequestDispatcher("ticketList.jsp").forward(request, response);
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}
