package com.parking.servlet;

import com.parking.dao.ParkingDao;
import com.parking.model.ParkingRecord;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.Date;

@WebServlet("/updateParking")
public class UpdateParkingServlet extends HttpServlet {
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

        String idStr = request.getParameter("id");
        if(idStr != null && !idStr.isEmpty()){
            int id = Integer.parseInt(idStr);
            Date exitTime = new Date();

            ParkingRecord original = dao.getRecordById(id);
            if(original == null){
                response.getWriter().println("未找到记录");
                return;
            }

            ParkingRecord record = new ParkingRecord();
            record.setId(id);
            record.setExitTime(exitTime);
            record.setStatus("已出场");

            // 车型费率
            double rate = 5;
            switch(original.getCarType()){
                case "SUV": rate = 8; break;
                case "大车": rate = 10; break;
            }

            long duration = exitTime.getTime() - original.getEntryTime().getTime();
            double hours = Math.ceil(duration / (1000.0 * 60 * 60));
            double fee = hours * rate;

            if(original.isMember()){
                fee *= 0.8; // 会员打折 8折
            }

            record.setFee(fee);

            boolean success = dao.updateRecord(record);
            if(success){
                response.sendRedirect("parkingStats");
            } else {
                response.getWriter().println("更新失败");
            }
        } else {
            response.getWriter().println("ID不能为空");
        }
    }
}
