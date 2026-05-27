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


public class UpdateRestaurant extends HttpServlet {
	private static final long serialVersionUID = 1L;
	Connection con;
	
	public void init(ServletConfig config) throws ServletException {
		ServletContext context=config.getServletContext();
		String url=context.getInitParameter("dburl");
		String user=context.getInitParameter("dbuser");
		String pass=context.getInitParameter("dbpass");
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url, user, pass);
        } catch (Exception e) {
            e.printStackTrace();
        }
	}
			
  protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		  int id=Integer.parseInt(request.getParameter("rid"));

			String name = request.getParameter("rname");

			 
			  response.setContentType("text/html");
			  PrintWriter out=response.getWriter();
			  
			  
			  try {
				  Statement stmt  = con.createStatement();

					int u1=stmt.executeUpdate("update restaurant_data set Name='"+name+"' where id='"+id+"'");
					  if(u1 > 0)
					  {
						  out.println("<h2 align='center' style='color:green'>"
						  		+ "Restaurant Update Successfully!</h2>");

					  }
					  else
					  {
						  out.println("<h2 align='center' style='color:red'>"
						  		+ "Kuch TO Garbar Hai Baba!</h2>");
					  
					  }
					  }
				  catch(SQLException e)
				  {
					  
					  e.printStackTrace();
				  }
			}
	
     public void destroy() {
    	 try {
 			con.close();
 		} catch (SQLException e) {
 			
 			e.printStackTrace();
 		}
 	}

		
	}

