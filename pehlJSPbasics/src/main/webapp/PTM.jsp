<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Parent Teacher Meeting</title>
</head>
<body> 
    <h2 align="center">Mar khane ke lia ready ho?</h2>
    <%
    String name=request.getParameter("naam");
    int m=Integer.parseInt(request.getParameter("maths"));
    int s=Integer.parseInt(request.getParameter("science"));
    int h=Integer.parseInt(request.getParameter("history"));
    int c=Integer.parseInt(request.getParameter("computer"));
    int e=Integer.parseInt(request.getParameter("english"));
    
    int total=m+s+h+c+e;
    double percentage=(double)total/5;
    
    %>
    
    <p>Welcome Parents of <%= name %></p>
    <p>Your child has scored total of <%= total %> marks and got <%= percentage %>%</p>
    <p>Remark is khub jor jor se maro!</p>

</body>
</html>