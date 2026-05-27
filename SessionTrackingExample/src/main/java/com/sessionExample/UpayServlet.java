package com.sessionExample;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class UpayServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session=request.getSession();
		
		Cookie cookies[]=request.getCookies();
		for(int i=0;i<cookies.length;i++) {
			System.out.println(cookies[i].getName());
			System.out.println(cookies[i].getValue());
			
		}
		
		
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		out.println("<h2>Welcome Miss. "+session.getAttribute("naam")+" To ASTROWORLD Solution!</h2>");
		out.println("<h3>Aapke problems ke anusar aapko PREMYOG KI TAKLEEF HAI!</h3>");
		out.println("<h4>Aapke Upay ye hai ki aapko raat ko jaagna hai aur din ko sona hai!</h4>");
		out.println("<h5>Har din raat ko ghar ke bhar jana hai peepal ke Jhar ke Niche</h5>");
		out.println("<h6>Waha se wapas rengte hue ghar aana hoga!</h6>");
		out.println("<p>YE KARNE SE KRIPA BARSEGI</p>");
		out.println("Cyber Sucess mya swagat hai!" + session.getAttribute("address"));
		
	}

}
