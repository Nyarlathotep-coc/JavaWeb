package com.job.servlet;

import com.job.dao.JobDao;
import com.job.model.Job;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/jobAdd")
public class JobAddServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    request.setCharacterEncoding("UTF-8"); // ⭐关键

	    Job job = new Job(
	            request.getParameter("title"),
	            request.getParameter("company"),
	            request.getParameter("salary"),
	            request.getParameter("description")
	    );

	    new JobDao().add(job);
	    response.sendRedirect("jobList");

	}

}
