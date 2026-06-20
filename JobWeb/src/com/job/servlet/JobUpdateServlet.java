package com.job.servlet;

import com.job.dao.JobDao;
import com.job.model.Job;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/jobUpdate")
public class JobUpdateServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    request.setCharacterEncoding("UTF-8"); // ⭐关键

	    Job job = new Job();
	    job.setId(Integer.parseInt(request.getParameter("id")));
	    job.setTitle(request.getParameter("title"));
	    job.setCompany(request.getParameter("company"));
	    job.setSalary(request.getParameter("salary"));
	    job.setDescription(request.getParameter("description"));

	    new JobDao().update(job);
	    response.sendRedirect("jobList");
	}

}
