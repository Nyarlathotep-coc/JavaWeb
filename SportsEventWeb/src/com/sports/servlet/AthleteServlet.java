package com.sports.servlet;

import com.sports.dao.AthleteDao;
import com.sports.model.Athlete;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/athlete")
public class AthleteServlet extends HttpServlet {

    private AthleteDao dao = new AthleteDao();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("delete".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            dao.delete(id);
            response.sendRedirect("athlete");
            return;
        }

        List<Athlete> list = dao.findAll();
        request.setAttribute("athleteList", list);
        request.getRequestDispatcher("admin_athlete_manage.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        Athlete a = new Athlete();
        a.setName(request.getParameter("name"));
        a.setGender(request.getParameter("gender"));
        a.setAge(Integer.parseInt(request.getParameter("age")));
        a.setSport(request.getParameter("sport"));

        dao.add(a);
        response.sendRedirect("athlete");
    }
}
