package com.restaurant.servlet;

import com.restaurant.dao.OrderItemDao;
import com.restaurant.model.OrderItem;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/admin/order/detail")
public class AdminOrderDetailServlet extends HttpServlet {

    private OrderItemDao itemDao = new OrderItemDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int orderId = Integer.parseInt(req.getParameter("id"));
        List<OrderItem> items = itemDao.findByOrderId(orderId);
        req.setAttribute("items", items);
        req.getRequestDispatcher("/admin_order_detail.jsp")
           .forward(req, resp);
    }
}
