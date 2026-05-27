package com.servletExample;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;


public class CyberServlet extends GenericServlet {
	private static final long serialVersionUID = 1L;


	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
		response.setContentType("text.html");	
		PrintWriter out=response.getWriter();
		out.println("<html>");
		out.println("<head>");
		out.println("<title>Cyber Cafe</title>");
		out.println("</head");
		out.println("<body>");
		out.println("<h2>Cyber Success Cafe madhe tumcha hardik swagat aaahe!</h2>");
		out.println("<p>Hamare cafe me sabse acha hai Samosa,Vada Paw,fry Idli"
				+"Pani Puri,Maggi,Tawa Pulao,Cold Coffee.</p>");
		
		out.println("<p>Kindly order your preffered food and payment after it.</p>");
		out.println("<h3>SAMPLA VISHAY!</h3>");
		out.println("</body>");
		out.println("</html>");
		
		
		
		
	}

}
