package com.music.servlet;

import com.music.dao.MusicDao;
import com.music.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/deleteMusic")
public class DeleteMusicServlet extends HttpServlet {

    private MusicDao musicDao = new MusicDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        User user = null;

        if (session != null) {
            user = (User) session.getAttribute("currentUser");
        }

        // 仅管理员可访问
        if (user == null || !"admin".equals(user.getRole())) {
            response.sendRedirect("login.jsp");
            return;
        }

        String musicIdStr = request.getParameter("musicId");
        if (musicIdStr != null) {
            int musicId = Integer.parseInt(musicIdStr);
            musicDao.deleteMusicById(musicId);
        }

        response.sendRedirect("adminIndex.jsp");
    }
}
