package com.music.dao;

import com.music.model.Music;
import com.music.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FavoriteDao {

    // 添加收藏
    public boolean addFavorite(int userId, int musicId) {
        String sql = "INSERT INTO favorites (user_id, music_id) VALUES (?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, musicId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // 查询用户收藏列表
    public List<Music> getFavoritesByUserId(int userId) {
        List<Music> list = new ArrayList<>();
        String sql = "SELECT m.* FROM music m " +
                     "JOIN favorites f ON m.id = f.music_id " +
                     "WHERE f.user_id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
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
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
