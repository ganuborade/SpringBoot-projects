<%@ page contentType="text/html;charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<title>Search Results</title>
</head>
<body>
	<h2>Search Results</h2>

	<c:if test="${not empty students}">
		<table border="1" cellpadding="5">
			<tr>
				<th>ID</th>
				<th>Name</th>
				<th>Email</th>
				<th>Course</th>
			</tr>
			<c:forEach var="student" items="${students}">
				<tr>
					<td>${student.id}</td>
					<td>${student.name}</td>
					<td>${student.email}</td>
					<td>${student.course}</td>
				</tr>
			</c:forEach>
		</table>
	</c:if>

	<c:if test="${empty students}">
		<p>No students found.</p>
	</c:if>

	<br>
	<a href="${pageContext.request.contextPath}/searchBy">Search Again</a>
	<br>
	<a href="${pageContext.request.contextPath}/">Home</a>
</body>
</html>
