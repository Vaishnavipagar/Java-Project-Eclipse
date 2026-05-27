package com.filterkaro;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpFilter;


public class SampleFilter extends HttpFilter implements Filter {

	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
     	//This will execute before servlet.
		PrintWriter out=response.getWriter();
		out.println("MAHARAJ SABHA ME PADHAR RAHE HAI!");
		out.println("KAIDI KO PESH KIA JAYE!");
		
		//form  here the request will go the servlet.
		
		chain.doFilter(request, response);
		
		out.println("YAMRAJ KAIDI KO KUMBHIPAKAM CONTINUE KARNE LETATE HUE!");
		out.println("SAMPLA VISHAY!");
		
	}
	}
