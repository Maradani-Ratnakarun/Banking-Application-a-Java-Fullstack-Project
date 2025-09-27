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
String x = (String)request.getAttribute("transfer");
out.println(x+"<br>");
%>
<a href = "balance.html">Balance</a><br>
<a href = "deposit.html">Deposit</a><br>
<a href = "withdraw.html">Withdraw</a><br>
<a href = "Close">Close</a><br>
</body>
</html>