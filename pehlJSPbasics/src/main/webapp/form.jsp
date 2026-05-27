<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Details:</title>
</head>
<body>
      <%
		String str = request.getParameter("naam").toLowerCase();
		String s[] = str.split(" ");
		String palin="";
		for(int i =0;i< s.length;i++)
		{
			StringBuffer sb = new StringBuffer(s[i]);
			sb.reverse();
			if(s[i].equals(sb.toString()))
			{
				palin = palin + s[i]+" ";
			}
		}
	%>
	<h2 align="center"> Palindrome words are</h2>
	<h3><%= palin %></h3>

    
</body>
</html>