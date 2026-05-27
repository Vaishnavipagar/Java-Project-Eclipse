<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
    

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>JSTL Core Tags</title>

</head>
<body>


 <!--  
     <h2><c:out value="Good Morning All!..Welcome to JSTL!"></c:out></h2>
     <c:set var="fname" value="Vaishnavi"></c:set>
     <c:set var="lname" value="pagar"></c:set>
     <c:out value="Humara Neta Kaisa Ho, ${fname} ${lname} jaisa ho "></c:out>
  	 
  	 
  	 <br><br>
  	 <c:set var="abso" value="-5"></c:set>
  	 <c:if test="${abso<0}">
  	 <c:out value="The absolute value is ${abso*-1} "></c:out>
  	 </c:if>
  	 <c:out value="The absolute value is ${abso}"></c:out>
  	 
-->




   <!--  
    <h4>Welcome to Zudio</h4>
	<c:set var="amount" value="7500"></c:set>
	
	<c:choose>
	
	<c:when test="${amount>0 && amount<1000}">
	<p><c:out value="Apako Milta Hai ${amount} pe 0 discount"></c:out></p>
	</c:when>
	
	<c:when test="${amount>1000 && amount<=5000}">
	<p><c:out value="Apako Milta Hai ${amount} pe 20% discount"></c:out></p>
	</c:when>
	
		
	<c:when test="${amount>5000 && amount<=7000}">
	<p><c:out value="Apako Milta Hai ${amount} pe 35% discount"></c:out></p>
	</c:when>
	
	
	<c:when test="${amount>7000 && amount<10000}">
	<p><c:out value="Apako Milta Hai ${amount} pe 60% discount"></c:out></p>
	</c:when>
	
	<c:when test="${amount>10000 && amount<=15000}">
	<p><c:out value="Apako Milta Hai ${amount} pe 80% discount"></c:out></p>
	</c:when>
	
	<c:otherwise>
	<p><c:out value="Apako Milta Hai ${amount} pe sabkuch Feeeeeeeeeeeeeeeeee."></c:out><p> 
	</c:otherwise>
	
	</c:choose>

-->





<!--  
       <h2>Looping in JSTL</h2> 
       <c:forEach var="i" begin="1" end="10">
       <c:out value="${i}"></c:out>
       
       </c:forEach>
       
       
       
       
       <c:forEach var="i" begin="1" end="10">
       <c:choose>
       <c:when test="${i%2==0}">
       <p style="color:red"><c:out value="${i}"></c:out></p>
       </c:when>
       
        <c:otherwise>
       <p style="color:green"><c:out value="${i}"></c:out></p>
       </c:otherwise>
       
       
       </c:choose>
       
       </c:forEach>
        
  -->
     
     <%  
       ArrayList<String> jagah = new ArrayList<String>();
       jagah.add("Switzerland");
       jagah.add("Russia");
       jagah.add("South America");
       jagah.add("Seoul");
       
       
       request.setAttribute("duniya",jagah);
       
       %>
       
       
       <c:forEach var="loca" items="${duniya}">
       <c:out value="${loca }"></c:out><br>
       </c:forEach>
     
      
</body>
</html>