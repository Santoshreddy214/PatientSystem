<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h2>Welcome, Receptionist!</h2>

	<a href="patients">Manage Patients</a><br><br>
	<a href="assign">Assign Doctor to Patient</a><br><br>
	<a href="${pageContext.request.contextPath}/logout">Logout</a>
</body>
</html>