package com.karologin;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

   
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	String user=request.getParameter("uname");
	String pass=request.getParameter("upass");
	
	String dburl="jdbc:mysql://127.0.0.1:3306/login53_54_ccsp11";
	String dbuser="root";
	String dbpass="root@123";
	
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection(dburl,dbuser,dbpass);
		Statement stmt=con.createStatement();
		
ResultSet rs=stmt.executeQuery("select * from login_table where username='"+user+"' and password='"+pass+"'");
		
		RequestDispatcher rd=request.getRequestDispatcher("home");
		if(rs.next()) {
			String msg="Aapka Swagat hai iss Servlet ki Journey me Miss. "+user;
			request.setAttribute("message", msg);
			rd.forward(request, response);
			
				
		}
		else {
			rd=request.getRequestDispatcher("LoginPage.html");
			response.setContentType("text/html");
			PrintWriter out=response.getWriter();
			
out.println("<h2 align='center' style='color:red'>" + "Invalid credentitals, please try again!</h2>");
			rd.include(request, response);
			
		}
		
		
	}catch(Exception e) {
		System.out.println(e.getMessage());
	}
	
	
		
	}

}
