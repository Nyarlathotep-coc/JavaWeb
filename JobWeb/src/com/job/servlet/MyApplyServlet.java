package com.job.servlet;

import com.job.dao.ResumeDao;
import com.job.model.User;
import com.job.model.Resume;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/myApply")
public class MyApplyServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        User user = (User) session.getAttribute("user");

        ResumeDao dao = new ResumeDao();
        List<Resume> list = dao.findByUsername(user.getUsername());

        request.setAttribute("applyList", list);
        request.getRequestDispatcher("my_apply.jsp").forward(request, response);

    }
}
