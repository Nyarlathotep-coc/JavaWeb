package com.parking.servlet;

import com.parking.dao.ParkingDao;
import com.parking.model.ParkingRecord;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/listParking")
public class ListParkingServlet extends HttpServlet {
	private ParkingDao dao = new ParkingDao();

	@Override
	protected void doGet(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		// 解决中文乱码
		
		HttpSession session = request.getSession(false);
		if(session == null || session.getAttribute("adminUser") == null){
		    response.sendRedirect("login.jsp");
		    return;
		}

		request.setCharacterEncoding("UTF-8");
		response.setContentType("text/html;charset=UTF-8");

		List<ParkingRecord> records = dao.getAllRecords();
		request.setAttribute("records", records);
		request.getRequestDispatcher("list.jsp").forward(request, response);
	}
}
