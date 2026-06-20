package com.restaurant.servlet;

import com.restaurant.dao.OrderDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/order/cash")
public class AdminOrderCashServlet extends HttpServlet {

    private OrderDao orderDao = new OrderDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int orderId = Integer.parseInt(req.getParameter("id"));

        // 核心：修改订单状态
        orderDao.updateStatus(orderId, "已收银");

        resp.sendRedirect(req.getContextPath() + "/admin/orders");
    }
}
