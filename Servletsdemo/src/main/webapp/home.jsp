<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%String user = request.getParameter("user"); %>
<h1>WELCOME <%=user %></h1>
<h1>THIS IS HOME PAGE</h1>
</body>
</html>