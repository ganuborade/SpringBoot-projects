<%@ page contentType="text/html;charset=UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>${msg }</title>
</head>
<body>
	<h2>Search Student using Name</h2>
	<form action="${pageContext.request.contextPath}/findByName"
		method="get">
		Enter Name: <input type="text" name="name" required> <input
			type="submit" value="Search">
	</form>
	<br>
	<h2>Search Student Course Contains</h2>
	<form action="${pageContext.request.contextPath}/findByCourse"
		method="get">
		Enter String: <input type="text" name="course" required> <input
			type="submit" value="Search">
	</form>
	<br>
	<a href="${pageContext.request.contextPath}/">Home</a>
</body>
</html>
