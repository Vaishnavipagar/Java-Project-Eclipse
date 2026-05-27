package com.servletExample;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class pratice extends HttpServlet {
	private static final long serialVersionUID = 1L;

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		ServletConfig config=getServletConfig();
		
		String cf=config.getInitParameter("cafe");
		
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		
		out.println("<html>");
		out.println("<head>");
		out.println("<title>Cyber Cafe</title>");
		out.println("</head>");
		out.println("<body>");
		out.println("<h2>Cyber Success Cafe madhe tumcha hardik swagat aaahe!</h2>");
		out.println("<p>Hamare cafe me sabse acha hai Samosa,Vada Paw,fry Idli"
				+ cf + ", Pani Puri,Maggi,Tawa Pulao,Cold Coffee.</p>");
		
		out.println("<p>Kindly order your preffered food and payment after it.</p>");
		out.println("<h3>SAMPLA VISHAY!</h3>");
		out.println("</body>");
		out.println("</html>");
		
			
	
	
		
		
		
	}

}
