package com.ticket.dao;

import com.ticket.model.Order;
import com.ticket.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderDao {

    public boolean add(Order order) {
        String sql = "INSERT INTO `order`(user_id, ticket_id, event_id, amount, total_price) VALUES(?,?,?,?,?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, order.getUserId());
            ps.setInt(2, order.getTicketId());
            ps.setInt(3, order.getEventId());
            ps.setInt(4, order.getAmount());
            ps.setDouble(5, order.getTotalPrice());
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return false;
    }

    public List<Order> listByUser(int userId) {
        List<Order> list = new ArrayList<>();
        String sql = "SELECT * FROM `order` WHERE user_id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Order o = new Order(
                        rs.getInt("id"),
                        rs.getInt("user_id"),
                        rs.getInt("ticket_id"),
                        rs.getInt("event_id"),
                        rs.getInt("amount"),
                        rs.getDouble("total_price"),
                        rs.getString("order_date")
                );
                list.add(o);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return list;
    }
}
