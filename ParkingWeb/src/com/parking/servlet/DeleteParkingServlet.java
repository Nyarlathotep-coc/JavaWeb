package com.parking.servlet;

import com.parking.dao.ParkingDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/deleteParking")
public class DeleteParkingServlet extends HttpServlet {
	private ParkingDao dao = new ParkingDao();

	@Override
	protected void doGet(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session = request.getSession(false);
		if(session == null || session.getAttribute("adminUser") == null){
		    response.sendRedirect("login.jsp");
		    return;
		}

		String idStr = request.getParameter("id");
		if (idStr != null && !idStr.isEmpty()) {
			int id = Integer.parseInt(idStr);
			boolean success = dao.deleteRecord(id);
			if (success) {
				response.sendRedirect("parkingStats");
			} else {
				response.getWriter().println("É¾³ýÊ§°Ü");
			}
		} else {
			response.getWriter().println("ID²»ÄÜÎª¿Õ");
		}
	}
}
