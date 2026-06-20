package com.job.servlet;

import com.job.dao.JobDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/jobList")
public class JobListServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        JobDao dao = new JobDao();
        request.setAttribute("jobList", dao.findAll());
        request.getRequestDispatcher("user_home.jsp").forward(request, response);
    }
}
