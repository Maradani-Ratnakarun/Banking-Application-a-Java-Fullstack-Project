<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import = "Example.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
BankBean bb=(BankBean)session.getAttribute("withd");
out.println("WithDrawl Sucessfull..."+"<br>");
%>
<a href = "balance.html">CheckBalance</a><br>
<a href = "deposit.html">Deposit</a><br>
</body>
</html>