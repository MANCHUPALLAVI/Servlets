<html>
<body>
<h2><%= "Welcome to Register Page" %></h2>
<%String msg = (String)request.getAttribute("msg"); %>
<h1><%=msg %></h1>
<form action = "register" method = "post">
ID:<input type = "text" name = "id"><br>
NAME:<input type = "text" name = "name"><br>
AGE:<input type = "text" name = "age"><br>
<input type = "submit" value = "REGISTER">
</form>
</body>
</html>
