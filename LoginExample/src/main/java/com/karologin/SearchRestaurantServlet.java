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




public class SearchRestaurantServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name = request.getParameter("rname");

        String url = "jdbc:mysql://127.0.0.1:3306/restaurant_db";
        String user = "root";
        String pass = "root@123";
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, pass);
            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery("SELECT * FROM restaurant WHERE name='" + name + "'");
            RequestDispatcher rd = request.getRequestDispatcher("showResto");

            if (rs.next()) {
                String data = "Name: " + rs.getString("name") +
                              ", Address: " + rs.getString("address") +
                              ", Chef Best: " + rs.getString("chefbest");

                request.setAttribute("restoData", data);
                rd.forward(request, response);
            }
            else {
                rd = request.getRequestDispatcher("SearchRestaurant.html");

                response.setContentType("text/html");
                PrintWriter out = response.getWriter();
                out.println("<h2 align='center' style='color:red;'>Restaurant Not Found!</h2>");

                rd.include(request, response);
            }
            
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }
	}
}

