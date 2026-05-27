package com.servletExample;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class reportcardServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 
	        PrintWriter out = response.getWriter();
	       int id = Integer.parseInt(request.getParameter("studentId"));
	        String name = request.getParameter("studentName");
	        String address = request.getParameter("address");
	        int age = Integer.parseInt(request.getParameter("age"));
	        int math = Integer.parseInt(request.getParameter("math"));
	        int science = Integer.parseInt(request.getParameter("science"));
	        int geography = Integer.parseInt(request.getParameter("geography"));
	        int history = Integer.parseInt(request.getParameter("history"));
	        int sanskrit = Integer.parseInt(request.getParameter("sanskrit"));
	        
	     
	        int total = math + science + geography + history + sanskrit;
	        float percentage = total / 5.0f;
	        
	        String result = (percentage >= 35) ? "PASS" : "FAIL";
	        
	 
	        out.println("----- Student Report Card -----");
	        out.println("Student ID: " + id);
	        out.println("Name: " + name);
	        out.println("Address: " + address);
	        out.println("Age: " + age);
	        
	        out.println("-----------------------------");
	        out.println("Math: " + math);
	        out.println("Science: " + science);
	        out.println("Geography: " + geography);
	        out.println("History: " + history);
	        out.println("Sanskrit: " + sanskrit);
	        
	        out.println("-----------------------------");
	        out.println("Total Marks: " + total);
	        out.println("Percentage: " + percentage + "%");
	        out.println("Result: " + result);
	        
	        out.close();
	    }

	}


