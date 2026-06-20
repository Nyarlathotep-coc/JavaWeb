package com.job.dao;

import com.job.model.Job;
import com.job.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class JobDao {

    // 查询所有职位
    public List<Job> findAll() {
        List<Job> list = new ArrayList<>();
        String sql = "SELECT * FROM job";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Job job = new Job();
                job.setId(rs.getInt("id"));
                job.setTitle(rs.getString("title"));
                job.setCompany(rs.getString("company"));
                job.setSalary(rs.getString("salary"));
                job.setDescription(rs.getString("description"));
                list.add(job);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // 添加职位
    public boolean add(Job job) {
        String sql = "INSERT INTO job(title,company,salary,description) VALUES(?,?,?,?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, job.getTitle());
            ps.setString(2, job.getCompany());
            ps.setString(3, job.getSalary());
            ps.setString(4, job.getDescription());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // 删除职位
    public boolean delete(int id) {
        String sql = "DELETE FROM job WHERE id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // 根据 id 查询
    public Job findById(int id) {
        String sql = "SELECT * FROM job WHERE id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Job job = new Job();
                job.setId(rs.getInt("id"));
                job.setTitle(rs.getString("title"));
                job.setCompany(rs.getString("company"));
                job.setSalary(rs.getString("salary"));
                job.setDescription(rs.getString("description"));
                return job;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // 更新职位
    public boolean update(Job job) {
        String sql = "UPDATE job SET title=?,company=?,salary=?,description=? WHERE id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, job.getTitle());
            ps.setString(2, job.getCompany());
            ps.setString(3, job.getSalary());
            ps.setString(4, job.getDescription());
            ps.setInt(5, job.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
