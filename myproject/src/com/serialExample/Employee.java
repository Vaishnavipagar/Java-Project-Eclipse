package com.serialExample;

import java.io.Serializable;

public class Employee implements Serializable
   {
	
	private static final long serialVersionUID=1L;
	
	 int id;
	 String name;
	 String address;
	 transient int salary;
	 
	 public Employee(int id, String name, String address, int salary) {
		super();
		this.id = id;
		this.name = name;
		this.address = address;
		this.salary = salary;
	 }
	  public void display()
	  {
		  System.out.println("ID: "+id);
		  System.out.println("Name: "+name);
		  System.out.println("Adress: "+address);
		  System.out.println("Salary: "+salary);
	  }
	 

}
