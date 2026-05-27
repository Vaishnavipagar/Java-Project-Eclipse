package com.servletExample;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class secondExample extends HttpServlet {
	private static final long serialVersionUID = 1L;
	


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		out.println("<html>");
		out.println("<head>");
		out.println("<title>Khana Khazana</title>");
		out.println("</head>");
		out.println("<body>");
		out.println("<h2>Miss. Vaishnavi is hungry,lets give her food!</h2>");
		out.println("<p>1. Pani se pet Bharlo</p>");
		out.println("<p>2. Hawa se  pet Bharlo</p>");
		out.println("<p>3. Patto se pet Bharlo </p>");
		out.println("<p>4. Dhoop ki kiran kha lo(Vitamin D)!</p>");
		out.println("</body>");
		out.println("</html>");
	
	
	}
}
