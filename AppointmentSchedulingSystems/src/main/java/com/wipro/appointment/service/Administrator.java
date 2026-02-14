package com.wipro.appointment.service;

import java.util.*;

import com.wipro.appointment.bean.AppointmentBean;
import com.wipro.appointment.dao.AppointmentDAO;
import com.wipro.appointment.util.InvalidInputException;

public class Administrator {

    AppointmentDAO dao = new AppointmentDAO();

    public String addRecord(AppointmentBean bean) {

        try {

            if (bean == null || bean.getClientName() == null || bean.getAppointmentDate() == null)
                throw new InvalidInputException();

            if (bean.getClientName().length() < 2)
                return "INVALID CLIENT NAME";

            if (bean.getAppointmentTime() == null || bean.getAppointmentTime().isEmpty())
                return "INVALID TIME";

            if (dao.recordExists(bean.getClientName(), bean.getAppointmentDate()))
                return "ALREADY EXISTS";

            String recordId = dao.generateRecordID(bean.getClientName(), bean.getAppointmentDate());
            bean.setRecordId(recordId);

            return dao.createRecord(bean);

        } catch (Exception e) {
            return "INVALID INPUT";
        }
    }

    public AppointmentBean viewRecord(String clientName, Date appointmentDate) {
        return dao.fetchRecord(clientName, appointmentDate);
    }

    public List<AppointmentBean> viewAllRecords() {
        return dao.fetchAllRecords();
    }
}
