package com.parking.servlet;

import com.parking.dao.ParkingDao;
import com.parking.model.ParkingRecord;
import com.parking.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.*;

@WebServlet("/userRecords")
public class UserRecordsServlet extends HttpServlet {
    private ParkingDao dao = new ParkingDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if(session == null || session.getAttribute("user") == null){
            response.sendRedirect("userLogin.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");
        List<ParkingRecord> allRecords = dao.getAllRecords();

        List<ParkingRecord> userRecords = new ArrayList<>();
        int inPlaceCount = 0;
        double totalFee = 0;
        long totalMinutes = 0; // 累计停车时长（分钟）

        for(ParkingRecord r : allRecords){
            if(r.getCarNumber().equals(user.getCarNumber())){
                userRecords.add(r);
                totalFee += r.getFee();

                if("未出场".equals(r.getStatus())){
                    inPlaceCount++;
                }

                if(r.getEntryTime() != null){
                    Date exit = r.getExitTime() != null ? r.getExitTime() : new Date();
                    long diffMs = exit.getTime() - r.getEntryTime().getTime();
                    totalMinutes += diffMs / (1000 * 60);
                }
            }
        }

        request.setAttribute("records", userRecords);
        request.setAttribute("inPlaceCount", inPlaceCount);
        request.setAttribute("totalTimes", userRecords.size());
        request.setAttribute("totalFee", totalFee);
        request.setAttribute("hourlyRate", 5.0); // 每小时费率
        request.setAttribute("totalParkingHours", totalMinutes / 60);
        request.setAttribute("totalParkingMinutes", totalMinutes % 60);

        request.getRequestDispatcher("userList.jsp").forward(request, response);
    }
}
