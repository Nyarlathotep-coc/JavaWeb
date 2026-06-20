package com.sports.dao;

import com.sports.model.Athlete;
import com.sports.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AthleteDao {

    // 查询所有运动员
    public List<Athlete> findAll() {
        List<Athlete> list = new ArrayList<>();
        String sql = "SELECT * FROM athlete";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Athlete a = new Athlete();
                a.setId(rs.getInt("id"));
                a.setName(rs.getString("name"));
                a.setGender(rs.getString("gender"));
                a.setAge(rs.getInt("age"));
                a.setSport(rs.getString("sport"));
                list.add(a);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // 添加运动员
    public void add(Athlete athlete) {
        String sql = "INSERT INTO athlete(name, gender, age, sport) VALUES(?,?,?,?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, athlete.getName());
            ps.setString(2, athlete.getGender());
            ps.setInt(3, athlete.getAge());
            ps.setString(4, athlete.getSport());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 删除运动员
    public void delete(int id) {
        String sql = "DELETE FROM athlete WHERE id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
