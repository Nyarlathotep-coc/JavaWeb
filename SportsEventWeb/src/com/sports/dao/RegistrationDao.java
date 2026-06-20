package com.sports.dao;

import com.sports.model.Event;
import com.sports.model.Registration;
import com.sports.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class RegistrationDao {

    // 报名赛事
    public void add(Registration r) {
        String sql = "INSERT INTO registration(user_id, event_id) VALUES(?,?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, r.getUserId());
            ps.setInt(2, r.getEventId());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public List<Event> findEventsByUserId(int userId){
        List<Event> list = new ArrayList<>();
        String sql = "SELECT e.* FROM event e JOIN registration r ON e.id=r.event_id WHERE r.user_id=?";
        try(Connection conn = DBUtil.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Event e = new Event();
                e.setId(rs.getInt("id"));
                e.setName(rs.getString("name"));
                e.setLocation(rs.getString("location"));
                e.setEventDate(rs.getDate("event_date"));
                e.setDescription(rs.getString("description"));
                list.add(e);
            }
        } catch(Exception ex){
            ex.printStackTrace();
        }
        return list;
    }
    
 // 根据用户ID和赛事ID删除报名
    public void delete(int userId, int eventId) {
        String sql = "DELETE FROM registration WHERE user_id=? AND event_id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, eventId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}
