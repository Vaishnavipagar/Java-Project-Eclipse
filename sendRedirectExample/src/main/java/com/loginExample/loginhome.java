package com.loginExample;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class loginhome extends HttpServlet {
	private static final long serialVersionUID = 1L;

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String user=request.getParameter("user");
		String pass=request.getParameter("pass");
		
		String dburl="jdbc:mysql://127.0.0.1:3306/login53_54_ccsp11";
		String dbuser="root";
		String dbpass="root@123";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection(dburl,dbuser,dbpass);
			Statement stmt=con.createStatement();
			
	         ResultSet rs=stmt.executeQuery("select * from login_table where username='"+user+"' and password='"+pass+"'");
      
	
		if(rs.next()) {
			response.sendRedirect("welcome2");
		}
	
		else {
	       response.sendRedirect("login2.html");
	      
	    }	
		
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
	}

}
