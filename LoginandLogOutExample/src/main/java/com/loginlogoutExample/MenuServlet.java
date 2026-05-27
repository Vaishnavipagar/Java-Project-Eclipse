package com.loginlogoutExample;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


public class MenuServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	 
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		
		request.getRequestDispatcher("links.html").include(request, response);
		
		HttpSession session= request.getSession(false);
		
		if(session !=null) 
		{
			String user=(String) session.getAttribute("naam");
			out.println("<h4 style='float:right'>Hi "+user+"</h4>");
			out.println("<h3>KYA KHARIDNA CHAHTE HAI AAP?</h3>");
			out.println("<div>");
			out.println("<ol>");
			out.println("<li>Shoes</li>");
			out.println("<li>Sunglasses</li>");
			out.println("<li>Airpod</li>");
			out.println("<li>Suppliment</li>");
			out.println("<li>Dress</li>");
			out.println("<li> Titan Watch</li>");
			out.println("</ol>");
			out.println("</div>");
			
			
		}
		else {
			out.println("<h2>PLEASE LOGIN FIRST!</h2>");
			request.getRequestDispatcher("Loginpage.html").include(request, response);
		}
		
		
		
		
		
	}

}
