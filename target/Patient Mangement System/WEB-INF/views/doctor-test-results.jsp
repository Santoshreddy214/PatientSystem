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
	
	<h2>All Test Requests by You</h2>

    <table border="1" cellpadding="5">
        <thead>
            <tr>
                <th>Patient Name</th>
                <th>Test Name</th>
                <th>Status</th>
                <th>Uploaded File</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="test" items="${tests}">
                <tr>
                    <td>${test.patient.name}</td>
                    <td>${test.testName}</td>
                    <td>${test.status}</td>
                    <td>
                        <c:choose>
                            <c:when test="${test.status.name() == 'COMPLETED' && test.report != null}">
                                <a href="${pageContext.request.contextPath}/technician/view-report?filename=${test.report.filepath}" target="_blank">
    View Report
</a>
                            </c:when>
                            <c:when test="${test.status.name() == 'COMPLETED' && test.report == null}">
                                Report not uploaded
                            </c:when>
                            <c:otherwise>
                                Pending
                            </c:otherwise>
                        </c:choose>
                    </td>
                    <td>
                        <a href="${pageContext.request.contextPath}/doctor/prescribe/${test.patient.id}">Prescribe</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>

    <br>
    <a href="${pageContext.request.contextPath}/doctor/dashboard">Back to Dashboard</a> |
    <a href="${pageContext.request.contextPath}/logout">Logout</a>
	
</body>
</html>