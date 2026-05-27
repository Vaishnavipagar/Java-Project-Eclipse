package com.loginlogoutExample;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		request.getRequestDispatcher("links.html").include(request, response);
		
		String uname=request.getParameter("user");
		String upass=request.getParameter("pass");
		
		if(upass.equals("admin@123"))
		{
			out.println("<h4 align='center'>Welcome Mr/Miss/Mrs  "+uname+"</h4>");
			HttpSession session= request.getSession();
			session.setAttribute("naam", uname);
			
	}
		else {
			out.println("<h2 styles='color:red'>INVALID CREDENTIALS,PLEASE TRY AGAIN</h2>");
			request.getRequestDispatcher("Loginpage.html").include(request, response);
			
		}
		
	}

}
