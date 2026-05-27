<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Product Info</title>
</head>
<body> 
     <jsp:useBean id="Product" class="com.ProductInfo.Product">
     <jsp:setProperty  name="Product" property="*"></jsp:setProperty>
     </jsp:useBean>

   <h2>Product Details are Below:</h2>
   ID:<jsp:getProperty property="pid" name="Product"/><br>
   NAME:<jsp:getProperty property="pname" name="Product"/><br>
   TAGLINE:<jsp:getProperty property="ptagline" name="Product"/><br>
   PRICE:<jsp:getProperty  property="pprice" name="Product"/><br>
   
   

</body>
</html>