<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Report Card</title>
</head>
<body>

		<%
		int regno=(int) request.getAttribute("sturegno");
		String naam=(String) request.getAttribute("stuname");
		String address=(String) request.getAttribute("stuaddress");
		int age=(int) request.getAttribute("stuage");
		String remark=(String) request.getAttribute("sturemarks");
		
		%>

		<h2>Welcome Parents of <%= naam %></h2>
		<h3>Student Details Are:<br>
		    Name= <%= naam %>
			Reg.No= <%= regno %><br>
		    Address= <%= address %><br>
			Age= <%= age %>
			
		</h3>
		
		
		<h4>Remarks - <%= remark %></h4>

</body>
</html>