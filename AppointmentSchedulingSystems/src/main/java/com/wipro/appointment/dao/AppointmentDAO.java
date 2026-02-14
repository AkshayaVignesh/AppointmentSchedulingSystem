package com.wipro.appointment.dao;

import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.*;

import com.wipro.appointment.bean.AppointmentBean;
import com.wipro.appointment.util.DBUtil;

public class AppointmentDAO {

    public String createRecord(AppointmentBean bean) {
        String recordId = bean.getRecordId();

        try (Connection con = DBUtil.getDBConnection()) {

            String sql = "INSERT INTO APPOINTMENT_TB VALUES(?,?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, bean.getRecordId());
            ps.setString(2, bean.getClientName());
            ps.setString(3, bean.getService());
            ps.setDate(4, new java.sql.Date(bean.getAppointmentDate().getTime()));
            ps.setString(5, bean.getAppointmentTime());
            ps.setString(6, bean.getRemarks());

            int rows = ps.executeUpdate();

            if (rows > 0)
                return recordId;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return "FAIL";
    }

    public AppointmentBean fetchRecord(String clientName, Date appointmentDate) {
        AppointmentBean bean = null;

        try (Connection con = DBUtil.getDBConnection()) {

            String sql = "SELECT * FROM APPOINTMENT_TB WHERE CLIENTNAME=? AND APPOINTMENT_DATE=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, clientName);
            ps.setDate(2, new java.sql.Date(appointmentDate.getTime()));

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                bean = new AppointmentBean();
                bean.setRecordId(rs.getString(1));
                bean.setClientName(rs.getString(2));
                bean.setService(rs.getString(3));
                bean.setAppointmentDate(rs.getDate(4));
                bean.setAppointmentTime(rs.getString(5));
                bean.setRemarks(rs.getString(6));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return bean;
    }

    public boolean recordExists(String clientName, Date appointmentDate) {

        try (Connection con = DBUtil.getDBConnection()) {

            String sql = "SELECT COUNT(*) FROM APPOINTMENT_TB WHERE CLIENTNAME=? AND APPOINTMENT_DATE=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, clientName);
            ps.setDate(2, new java.sql.Date(appointmentDate.getTime()));

            ResultSet rs = ps.executeQuery();

            if (rs.next() && rs.getInt(1) > 0)
                return true;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public String generateRecordID(String clientName, Date appointmentDate) {

        String recordId = "";

        try (Connection con = DBUtil.getDBConnection()) {

            SimpleDateFormat format = new SimpleDateFormat("yyyyMMdd");
            String datePart = format.format(appointmentDate);

            String namePart = clientName.substring(0, 2).toUpperCase();

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT APPOINTMENT_SEQ.NEXTVAL FROM DUAL");

            if (rs.next()) {
                int seq = rs.getInt(1);
                recordId = datePart + namePart + seq;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return recordId;
    }

    public List<AppointmentBean> fetchAllRecords() {

        List<AppointmentBean> list = new ArrayList<>();

        try (Connection con = DBUtil.getDBConnection()) {

            String sql = "SELECT * FROM APPOINTMENT_TB";
            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                AppointmentBean bean = new AppointmentBean();
                bean.setRecordId(rs.getString(1));
                bean.setClientName(rs.getString(2));
                bean.setService(rs.getString(3));
                bean.setAppointmentDate(rs.getDate(4));
                bean.setAppointmentTime(rs.getString(5));
                bean.setRemarks(rs.getString(6));oo090
                list.add(bean);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
