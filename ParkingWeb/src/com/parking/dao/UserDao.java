package com.parking.dao;

import com.parking.model.User;
import com.parking.util.DBUtil;

import java.sql.*;

public class UserDao {

    // 验证登录
    public User login(String username, String password){
        String sql = "SELECT * FROM user WHERE username=? AND password=?";
        try(Connection conn = DBUtil.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                User u = new User();
                u.setId(rs.getInt("id"));
                u.setUsername(rs.getString("username"));
                u.setPassword(rs.getString("password"));
                u.setCarNumber(rs.getString("car_number"));
                return u;
            }
        } catch(SQLException e){
            e.printStackTrace();
        }
        return null;
    }

    // 注册车主
    public boolean register(User u){
        String sql = "INSERT INTO user (username, password, car_number) VALUES (?, ?, ?)";
        try(Connection conn = DBUtil.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, u.getUsername());
            ps.setString(2, u.getPassword());
            ps.setString(3, u.getCarNumber());
            int n = ps.executeUpdate();
            return n > 0;
        } catch(SQLException e){
            e.printStackTrace();
        }
        return false;
    }
}
