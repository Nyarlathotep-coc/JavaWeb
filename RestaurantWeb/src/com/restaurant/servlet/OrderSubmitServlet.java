package com.restaurant.servlet;

import com.restaurant.dao.OrderDao;
import com.restaurant.dao.OrderItemDao;
import com.restaurant.model.*;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Map;

@WebServlet("/order/submit")
public class OrderSubmitServlet extends HttpServlet {

    private OrderDao orderDao = new OrderDao();
    private OrderItemDao itemDao = new OrderItemDao();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("currentUser");
        Map<Integer, CartItem> cart =
                (Map<Integer, CartItem>) session.getAttribute("cart");

        if (user == null || cart == null || cart.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/user/menu");
            return;
        }

        BigDecimal total = new BigDecimal("0");
        for (CartItem item : cart.values()) {
            total = total.add(item.getTotalPrice());
        }

        Order order = new Order();
        order.setUserId(user.getId());
        order.setTotalPrice(total);
        order.setStatus("待处理");

        int orderId = orderDao.addOrder(order);

        for (CartItem item : cart.values()) {
            OrderItem oi = new OrderItem();
            oi.setOrderId(orderId);
            oi.setMenuId(item.getMenu().getId());
            oi.setMenuName(item.getMenu().getName());
            oi.setPrice(item.getMenu().getPrice());
            oi.setQuantity(item.getQuantity());
            itemDao.addItem(oi);
        }

        session.removeAttribute("cart"); // 清空购物车
        resp.sendRedirect(req.getContextPath() + "/order_success.jsp");
    }
}
