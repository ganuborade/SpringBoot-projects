<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<%@ page import="java.util.List"%>
<%@ page isELIgnored="false"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Object elements</title>
</head>
<body>
	<h1>Email is: ${emp.email }</h1>
	<h1>UserName: ${emp.username }</h1>
	<h1>Password: ${emp.password }</h1>

	<h1>
		<c:out value="${emp}"></c:out>
	</h1>
</body>
</html>