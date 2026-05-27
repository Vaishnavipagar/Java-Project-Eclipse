package com.servletExample;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class PrimeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	 
	 int num =Integer.parseInt(request.getParameter("number"));
	 String str="";
	 int count=0;
	 for(int i=1;i<=num;i++) {
		 if(num%i==0) {
			 count++;
		 }
	 }
	 if(count==2) {
		 str=" Is Prime Number";
	 }
	 else {
		 str=" Is not Prime Number";
	 }
	 PrintWriter out=response.getWriter();
	 out.println(num+" "+str);
	 //form banvto tewa dopost karych

   }
	

}
