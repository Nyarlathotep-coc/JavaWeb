package com.parking.servlet;

import com.parking.dao.ParkingDao;
import com.parking.model.ParkingRecord;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.*;

@WebServlet("/parkingStats")
public class ParkingStatsServlet extends HttpServlet {
    private ParkingDao dao = new ParkingDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	
    	HttpSession session = request.getSession(false);
    	if(session == null || session.getAttribute("adminUser") == null){
    	    response.sendRedirect("login.jsp");
    	    return;
    	}

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String filterCar = request.getParameter("carNumber");
        String filterStatus = request.getParameter("status");

        List<ParkingRecord> allRecords = dao.getAllRecords();
        List<ParkingRecord> filtered = new ArrayList<>();

        int inPlaceCount = 0; // 当前在场车辆数
        int todayInCount = 0; // 今日入场车辆数
        double todayIncome = 0; // 今日收入

        Date now = new Date();
        SimpleDateFormat sdfDay = new SimpleDateFormat("yyyy-MM-dd");

        for(ParkingRecord r : allRecords){
            // 统计当前在场
            if("未出场".equals(r.getStatus())){
                inPlaceCount++;
            }
            // 统计今日入场
            if(sdfDay.format(r.getEntryTime()).equals(sdfDay.format(now))){
                todayInCount++;
            }
            // 统计今日收入
            if(r.getExitTime() != null && sdfDay.format(r.getExitTime()).equals(sdfDay.format(now))){
                todayIncome += r.getFee();
            }
            // 过滤条件
            boolean match = true;
            if(filterCar != null && !filterCar.trim().isEmpty() && !r.getCarNumber().contains(filterCar)){
                match = false;
            }
            if(filterStatus != null && !filterStatus.isEmpty() && !r.getStatus().equals(filterStatus)){
                match = false;
            }
            if(match) filtered.add(r);
        }

        request.setAttribute("inPlaceCount", inPlaceCount);
        request.setAttribute("todayInCount", todayInCount);
        request.setAttribute("todayIncome", todayIncome);
        request.setAttribute("records", filtered);
        request.setAttribute("filterCar", filterCar != null ? filterCar : "");
        request.setAttribute("filterStatus", filterStatus != null ? filterStatus : "");

        request.getRequestDispatcher("list.jsp").forward(request, response);
    }
}
