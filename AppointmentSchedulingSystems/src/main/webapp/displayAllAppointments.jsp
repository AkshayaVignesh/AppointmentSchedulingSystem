<%@ page import="java.util.List" %>
<%@ page import="com.wipro.appointment.bean.AppointmentBean" %>

<!DOCTYPE html>
<html>
<head>
<title>All Appointments</title>
</head>
<body>

<h2>All Appointments</h2>

<%
List<AppointmentBean> list = (List<AppointmentBean>) request.getAttribute("list");

if(list == null || list.isEmpty()){
%>

<h3>No records available!</h3>

<%
}else{
for(AppointmentBean bean : list){
%>

<hr>
Record ID: <%= bean.getRecordId() %> <br>
Client Name: <%= bean.getClientName() %> <br>
Service: <%= bean.getService() %> <br>
Date: <%= bean.getAppointmentDate() %> <br>
Time: <%= bean.getAppointmentTime() %> <br>
Remarks: <%= bean.getRemarks() %> <br>

<%
}
}
%>

</body>
</html>
