package com.restaurant.dao;

import com.restaurant.model.OrderItem;
import com.restaurant.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class OrderItemDao {

    public void addItem(OrderItem item) {
        String sql = "INSERT INTO order_item(order_id, menu_id, menu_name, price, quantity) VALUES(?,?,?,?,?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, item.getOrderId());
            ps.setInt(2, item.getMenuId());
            ps.setString(3, item.getMenuName());
            ps.setBigDecimal(4, item.getPrice());
            ps.setInt(5, item.getQuantity());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ 根据订单ID查询明细
    public List<OrderItem> findByOrderId(int orderId) {
        List<OrderItem> list = new ArrayList<>();
        String sql = "SELECT * FROM order_item WHERE order_id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, orderId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                OrderItem oi = new OrderItem();
                oi.setId(rs.getInt("id"));
                oi.setOrderId(rs.getInt("order_id"));
                oi.setMenuId(rs.getInt("menu_id"));
                oi.setMenuName(rs.getString("menu_name"));
                oi.setPrice(rs.getBigDecimal("price"));
                oi.setQuantity(rs.getInt("quantity"));
                list.add(oi);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
