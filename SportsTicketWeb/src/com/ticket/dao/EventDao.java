package com.ticket.dao;

import com.ticket.model.Event;
import com.ticket.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EventDao {

    public boolean add(Event e) {
        String sql = "INSERT INTO event(name, event_date, location, price, description) VALUES(?,?,?,?,?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, e.getName());
            ps.setString(2, e.getEventDate());
            ps.setString(3, e.getLocation());
            ps.setDouble(4, e.getPrice());
            ps.setString(5, e.getDescription());
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return false;
    }

    public boolean update(Event e) {
        String sql = "UPDATE event SET name=?, event_date=?, location=?, price=?, description=? WHERE id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, e.getName());
            ps.setString(2, e.getEventDate());
            ps.setString(3, e.getLocation());
            ps.setDouble(4, e.getPrice());
            ps.setString(5, e.getDescription());
            ps.setInt(6, e.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return false;
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM event WHERE id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return false;
    }

    public Event getById(int id) {
        String sql = "SELECT * FROM event WHERE id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Event(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("event_date"),
                        rs.getString("location"),
                        rs.getDouble("price"),
                        rs.getString("description")
                );
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return null;
    }

    public List<Event> list() {
        List<Event> list = new ArrayList<>();
        String sql = "SELECT * FROM event";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Event e = new Event(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("event_date"),
                        rs.getString("location"),
                        rs.getDouble("price"),
                        rs.getString("description")
                );
                list.add(e);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return list;
    }
}
