<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h2>Upload Test Report</h2>

	<form action="${pageContext.request.contextPath}/technician/upload/save" method="post" enctype="multipart/form-data">
	    <input type="hidden" name="testRequestId" value="${testRequestId}">
	    Select File: <input type="file" name="file"><br><br>
	    <input type="submit" value="Upload Report">
	</form>

	<br><a href="${pageContext.request.contextPath}/technician/dashboard">Back</a>
</body>
</html>