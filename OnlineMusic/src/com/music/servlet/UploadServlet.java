package com.music.servlet;

import com.music.dao.MusicDao;
import com.music.model.Music;
import com.music.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.File;
import java.io.IOException;
import java.util.List;

@WebServlet("/upload")
@MultipartConfig(fileSizeThreshold = 1024*1024*2, maxFileSize = 1024*1024*50, maxRequestSize = 1024*1024*100)
public class UploadServlet extends HttpServlet {
    private MusicDao musicDao = new MusicDao();
    private static final String UPLOAD_DIR = "upload";

    private String getFileName(Part part) {
        String header = part.getHeader("content-disposition");
        for (String cd : header.split(";")) {
            if (cd.trim().startsWith("filename")) {
                return cd.substring(cd.indexOf('=') + 1).trim().replace("\"", "");
            }
        }
        return null;
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("upload.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("currentUser") == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        User user = (User) session.getAttribute("currentUser");

        String title = request.getParameter("title");
        String artist = request.getParameter("artist");
        String album = request.getParameter("album");

        Part musicPart = request.getPart("musicFile");
        Part coverPart = request.getPart("coverFile");

        String uploadPath = getServletContext().getRealPath("") + File.separator + UPLOAD_DIR;
        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) uploadDir.mkdir();

        String musicFileName = getFileName(musicPart);
        String coverFileName = getFileName(coverPart);

        musicPart.write(uploadPath + File.separator + musicFileName);
        coverPart.write(uploadPath + File.separator + coverFileName);

        String musicUrl = UPLOAD_DIR + "/" + musicFileName;
        String coverUrl = UPLOAD_DIR + "/" + coverFileName;

        Music music = new Music(title, artist, album, musicUrl, coverUrl);
        musicDao.addMusic(music);

        response.sendRedirect("index");
    }
}
