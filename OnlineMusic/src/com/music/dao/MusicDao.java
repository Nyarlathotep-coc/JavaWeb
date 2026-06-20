package com.music.dao;

import com.music.model.Music;
import com.music.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MusicDao {

    // 添加音乐
    public boolean addMusic(Music music) {
        String sql = "INSERT INTO music (title, artist, album, url, cover_url) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, music.getTitle());
            ps.setString(2, music.getArtist());
            ps.setString(3, music.getAlbum());
            ps.setString(4, music.getUrl());
            ps.setString(5, music.getCoverUrl());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // 查询所有音乐
    public List<Music> getAllMusic() {
        List<Music> list = new ArrayList<>();
        String sql = "SELECT * FROM music";
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Music m = new Music();
                m.setId(rs.getInt("id"));
                m.setTitle(rs.getString("title"));
                m.setArtist(rs.getString("artist"));
                m.setAlbum(rs.getString("album"));
                m.setUrl(rs.getString("url"));
                m.setCoverUrl(rs.getString("cover_url"));
                list.add(m);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // 根据ID查询音乐（播放用）
    public Music getMusicById(int id) {
        String sql = "SELECT * FROM music WHERE id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Music m = new Music();
                m.setId(rs.getInt("id"));
                m.setTitle(rs.getString("title"));
                m.setArtist(rs.getString("artist"));
                m.setAlbum(rs.getString("album"));
                m.setUrl(rs.getString("url"));
                m.setCoverUrl(rs.getString("cover_url"));
                return m;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public boolean deleteMusicById(int id) {
        String sql = "DELETE FROM music WHERE id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int result = ps.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public List<Music> search(String keyword) {
        List<Music> list = new ArrayList<>();
        String sql = "SELECT * FROM music WHERE title LIKE ? OR artist LIKE ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String k = "%" + keyword + "%";
            ps.setString(1, k);
            ps.setString(2, k);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Music m = new Music();
                m.setId(rs.getInt("id"));
                m.setTitle(rs.getString("title"));
                m.setArtist(rs.getString("artist"));
                m.setAlbum(rs.getString("album"));
                m.setUrl(rs.getString("url"));
                m.setCoverUrl(rs.getString("cover_url"));
                list.add(m);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }


}
