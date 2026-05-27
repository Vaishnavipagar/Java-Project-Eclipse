package com.karologin;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class RegistrationServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int id=Integer.parseInt(request.getParameter("uid"));
		String name=request.getParameter("uname1");
		
		String user = request.getParameter("uname");
		String pass= request.getParameter("upass");
		int age=Integer.parseInt(request.getParameter("uage"));
		String address=request.getParameter("uaddress");
		
		
		String dburl="jdbc:mysql://localhost:3306/login53_54_ccsp11";
		String dbuser="root";
		String dbpass="root@123";
		
		try {
			
			
			Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con=DriverManager.getConnection(dburl,dbuser,dbpass);
		
		Statement stmt=con.createStatement();
		  int result = stmt.executeUpdate("insert into login_table(id,name,username,password,age,address) "
			  		+ "values('"+id+"','"+name+"','"+user+"','"+pass+"','"+age+"','"+address+"')");
			  
			  
			  response.setContentType("text/html");
			  PrintWriter out=response.getWriter();
			  
			  if(result > 0)
			  {
				  out.println("<h2 align='center' style='color:green'>"
				  		+ " Registration Successfully!</h2>");

			  }
			  else
			  {
				  out.println("<h2 align='center' style='color:red'>"
				  		+ "Kuch To Garbar Hai Baba!</h2>");
			  }
		}
		catch(SQLException | ClassNotFoundException e)
		  {
			  
			  e.printStackTrace();
			  }
		
		
		}
	}

		
		
		
	