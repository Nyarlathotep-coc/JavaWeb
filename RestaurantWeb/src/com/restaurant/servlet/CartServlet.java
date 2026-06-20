package com.restaurant.servlet;

import com.restaurant.dao.MenuDao;
import com.restaurant.model.CartItem;
import com.restaurant.model.Menu;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    private MenuDao menuDao = new MenuDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if (action == null) action = "view";

        HttpSession session = req.getSession();
        Map<Integer, CartItem> cart =
                (Map<Integer, CartItem>) session.getAttribute("cart");

        if (cart == null) {
            cart = new HashMap<>();
            session.setAttribute("cart", cart);
        }

        if ("add".equals(action)) {
            int menuId = Integer.parseInt(req.getParameter("menuId"));
            Menu menu = menuDao.findById(menuId);

            if (menu != null) {
                if (cart.containsKey(menuId)) {
                    CartItem item = cart.get(menuId);
                    item.setQuantity(item.getQuantity() + 1);
                } else {
                    cart.put(menuId, new CartItem(menu, 1));
                }
            }
            resp.sendRedirect(req.getContextPath() + "/user/menu");
            return;
        }

        if ("remove".equals(action)) {
            int menuId = Integer.parseInt(req.getParameter("menuId"));
            cart.remove(menuId);
            resp.sendRedirect(req.getContextPath() + "/cart");
            return;
        }

        // 查看购物车
        req.getRequestDispatcher("/cart.jsp").forward(req, resp);
    }
}
