<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%String id = request.getParameter("id"); %>
<%String name = request.getParameter("name"); %>
<%String age = request.getParameter("age"); %>
<h1>The user id is <%=id %></h1>
<h1>The user name is <%=name %></h1>
<h1>The user age is <%=age %></h1>
</body>
</html>