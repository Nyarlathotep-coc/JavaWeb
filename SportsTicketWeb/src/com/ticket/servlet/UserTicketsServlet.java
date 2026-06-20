package com.ticket.servlet;

import com.ticket.dao.OrderDao;
import com.ticket.model.Order;
import com.ticket.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/userTickets")
public class UserTicketsServlet extends HttpServlet {
    private OrderDao orderDao = new OrderDao();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect("userLogin.jsp");
            return;
        }

        // 查询当前用户订单
        List<Order> orders = orderDao.listByUser(user.getId());
        request.setAttribute("orders", orders);
        request.getRequestDispatcher("userTickets.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
