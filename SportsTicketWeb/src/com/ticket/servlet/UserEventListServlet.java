package com.ticket.servlet;

import com.ticket.dao.EventDao;
import com.ticket.model.Event;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/userEventList")
public class UserEventListServlet extends HttpServlet {
    private EventDao eventDao = new EventDao();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	
    	response.setContentType("text/html;charset=UTF-8");
    	request.setCharacterEncoding("UTF-8");

        // È¨ÏÞ¼ì²é
        HttpSession session = request.getSession();
        Object user = session.getAttribute("user");
        if(user == null){
            response.sendRedirect("userLogin.jsp");
            return;
        }

        List<Event> events = eventDao.list();
        request.setAttribute("events", events);
        request.getRequestDispatcher("userEventList.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	response.setContentType("text/html;charset=UTF-8");
    	request.setCharacterEncoding("UTF-8");
        doGet(request, response);
    }
}
