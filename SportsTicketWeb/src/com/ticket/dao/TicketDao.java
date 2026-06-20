package com.ticket.dao;

import com.ticket.model.Ticket;
import com.ticket.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TicketDao {

    public List<Ticket> listByEvent(int eventId) {
        List<Ticket> list = new ArrayList<>();
        String sql = "SELECT * FROM ticket WHERE event_id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, eventId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Ticket t = new Ticket(
                        rs.getInt("id"),
                        rs.getInt("event_id"),
                        rs.getString("seat_number"),
                        rs.getDouble("price"),
                        rs.getString("status")
                );
                list.add(t);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return list;
    }

    public Ticket getById(int id) {
        String sql = "SELECT * FROM ticket WHERE id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Ticket(
                        rs.getInt("id"),
                        rs.getInt("event_id"),
                        rs.getString("seat_number"),
                        rs.getDouble("price"),
                        rs.getString("status")
                );
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return null;
    }

    public boolean updateStatus(int id, String status) {
        String sql = "UPDATE ticket SET status=? WHERE id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return false;
    }
}
