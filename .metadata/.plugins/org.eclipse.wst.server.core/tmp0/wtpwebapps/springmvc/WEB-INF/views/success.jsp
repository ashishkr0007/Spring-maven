
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@page isELIgnored="false"  %>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Succes_Page</title>
</head>
<body>
	<h3 class="text-center">${Header}</h3>
	<p class="text-center">${Desc }</p>
	<h1 style="color:green" class="text-center">${msg}</h1>
	<hr>
	<h1>Welcome ! ${user.username}</h1>
	<h1>Your Email address : ${user.email}</h1>
	<h1>Your Password Is : ${user.password}</h1>

</body>
</html>