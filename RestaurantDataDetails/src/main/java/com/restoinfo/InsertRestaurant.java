package com.restoinfo;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class InsertRestaurant extends HttpServlet {
	private static final long serialVersionUID = 1L;
	Connection con;

	public void init(ServletConfig config) throws ServletException {
		ServletContext context=config.getServletContext();
		String url=context.getInitParameter("dburl");
		String user=context.getInitParameter("dbuser");
		String pass=context.getInitParameter("dbpass");
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
		
			e.printStackTrace();
		}
		
		try {
			con=DriverManager.getConnection(url,user,pass);
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
	}


	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	       
		String name=request.getParameter("rname");
		String address=request.getParameter("raddress");
		String chef_best=request.getParameter("rchefbest");
		double rating=Double.parseDouble(request.getParameter("rrating"));
		
		try {
			Statement stmt=con.createStatement();
			int result=stmt.executeUpdate("insert into restaurant_data(name,address,chef_best,rating)"
					+ " values('"+name+"','"+address+"','"+chef_best+"','"+rating+"')");
			response.setContentType("text/html");
			PrintWriter out=response.getWriter();
			
			if(result>0) {
				out.println("<h2 align='center' style='color:green'>"
					+"RESTAURANT ADDED SUCCESSFULLY</h2>");
			}
			else {
				out.println("<h2 align='center' style='red'>"
						+"KUCH TO GARBAR HAI BABA!</h2>");
					
			}
			}
		catch(SQLException e){
			e.printStackTrace();
			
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
