package com.encapsulationExample;

public class product {
	private int id;
	private String name;
	private double price;
	private String tagline;
	private String category;
	
	//Empty constructor
    public product()
    {
    	
    }
    
  //parameterized constructor
    public product(int id,String name,double price,String tagline,String category)
    {
    	this.id=id;
    	this.name=name;
    	this.price=price;
    	this.tagline=tagline;
    	this.category=category;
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
	
	 public void setPrice(double price)
	 {
	        this.price = price;
	    }
	 public double getPrice() 
	 {
	        return price;
	    }
	 
	 public void setTagline(String tagline) 
	 {
	        this.tagline = tagline;
	    }
	 public String getTagline() {
	        return tagline;
	    }
	 public void setCategory(String category) {
	        this.category = category;
	    }

	 public String getCategory() {
	        return category;
	    }
	 public void display() {
	        System.out.println("ID: " + id + ", Name: " + name + ", Price: " + price + 
	                           ", Tagline: " + tagline + ", Category: " + category);
	    }
	

}
