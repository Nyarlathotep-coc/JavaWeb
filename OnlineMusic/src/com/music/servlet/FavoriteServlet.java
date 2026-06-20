package com.music.servlet;

import com.music.dao.FavoriteDao;
import com.music.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/favorite")
public class FavoriteServlet extends HttpServlet {
    private FavoriteDao favoriteDao = new FavoriteDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("currentUser") == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        User user = (User) session.getAttribute("currentUser");
        String musicIdStr = request.getParameter("musicId");
        if (musicIdStr != null) {
            int musicId = Integer.parseInt(musicIdStr);
            favoriteDao.addFavorite(user.getId(), musicId);
        }
        // 添加完成后跳转到收藏列表页
        response.sendRedirect("favoriteList");
    }
}
