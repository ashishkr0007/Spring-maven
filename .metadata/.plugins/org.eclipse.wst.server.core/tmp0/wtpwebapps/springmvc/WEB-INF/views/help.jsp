<%@page import="java.time.LocalDateTime"%>
<%@page isELIgnored="false"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Help_Page</title>
</head>
<body>
	<h1>Hello My name is Ashish</h1>
	<h1>This is help page</h1>

	<%
	/* String name =(String) request.getAttribute("name");
	Integer roll = (Integer) request.getAttribute("roll");
	LocalDateTime time = (LocalDateTime) request.getAttribute("time"); */
	%>

	<h1>
		Roll number is : ${roll }
		<%-- <%=roll %> --%>
	</h1>
	<h1>
		Name is : ${name }
		<%-- <%=name %> --%>
	</h1>

	<h1>
		Time Right Now : ${time }
		<%-- <%=time.toString() % --%>
		>
	</h1>
	<hr>

	<c:forEach var="item" items="${marks}">
		<h1>${item}</h1>
	</c:forEach>

</body>
</html>