package com.reportcard.controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.reportcard.model.MarksCalculations;
public class Ex1Marksheet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    int reg_no = Integer.parseInt(request.getParameter("sregno"));
	    String name = request.getParameter("sname");
	    String address = request.getParameter("saddress");
	    int age = Integer.parseInt(request.getParameter("sage"));

	    int ma = Integer.parseInt(request.getParameter("maths"));
	    int hi = Integer.parseInt(request.getParameter("history"));
	    int bio = Integer.parseInt(request.getParameter("biology"));
	    int phy = Integer.parseInt(request.getParameter("physics"));
	    int comp = Integer.parseInt(request.getParameter("computer"));

	    MarksCalculations model = new MarksCalculations();
	    String remarks = model.calculate(ma, hi, bio, phy, comp);

	    request.setAttribute("stuname", name);
	    request.setAttribute("sturegno", reg_no);
	    request.setAttribute("stuaddress", address);
	    request.setAttribute("stuage", age);
	    request.setAttribute("sturemarks", remarks);

	    RequestDispatcher rd = request.getRequestDispatcher("Output.jsp");
	    rd.forward(request, response);
	}


}



