package com.job.servlet;

import com.job.dao.ResumeDao;
import com.job.model.Resume;
import com.job.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/resumeAdd")
public class ResumeAddServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	
    	request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        User user = (User) request.getSession().getAttribute("user");
        int jobId = Integer.parseInt(request.getParameter("jobId"));
        String content = request.getParameter("content");

//        Resume resume = new Resume(user.getUsername(), jobId, content);
        Resume resume = new Resume(user.getUsername(), jobId, content);
        new ResumeDao().add(resume);

        response.sendRedirect("jobList");

    }
}
