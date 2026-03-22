<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action = "login" method = "post">
<% String user = request.getParameter("name"); %>
<h1>WELCOME<%=user %>login to your account</h1>
USERNAME:<input type = "text" name = "user"><br>
PASSWORD:<input type = "text" name = "password"><br>
<input type = "submit" value = "LOGIN">
</form>
</body>
</html>