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
BankBean bb=(BankBean)session.getAttribute("balan");
out.println("Accno is :"+bb.getAcc()+"&nbsp"+"<br>"+"Available Balance is :"+bb.getBalance());
%>
</body>
</html>