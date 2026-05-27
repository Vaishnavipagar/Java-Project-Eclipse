package com.studentSystem;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class deleteinfo extends HttpServlet {
	private static final long serialVersionUID = 1L;

	Connection con;
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String dburl="jdbc:mysql://127.0.0.1:3306/studentdb";
		String dbuser="root";
		String dbpass="root@123";
		
		
		String name=request.getParameter("uname");
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			con = DriverManager.getConnection(dburl,dbuser,dbpass);
			
			Statement stmt=con.createStatement();
			
			int rs=stmt.executeUpdate("delete from student where name='"+name+"'");
			
			response.setContentType("text/html");
			PrintWriter out=response.getWriter();
			
			
			
			if(rs>0)
			{
				out.println("<h2>Delete Recoreds</h2>");
				
			}
			else {
				out.println("<h2>Kuch to gadbad Hai</h2>");
			}
			
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();

		}
		try {
			con.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		

	}

}
