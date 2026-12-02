<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html>
<head>
<title>Dynamic Data</title>
</head>
<body>

	<h2>Student Details</h2>

	<h3>
		Name:
		<c:out value="${name}" />
	</h3>

	<h3>
		ID:
		<c:out value="${id}" />
	</h3>

	<h2>Student List</h2>

	<c:forEach var="student" items="${list}">
		<p>
			<c:out value="${student}" />
		</p>
	</c:forEach>

</body>
</html>