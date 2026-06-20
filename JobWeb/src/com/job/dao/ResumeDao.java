package com.job.dao;

import com.job.model.Resume;
import com.job.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ResumeDao {

    // 投递简历
    public boolean add(Resume resume) {
        String sql = "INSERT INTO resume(username,job_id,content) VALUES(?,?,?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, resume.getUsername());
            ps.setInt(2, resume.getJobId());
            ps.setString(3, resume.getContent());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // 查询所有简历（管理员）
    public List<Resume> findAll() {
        List<Resume> list = new ArrayList<>();
        String sql = "SELECT r.id,r.username,r.job_id,r.content,j.title AS job_title FROM resume r LEFT JOIN job j ON r.job_id = j.id";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Resume r = new Resume();
                r.setId(rs.getInt("id"));
                r.setUsername(rs.getString("username"));
                r.setJobId(rs.getInt("job_id"));
                r.setJobTitle(rs.getString("job_title"));
                r.setContent(rs.getString("content"));
                list.add(r);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    
    public List<Resume> findByUsername(String username) {
        List<Resume> list = new ArrayList<>();
        String sql = "SELECT r.id,r.username,r.job_id,r.content,j.title AS job_title FROM resume r LEFT JOIN job j ON r.job_id = j.id WHERE r.username=?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Resume r = new Resume();
                r.setId(rs.getInt("id"));
                r.setUsername(rs.getString("username"));
                r.setJobId(rs.getInt("job_id"));
                r.setJobTitle(rs.getString("job_title"));
                r.setContent(rs.getString("content"));
                list.add(r);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }


}
