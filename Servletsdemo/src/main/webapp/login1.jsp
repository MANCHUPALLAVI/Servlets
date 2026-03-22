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
<% HttpSession session2 = request.getSession(); %>
<%String str = (String) session2.getAttribute("user");%>
<h1><%=str %></h1>
<h1><%=session2 %></h1>
USERNAME:<input type = "text" name = "user"><br>
PASSWORD:<input type = "text" name = "password"><br>
<input type = "submit" value = "LOGIN">
</form>
</body>
</html>