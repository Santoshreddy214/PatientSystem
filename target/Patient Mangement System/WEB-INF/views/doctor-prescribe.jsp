<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h2>Prescription</h2>

	<form action="${pageContext.request.contextPath}/doctor/prescribe/save" method="post">
	    <input type="hidden" name="patient.id" value="${patientId}">
	    Medicines: <input type="text" name="medicines"><br><br>
	    Advice: <textarea name="advice"></textarea><br><br>
	    <input type="submit" value="Save Prescription">
	</form>

	<br><a href="${pageContext.request.contextPath}/doctor/dashboard">Back</a>
</body>
</html>