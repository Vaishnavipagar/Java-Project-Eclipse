<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Info Page</title>
</head>
<body>
     <h2>Start of Info</h2>
        <%= request.getParameter("naam") %>
        <%= request.getParameter("address") %>

     
     <h2>End of Info</h2>


</body>
</html>