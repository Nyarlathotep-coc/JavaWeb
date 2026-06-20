package com.restaurant.servlet;

import com.restaurant.dao.OrderDao;
import com.restaurant.model.Order;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/admin/orders")
public class AdminOrderListServlet extends HttpServlet {

    private OrderDao orderDao = new OrderDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        List<Order> orders = orderDao.findAll();
        req.setAttribute("orders", orders);
        req.getRequestDispatcher("/admin_order_list.jsp")
           .forward(req, resp);
    }
}
