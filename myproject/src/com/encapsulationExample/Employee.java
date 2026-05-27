package com.encapsulationExample;
//POJO CLASS
public class Employee {
	private int id;
    private String name;
    private int salary;
    private String address;
    //Empty constructor
    public Employee()
    {
    	
    }
    //constructor
    public Employee(int id,String name,int salary,String address)
    {
    	this.id=id;
    	this.name=name;
    	this.salary=salary;
    	this.address=address;
    	}
    //Getters and Setter
    public void setId(int id)
	{
		this.id=id;
		
	}
	public int getId()
	{
		return id;
	}
	
	public void setName(String name)
	{
		this.name=name;
	}
	public String getName()
	{
		return name;
	}
	public void setAge(int salary)
	{
		this.salary=salary;
	}
	public int getSalaryn()
	{
		return salary;
	}
	public void setAddress(String address)
	{
		this.address=address;
	}
	public String getAddress()
	{
		return address;
	}
	
	
	
	public void display()
	{
		System.out.println("Employee Info:-");
		System.out.println("ID: "+id+"  Name: "+name);
		System.out.println("Salary: "+salary);
		System.out.println("Address: "+address);
		
//		if (salary > 3000) {
//	        System.out.println("This employee earns more than 3000.");
//			
//	    } 
//		 else {
//		        System.out.println("This employee earns 3000 or less.");
//		    }

		
	}
}
