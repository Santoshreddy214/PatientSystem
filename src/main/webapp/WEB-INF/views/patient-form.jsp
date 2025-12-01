<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add/Edit Patients</title>
</head>
<body>
	h2>${patient.id == 0 ? "Add New Patient" : "Edit Patient"}</h2>
	
	<form action="${pageContext.request.contextPath}/receptionist/patients/save" method="post">
		<input type="hidden" name="id" value="${patient.id }">
	    Name: <input type="text" name="name" value="${patient.name }"><br/><br/>
	    Email: <input type="email" name="email" value="${patient.email }"><br/><br/>
	    Phone: <input type="text" name="phone" value="${patient.phone }"><br/><br/>
	    Age: <input type="number" name="age" value="${patient.age }"><br/><br/>
	    Gender: 
	    <select name="gender">
	        <option value="MALE">Male</option>
	        <option value="FEMALE">Female</option>
	    </select><br/><br/>
	    Address: <textarea name="address">${patient.address}</textarea><br/><br/>
	    <input type="submit" value="Save"/>
	</form>
</body>
</html>