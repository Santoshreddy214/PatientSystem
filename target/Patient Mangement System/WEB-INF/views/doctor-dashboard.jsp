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
	  <h2>Welcome, Doctor!</h2>

    <h3>Assigned Patients</h3>
    <table border="1" cellpadding="5">
        <tr>
            <th>Patient ID</th>
            <th>Patient Name</th>
            <th>Assigned Date</th>
            <th>Actions</th>
        </tr>
        <c:forEach var="a" items="${assignedPatients}">
            <tr>
                <td>${a.patient.id}</td>
                <td>${a.patient.name}</td>
                <td>${a.assignedDate}</td>
                <td>
                    <a href="${pageContext.request.contextPath}/doctor/request-test/${a.patient.id}">Request Test</a> |
                    <a href="${pageContext.request.contextPath}/doctor/prescribe/${a.patient.id}">Prescribe</a>
                </td>
            </tr>
        </c:forEach>
    </table>

    <br>
    <a href="${pageContext.request.contextPath}/doctor/test-results">View Test Requests</a>
    <a href="${pageContext.request.contextPath}/logout">Logout</a>
</body>
</body>
</html>