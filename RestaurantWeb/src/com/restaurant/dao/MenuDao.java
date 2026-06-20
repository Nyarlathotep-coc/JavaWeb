package com.restaurant.dao;

import com.restaurant.model.Menu;
import com.restaurant.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MenuDao {
    // 查询所有
    public List<Menu> listAll() {
        List<Menu> list = new ArrayList<>();
        String sql = "SELECT id, name, category, description, price, stock, created_at FROM menu ORDER BY id DESC";
        try (Connection conn = DBUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Menu m = new Menu();
                m.setId(rs.getInt("id"));
                m.setName(rs.getString("name"));
                m.setCategory(rs.getString("category"));
                m.setDescription(rs.getString("description"));
                m.setPrice(rs.getBigDecimal("price"));
                m.setStock(rs.getInt("stock"));
                m.setCreatedAt(rs.getTimestamp("created_at"));
                list.add(m);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // 根据 id 查
    public Menu findById(int id) {
        String sql = "SELECT id, name, category, description, price, stock, created_at FROM menu WHERE id = ?";
        try (Connection conn = DBUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Menu m = new Menu();
                    m.setId(rs.getInt("id"));
                    m.setName(rs.getString("name"));
                    m.setCategory(rs.getString("category"));
                    m.setDescription(rs.getString("description"));
                    m.setPrice(rs.getBigDecimal("price"));
                    m.setStock(rs.getInt("stock"));
                    m.setCreatedAt(rs.getTimestamp("created_at"));
                    return m;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // 新增
    public boolean add(Menu m) {
        String sql = "INSERT INTO menu (name, category, description, price, stock) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, m.getName());
            ps.setString(2, m.getCategory());
            ps.setString(3, m.getDescription());
            ps.setBigDecimal(4, m.getPrice());
            ps.setInt(5, m.getStock());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // 修改
    public boolean update(Menu m) {
        String sql = "UPDATE menu SET name = ?, category = ?, description = ?, price = ?, stock = ? WHERE id = ?";
        try (Connection conn = DBUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, m.getName());
            ps.setString(2, m.getCategory());
            ps.setString(3, m.getDescription());
            ps.setBigDecimal(4, m.getPrice());
            ps.setInt(5, m.getStock());
            ps.setInt(6, m.getId());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // 删除
    public void delete(int id) {
        String sql = "DELETE FROM menu WHERE id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
