package com.parking.dao;

import com.parking.model.AdminUser;
import com.parking.util.DBUtil;

import java.sql.*;

public class AdminDao {

    // 验证用户名密码
    public boolean validate(String username, String password){
        String sql = "SELECT * FROM admin_user WHERE username=? AND password=?";
        try(Connection conn = DBUtil.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch(SQLException e){
            e.printStackTrace();
        }
        return false;
    }
}
