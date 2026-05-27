package com.encapsulationExample;

public class mainproduct {
	public static void main(String[] args)
	{
		    product p1 = new product(101, "Laptop", 55000, "Work smart!", "Electronics");
	        product p2 = new product(102, "Shoes", 1200, "Walk in style", "Fashion");
	        product p3 = new product(103, "Mobile", 25000, "Stay connected", "Electronics");
	        product p4 = new product(104, "Book", 300, "Read & grow", "Education");
	        product p5 = new product(105, "Watch", 800, "Time matters", "Accessories");
	        
	        product p6 = new product();
	        p6.setId(106);
	        p6.setName("Pen");
	        p6.setPrice(50);
	        p6.setTagline("Write your future");
	        p6.setCategory("Stationery");
	        
	        
	        product p7 = new product();
	        p7.setId(107);
	        p7.setName("Bag");
	        p7.setPrice(900);
	        p7.setTagline("Carry your world");
	        p7.setCategory("Fashion");
	        
	        
	        product p8 = new product();
	        p8.setId(108);
	        p8.setName("Headphones");
	        p8.setPrice(1500);
	        p8.setTagline("Feel the music");
	        p8.setCategory("Electronics");

	        product p9 = new product();
	        p9.setId(109);
	        p9.setName("Bottle");
	        p9.setPrice(250);
	        p9.setTagline("Stay hydrated");
	        p9.setCategory("Kitchen");

	        product p10 = new product();
	        p10.setId(110);
	        p10.setName("Table");
	        p10.setPrice(2000);
	        p10.setTagline("Work with comfort");
	        p10.setCategory("Furniture");
	        
	      //p1.display();
	     // p2.display();
	        p2.setTagline("Run with confidence");
	        p2.setPrice(1500);
	        p7.setTagline("Stylish and strong");
	        p7.setPrice(1200);
	        System.out.println("Updated products:");
	        p2.display();
	        p7.display();
	        
	        System.out.println(" Filter products by category");
	        if(p1.getCategory().equalsIgnoreCase("Electronics"))
	            p1.display();
	        
	        
	        
	       System.out.println(" Checking product prices..");

	        if(p1.getPrice() > 500) 
	            System.out.println(p1.getName() + " price is more than 500");
	       if(p2.getPrice() > 500) 
	            System.out.println(p2.getName() + " price is more than 500");
	        if(p3.getPrice() > 500) 
	            System.out.println(p3.getName() + " price is more than 500");
	        if(p4.getPrice() > 500) 
	            System.out.println(p4.getName() + " price is more than 500");
	      if(p5.getPrice() > 500) 
	            System.out.println(p5.getName() + " price is more than 500");
	       if(p6.getPrice() > 500) 
	            System.out.println(p6.getName() + " price is more than 500");
	       if(p7.getPrice() > 500) 
	            System.out.println(p7.getName() + " price is more than 500");
	       if(p8.getPrice() > 500) 
	            System.out.println(p8.getName() + " price is more than 500");
	        if(p9.getPrice() > 500) 
	            System.out.println(p9.getName() + " price is more than 500");
	       if(p10.getPrice() > 500) 
	            System.out.println(p10.getName() + " price is more than 500");
	       

	}
	
	        
	}


