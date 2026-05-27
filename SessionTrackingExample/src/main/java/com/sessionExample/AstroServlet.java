package com.sessionExample;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


public class AstroServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	     HttpSession session=request.getSession();
	     
	     //cookie
	     Cookie cookies[]=request.getCookies();
			for(int i=0;i<cookies.length;i++) {
				System.out.println(cookies[i].getName());
				System.out.println(cookies[i].getValue());
				
			}
		
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		out.println("<h2 align='center'>ASTROWORLD ME AAPKA HARDIK SWAGAT HAI!");
		out.println("<h4>Hume aapke bare me sab pata hai Miss. "+session.getAttribute("naam")+"</h4>");
		out.println("Aapki Takleef  ye hai ki aapko neend nhi aata,bhuk nahi lagta,"
		+" kuch samaj nhi aata,din bhar bechan rehte ho!");
		out.println("<a href='upay'>Kindly Click here Solution</a>");
		out.println("Hello Cyber Sucess "+ session.getAttribute("address"));
		
  }

}
