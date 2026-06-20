package com.ticket.dao;

import com.ticket.model.AdminUser;
import com.ticket.util.DBUtil;

import java.sql.*;

public class AdminDao {

    public AdminUser login(String username, String password) {
        String sql = "SELECT * FROM admin_user WHERE username=? AND password=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new AdminUser(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
