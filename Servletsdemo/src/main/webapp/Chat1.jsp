<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action="chat">
<%HttpSession session1 = request.getSession(); %>
<%String user = request.getParameter("user"); %>
<%session1.setAttribute("user",user); %>
<h1>THIS IS HOME PAGE</h1>
<input type = "submit" value = "CHAT">
</form>
<form action="logout">
<input type = "submit" value = "LOGOUT">
</form>
</body>
</html>