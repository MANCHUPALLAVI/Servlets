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
<%String user = request.getParameter("user"); %>
<h1>WELCOME <%=user %></h1>
<h1>THIS IS HOME PAGE</h1>
<input type = "submit" value = "CHAT">
<!--<input type = "hidden" name = "user" value = user>-->
</form>
<form action="logout">
<input type = "submit" value = "LOGOUT">
</form>
</body>
</html>