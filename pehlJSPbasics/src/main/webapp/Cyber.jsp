<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Cyber</title>
</head>
<body>
     <%
      int a=7,b=5;
     String s="Welcome to Cyber Success everyone!";
     out.println("<h3>Addition of a and b is :"+(a+b)+"</h3>");
     
     %>
     <h2><%= s.toLowerCase() %></h2>
     <h4>The Multiplication of a and b is :<i><%=a*b %></i></h4>

</body>
</html>