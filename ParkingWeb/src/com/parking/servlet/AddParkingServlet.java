package com.parking.servlet;

import com.parking.dao.ParkingDao;
import com.parking.model.ParkingRecord;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.Date;

@WebServlet("/addParking")
public class AddParkingServlet extends HttpServlet {
    private ParkingDao dao = new ParkingDao();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	
    	HttpSession session = request.getSession(false);
    	if(session == null || session.getAttribute("adminUser") == null){
    	    response.sendRedirect("login.jsp");
    	    return;
    	}

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String carNumber = request.getParameter("carNumber");
        String carType = request.getParameter("carType");
        boolean isMember = "1".equals(request.getParameter("isMember"));

        if(carNumber != null && !carNumber.trim().isEmpty()){
            ParkingRecord record = new ParkingRecord();
            record.setCarNumber(carNumber);
            record.setEntryTime(new Date());
            record.setCarType(carType);
            record.setMember(isMember);
            record.setStatus("未出场");

            boolean success = dao.addRecord(record);
            if(success){
                response.sendRedirect("parkingStats");
            } else {
                response.getWriter().println("添加失败");
            }
        } else {
            response.getWriter().println("车牌号不能为空");
        }
    }
}
