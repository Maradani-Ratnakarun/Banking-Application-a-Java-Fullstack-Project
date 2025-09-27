<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
String x = (String)request.getAttribute("close");
out.println(x+"<br>");
%>
<a href = "Login.html">Login</a>
</body>
</html>