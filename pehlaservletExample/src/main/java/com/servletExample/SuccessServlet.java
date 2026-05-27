package com.servletExample;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;



public class SuccessServlet extends GenericServlet {
	private static final long serialVersionUID = 1L;
       
    
   
	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
response.setContentType("text/html");
		
		PrintWriter out=response.getWriter();
		out.println("<html>");
		out.println("<head>");
		out.println("<title>Success Cafe</title>");
		out.println("</head>");
		out.println("<body>");
		out.println("<h2> Welcome too Success Cafe!</h2>");
		out.println("<p>Hamare hya success he syccess "
		+"Study Karo or Sucess Phavo.</p>");
		
		
		out.println("<p>Kindly Call me And Registred your name.</p>");
		
		out.println("<h3>Sampla Vishay</h3>");
		
		out.println("</body>");
		out.println("</html>");
	}

}
