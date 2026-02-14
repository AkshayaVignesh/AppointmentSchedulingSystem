package com.wipro.appointment.servlets;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.*;

import javax.servlet.*;
import javax.servlet.http.*;

import com.wipro.appointment.bean.AppointmentBean;
import com.wipro.appointment.service.Administrator;

public class MainServlet extends HttpServlet {

    Administrator admin = new Administrator();

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String operation = request.getParameter("operation");

        try {

            if ("newRecord".equals(operation)) {

                AppointmentBean bean = new AppointmentBean();
                bean.setClientName(request.getParameter("clientName"));
                bean.setService(request.getParameter("service"));

                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                Date date = sdf.parse(request.getParameter("appointmentDate"));
                bean.setAppointmentDate(date);

                bean.setAppointmentTime(request.getParameter("appointmentTime"));
                bean.setRemarks(request.getParameter("remarks"));

                String result = admin.addRecord(bean);

                if ("FAIL".equals(result) || "INVALID INPUT".equals(result))
                    response.sendRedirect("error.html");
                else
                    response.sendRedirect("success.html");
            }

            else if ("viewRecord".equals(operation)) {

                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                Date date = sdf.parse(request.getParameter("appointmentDate"));

                AppointmentBean bean = admin.viewRecord(
                        request.getParameter("clientName"), date);

                if (bean == null) {
                    request.setAttribute("message", "No matching records exists! Please try again!");
                } else {
                    request.setAttribute("bean", bean);
                }

                RequestDispatcher rd = request.getRequestDispatcher("displayAppointment.jsp");
                rd.forward(request, response);
            }

            else if ("viewAllRecords".equals(operation)) {

                List<AppointmentBean> list = admin.viewAllRecords();

                request.setAttribute("list", list);
                RequestDispatcher rd = request.getRequestDispatcher("displayAllAppointments.jsp");
                rd.forward(request, response);
            }

        } catch (Exception e) {
            response.sendRedirect("error.html");
        }
    }
}
