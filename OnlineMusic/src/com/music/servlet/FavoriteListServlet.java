package com.music.servlet;

import com.music.dao.FavoriteDao;
import com.music.model.Music;
import com.music.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/favoriteList")
public class FavoriteListServlet extends HttpServlet {
    private FavoriteDao favoriteDao = new FavoriteDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("currentUser") == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        User user = (User) session.getAttribute("currentUser");
        List<Music> favoriteList = favoriteDao.getFavoritesByUserId(user.getId());
        request.setAttribute("favoriteList", favoriteList);
        request.getRequestDispatcher("favorites.jsp").forward(request, response);
    }
}
