package com.music.servlet;

import com.music.dao.MusicDao;
import com.music.model.Music;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/playMusic")
public class PlayMusicServlet extends HttpServlet {
    private MusicDao musicDao = new MusicDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idStr = request.getParameter("id");
        if (idStr == null) {
            response.sendRedirect("index");
            return;
        }
        int id = Integer.parseInt(idStr);
        Music music = musicDao.getMusicById(id);
        if (music == null) {
            response.sendRedirect("index");
            return;
        }
        request.setAttribute("music", music);
        request.getRequestDispatcher("play.jsp").forward(request, response);
    }
}
