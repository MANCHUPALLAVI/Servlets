<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<% int a = 10; %>
<h1> This is the value of <%=a %></h1>
<%!public int add(int a, int b)
{
	return a+b;
}
%>
<h1><%=add(2, 3) %></h1>
</body>
</html>