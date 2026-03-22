<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ page import = "java.util.ArrayList" %>
 <%@ page import = "java.util.List" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%!public List<String> listofshoes()
{
	List<String> shoes = new ArrayList<String>();
	shoes.add("puma");
	shoes.add("nike");
	shoes.add("adidas");
	shoes.add("woodland");
	return shoes;
}
%>
<h1>These are the shoes which are available <%=listofshoes() %></h1>
</body>
</html>