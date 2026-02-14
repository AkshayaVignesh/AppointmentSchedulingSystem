<%@ page import="com.wipro.appointment.bean.AppointmentBean" %>

<!DOCTYPE html>
<html>
<head>
<title>Display Appointment</title>
</head>
<body>

<h2>Appointment Details</h2>

<%
AppointmentBean bean = (AppointmentBean) request.getAttribute("bean");
String message = (String) request.getAttribute("message");

if(bean != null){
%>

Record ID: <%= bean.getRecordId() %> <br><br>
Client Name: <%= bean.getClientName() %> <br><br>
Service: <%= bean.getService() %> <br><br>
Date: <%= bean.getAppointmentDate() %> <br><br>
Time: <%= bean.getAppointmentTime() %> <br><br>
Remarks: <%= bean.getRemarks() %> <br><br>

<%
}else{
%>

<h3><%= message %></h3>

<%
}
%>

</body>
</html>
