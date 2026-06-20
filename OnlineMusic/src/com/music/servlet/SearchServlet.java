package com.music.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.music.dao.MusicDao;
import com.music.model.Music;

@WebServlet("/search")
public class SearchServlet extends HttpServlet {
    private MusicDao musicDao = new MusicDao();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String keyword = request.getParameter("keyword");
        List<Music> list = musicDao.search(keyword);

        request.setAttribute("musicList", list);
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }
}
