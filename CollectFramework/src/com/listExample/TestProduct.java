package com.listExample;

import java.util.ArrayList;

public class TestProduct {

	public static void main(String[] args) {
	    Product pro1=new Product(101,"chloromint","Dubara mat puchna",2);
	    
	    Product pro2=new Product(202,"Red Bull","Gives you wings",125);
	    
	    Product pro3=new Product(303,"5-star","Eat 5 star ,Do nothing",20);
	    
	    Product pro4=new Product(404,"Melody","Melody itni chocolaty kyu hai",2);
	    
	    Product pro5=new Product(505,"Ghadi","pehle istemal karo fir vishwas karo",60);
	    
	    ArrayList<Product> Products=new ArrayList<Product>();
	    Products.add(pro1);
	    Products.add(pro2);
	    Products.add(pro3);
	    Products.add(pro4);
	    Products.add(pro5);
	    
	    for(Product p: Products) {
	    	if(p.getPrice()>20)
	    	{
	    		System.out.println(p.getName()+"-------"+p.getTagline());
	    	}
	    }
	    
	}

}

//id,name,age,deparment,salary