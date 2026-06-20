package com.restaurant.servlet;

import com.restaurant.dao.OrderDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/order/update")
public class AdminOrderUpdateServlet extends HttpServlet {

    private OrderDao orderDao = new OrderDao();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int orderId = Integer.parseInt(req.getParameter("id"));
        String status = req.getParameter("status");

        orderDao.updateStatus(orderId, status);
        resp.sendRedirect(req.getContextPath() + "/admin/orders");
    }
}
