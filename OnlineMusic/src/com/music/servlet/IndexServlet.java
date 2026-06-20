package com.music.servlet;

import com.music.dao.MusicDao;
import com.music.model.Music;
import com.music.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/index")
public class IndexServlet extends HttpServlet {
    private MusicDao musicDao = new MusicDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        User user = (User) request.getSession().getAttribute("currentUser");
        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        List<Music> musicList = musicDao.getAllMusic();
        request.setAttribute("musicList", musicList);
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }
}
