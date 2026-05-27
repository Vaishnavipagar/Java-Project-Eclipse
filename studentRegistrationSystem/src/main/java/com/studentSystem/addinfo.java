package com.studentSystem;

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


public class addinfo extends HttpServlet {
	private static final long serialVersionUID = 1L;

	Connection con;
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String dburl="jdbc:mysql://127.0.0.1:3306/studentdb";
		String dbuser="root";
		String dbpass="root@123";
		
		int id=Integer.parseInt(request.getParameter("uid"));
		String name=request.getParameter("uname");
		String email=request.getParameter("uemail");
		int age=Integer.parseInt(request.getParameter("uage"));
		String address=request.getParameter("uaddress");

		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			 con=DriverManager.getConnection(dburl,dbuser,dbpass);
			Statement stmt=con.createStatement();
			
		    int result=stmt.executeUpdate("insert into student values('"+id+"','"+name+"',"
				+ "'"+email+"','"+age+"','"+address+"')");
		    
		    
		    response.setContentType("text/html");
			  PrintWriter out=response.getWriter();
			  
			  
		    if(result>0)
		    {

		    out.println("<h2 style='color:green'>Add Recoreds!</h2>");
		    
		    
		    }
				
		    else {
		    	 out.println("<h2 align='center' style='color:red'>"
					  		+ "Kuch TO Garbar Hai Baba!</h2>");
		    }
				
		} catch (Exception e) {
			System.out.println(e.getMessage());
			// TODO Auto-generated catch block
		} 
		
		
		}
		
	public void destroy() {
		try {
			con.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
