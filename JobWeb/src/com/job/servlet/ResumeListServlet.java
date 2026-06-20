package com.job.servlet;

import com.job.dao.ResumeDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/resumeList")
public class ResumeListServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("resumeList", new ResumeDao().findAll());
        request.getRequestDispatcher("resume_list.jsp").forward(request, response);
    }
}
