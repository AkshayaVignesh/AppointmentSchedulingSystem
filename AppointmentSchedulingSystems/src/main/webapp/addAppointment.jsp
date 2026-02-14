<!DOCTYPE html>
<html>
<head>
<title>Add Appointment</title>
</head>
<body>

<h2>Add Appointment</h2>

<form action="MainServlet" method="post">

<input type="hidden" name="operation" value="newRecord">

Client Name: <input type="text" name="clientName"><br><br>
Service: <input type="text" name="service"><br><br>
Appointment Date: <input type="date" name="appointmentDate"><br><br>
Appointment Time: <input type="text" name="appointmentTime"><br><br>
Remarks: <input type="text" name="remarks"><br><br>

<input type="submit" value="Add">

</form>

</body>
</html>
