package com.sessionExample;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String uname=request.getParameter("user");
		String upass=request.getParameter("pass");
		
		HttpSession session=request.getSession();
		
		//cookies
		Cookie cookies[]=request.getCookies();
		for(int i=0;i<cookies.length;i++) {
			System.out.println(cookies[i].getName());
			System.out.println(cookies[i].getValue());
			
		}
		
		response.addCookie(new Cookie("bhoot","Majulika_Didi"));
		response.addCookie(new Cookie("baba","Rooh_Baba"));
		response.addCookie(new Cookie("Sarkta","Stree"));
			
			
			
		if(uname.equals("Vaishnavi") && upass.equals("1234"))
		{
			session.setAttribute("naam", uname);
			session.setAttribute("address", uname);
			response.sendRedirect("astro");
		}
		else {
			RequestDispatcher rd=request.getRequestDispatcher("Loginpage.html");
			response.setContentType("text/html");
			PrintWriter out=response.getWriter();
			out.println("<h2 style='color:red'>INVALID CREDENTIALS</h2>");
			rd.include(request, response);
		}
		
		
		
	}

}