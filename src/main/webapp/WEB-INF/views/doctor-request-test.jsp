<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Test Request Form</title>
</head>
<body>
	
	<h2>Request Test</h2>

	<form action="${pageContext.request.contextPath}/doctor/request-test/save" method="post">
	    <input type="hidden" name="patient.id" value="${patientId}">
	    Test Name: <input type="text" name="testName"><br><br>
	    Description: <textarea name="description"></textarea><br><br>
	    Technician: 
		<select name="technician.id">
	  	<c:forEach var="tech" items="${technicians}">
	    		<option value="${tech.id}">${tech.name}</option>
	  	</c:forEach>
		</select><br><br>
	    <input type="submit" value="Send Test Request">
	</form>

	<br><a href="${pageContext.request.contextPath}/doctor/dashboard">Back</a>
	
</body>
</html>