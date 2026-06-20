package com.parking.dao;

import com.parking.model.ParkingRecord;
import com.parking.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ParkingDao {

    // 添加记录
    public boolean addRecord(ParkingRecord record){
        String sql = "INSERT INTO parking (car_number, entry_time, status, car_type, is_member) VALUES (?, ?, ?, ?, ?)";
        try(Connection conn = DBUtil.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, record.getCarNumber());
            ps.setTimestamp(2, new Timestamp(record.getEntryTime().getTime()));
            ps.setString(3, record.getStatus());
            ps.setString(4, record.getCarType());
            ps.setBoolean(5, record.isMember());
            int n = ps.executeUpdate();
            return n>0;
        } catch(SQLException e){
            e.printStackTrace();
        }
        return false;
    }

    // 更新记录（出场结算）
    public boolean updateRecord(ParkingRecord record){
        String sql = "UPDATE parking SET exit_time=?, fee=?, status=? WHERE id=?";
        try(Connection conn = DBUtil.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setTimestamp(1, new Timestamp(record.getExitTime().getTime()));
            ps.setDouble(2, record.getFee());
            ps.setString(3, record.getStatus());
            ps.setInt(4, record.getId());
            int n = ps.executeUpdate();
            return n>0;
        } catch(SQLException e){
            e.printStackTrace();
        }
        return false;
    }

    // 删除记录
    public boolean deleteRecord(int id){
        String sql = "DELETE FROM parking WHERE id=?";
        try(Connection conn = DBUtil.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1, id);
            int n = ps.executeUpdate();
            return n>0;
        } catch(SQLException e){
            e.printStackTrace();
        }
        return false;
    }

    // 获取所有记录
    public List<ParkingRecord> getAllRecords(){
        List<ParkingRecord> list = new ArrayList<>();
        String sql = "SELECT * FROM parking ORDER BY entry_time DESC";
        try(Connection conn = DBUtil.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){
            while(rs.next()){
                ParkingRecord r = new ParkingRecord();
                r.setId(rs.getInt("id"));
                r.setCarNumber(rs.getString("car_number"));
                r.setEntryTime(rs.getTimestamp("entry_time"));
                r.setExitTime(rs.getTimestamp("exit_time"));
                r.setFee(rs.getDouble("fee"));
                r.setStatus(rs.getString("status"));
                r.setCarType(rs.getString("car_type"));
                r.setMember(rs.getBoolean("is_member"));
                list.add(r);
            }
        } catch(SQLException e){
            e.printStackTrace();
        }
        return list;
    }

    // 根据ID获取记录
    public ParkingRecord getRecordById(int id){
        String sql = "SELECT * FROM parking WHERE id=?";
        try(Connection conn = DBUtil.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                ParkingRecord r = new ParkingRecord();
                r.setId(rs.getInt("id"));
                r.setCarNumber(rs.getString("car_number"));
                r.setEntryTime(rs.getTimestamp("entry_time"));
                r.setExitTime(rs.getTimestamp("exit_time"));
                r.setFee(rs.getDouble("fee"));
                r.setStatus(rs.getString("status"));
                r.setCarType(rs.getString("car_type"));
                r.setMember(rs.getBoolean("is_member"));
                return r;
            }
        } catch(SQLException e){
            e.printStackTrace();
        }
        return null;
    }
}
