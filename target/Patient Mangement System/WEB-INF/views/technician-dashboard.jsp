<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h2>Welcome, Technician!</h2>
	
	<table border="1" cellpadding="5">
	<tr><th>ID</th><th>Patient</th><th>Test</th><th>Status</th><th>Upload</th></tr>
	<c:forEach var="req" items="${requests}">
		<tr>
		  <td>${req.id}</td>
		  <td>${req.patient.name}</td>
		  <td>${req.testName}</td>
		  <td>${req.status}</td>
		  <td><a href="${pageContext.request.contextPath}/technician/upload/${req.id}">Upload Report</a></td>
		</tr>
	</c:forEach>
	</table>

	<br><a href="${pageContext.request.contextPath}/logout">Logout</a>
	
</body>
</html>