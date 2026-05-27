<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Display Page</title>
</head>
<body>
     <h2>Start of Display</h2>
   <%-- 
      <jsp:forward page="Info.jsp">
         <jsp:param value="Vaishnavi" name="naam"/>
         <jsp:param value="Kalwan" name="address"/>
         
     </jsp:forward>
    --%> 
     
     
     <jsp:include page="Info.jsp">
         <jsp:param value="Vaishnavi" name="naam"/>
         <jsp:param value="Kalwan" name="address"/>
         
     </jsp:include>
     
     

     <h2>End of Display</h2>

</body>
</html>