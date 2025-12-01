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
	<h2>All Patients</h2>
	
	<a href="patients/add">Add New Patient</a><br><br>
	
	<table border="1" cellpadding="5">
	<tr>
	    <th>ID</th><th>Name</th><th>Email</th><th>Phone</th><th>Actions</th>
	</tr>
	<c:forEach var="p" items="${patients}">
		<tr>
		    <td>${p.id}</td>
		    <td>${p.name}</td>
		    <td>${p.email}</td>
		    <td>${p.phone}</td>
		    <td>
		        <a href="patients/edit/${p.id}">Edit</a> |
		        <a href="patients/delete/${p.id}">Delete</a>
		    </td>
		</tr>
	</c:forEach>
	</table>
	
	<br><a href="${pageContext.request.contextPath}/receptionist/dashboard">Back to Dashboard</a>
	
</body>
</html>