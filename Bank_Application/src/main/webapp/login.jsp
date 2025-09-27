<%@page import="Example.AdminBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import="Example.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>AdminDashboard</title>
<style>
body {
    background-image: url('https://img.freepik.com/free-vector/digital-rupee-technology-background-design_1017-36659.jpg?semt=ais_hybrid');
    background-size: cover;
   background-position: center;
   background-repeat: no-repeat; 
   font-family: Arial, sans-serif;
    font-family: Arial, sans-serif;
    background-color: #f4f4f4;
    display: flex;
    justify-content: center;
    align-items: center;
    height: 100vh;
    margin: 0;
}

.container {
    background: #ffffff;
    padding: 20px;
    border-radius: 10px;
    box-shadow: 0px 0px 10px rgba(0, 0, 0, 0.1);
    width: 350px;
    text-align: center;
    margin-right:50%;
}

h2 {
    color: #333;
    margin-bottom: 20px;
}

.message {
    font-size: 18px;
    font-weight: bold;
    color: #333;
    margin-bottom: 15px;
}

a {
    display: block;
    padding: 10px;
    margin: 10px 5px;
    text-decoration: none;
    background-color: #007BFF;
    color: white;
    border-radius: 5px;
    transition: 0.3s;
}

a:hover {
    background-color: #0056b3;
}
</style>
</head>
<body>
    <div class="container">
        <h2>AdminDashboard</h2>
        <div class="message">
            <%
            AdminBean b = (AdminBean)session.getAttribute("sfi");
            out.println("Login Success..<br>");
            out.println("Welcome Admin: " + b.getUsername() + "<br>");
            %>
        </div>
        <a href="balance.html">Balance</a>
        <a href="deposit.html">Deposit</a>
        <a href="withdraw.html">Withdraw</a>
        <a href="Transfer.html">Transfer Money</a>
        <a href="close.html">Close</a>
        <a href="about.html">About</a>
    </div>
</body>
</html>
