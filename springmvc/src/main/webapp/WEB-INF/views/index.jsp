<%@page import="java.util.List"%>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Home_Page</title>
</head>
<body>
<h1>This is Home PAge</h1>
<h2>Called By home Url</h2>

<%
String name= (String) request.getAttribute("name");
Integer id= (Integer) request.getAttribute("id");
List<String> friends= (List<String>)  request.getAttribute("f");
%>

<h1>Name is : <%=name %></h1>

<h1>Id is : <%=id %></h1>

<% for (String s :friends ) {%>

<h1>Friends :  <%=s%></h1>
<%} %>
</body>
</html>