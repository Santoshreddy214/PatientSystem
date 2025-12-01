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
	<h2>Assign Doctor to Patient</h2>

<form action="${pageContext.request.contextPath}/receptionist/assign/save" method="post">
  <label>Patient:</label>
  <select name="patient.id">
    <c:forEach var="p" items="${patients}">
      <option value="${p.id}">${p.name}</option>
    </c:forEach>
  </select><br><br>

  <label>Doctor:</label>
  <select name="doctor.id">
    <c:forEach var="d" items="${doctors}">
      <option value="${d.id}">${d.name}</option>
    </c:forEach>
  </select><br><br>

  <input type="submit" value="Assign">
</form>

<br><a href="${pageContext.request.contextPath}/receptionist/dashboard">Back</a>
</body>
</html>