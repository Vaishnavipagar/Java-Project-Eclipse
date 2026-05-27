package com.servletExample;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class Maharaja extends HttpServlet {
	private static final long serialVersionUID = 1L;

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		ServletConfig config=getServletConfig();
		
		// servelt context koyi bhi code mai direct access kr shakte hai becz- application scope
		ServletContext context=getServletContext();
		
		String raja=config.getInitParameter("rajaji");
		String sena=config.getInitParameter("senapati");
		String kaidi=config.getInitParameter("Kaidi");
		
	    //servlet context
		String gadi=context.getInitParameter("Tata");
		
		
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		
		out.println("<html>");
		out.println("<head>");
		out.println("<title> Cyber Success Saamrajya</title>");
		out.println("</head>");
		out.println("<body>");
		out.println("<h2>CYBER SUCCESS SAAMRAJYA ME AAPKA SWAGAT  HAI!</h2>");
		out.println("<h4>Maha Shakti Shali, Rajao ke Raja, Samrat,  Shri Shri Shri Java"
				+ "Dhurandhar, Samrat "+raja+" Maharaj padhar rahe hai!</h4>");
		out.println("<h4>Senapati Shri "+sena+" se niwedan hai ki kaidi ko pais kia jaye</h4>");
				
		
		out.println("<p>Kaidi "+kaidi+" ko Maharaj ke pass lejate hue</p>");
		
		out.println("<p>Kaidi ka Apradh dhandniyak Hai,Samrat"+raja+" Maharaj"
				+"ne umar kaid ki dand sunyai hai java ke sath!</p>");
		out.println("<p>Maharaj ka Rath"+gadi+"bulya jaye!</p>");

		out.println("</body>");
		out.println("</html>");
		
		}

}
