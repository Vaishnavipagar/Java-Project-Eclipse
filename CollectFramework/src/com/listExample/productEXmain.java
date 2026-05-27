package com.listExample;

import java.util.ArrayList;
import java.util.Collections;

public class productEXmain {

	public static void main(String[] args) {
        productExample pro1=new productExample(101,"chloromint","Dubara mat puchna",2);
	    
        productExample pro2=new productExample(202,"Red Bull","Gives you wings",125);
	    
        productExample pro3=new productExample(303,"5-star","Eat 5 star ,Do nothing",20);
	    
        productExample pro4=new  productExample(404,"Melody","Melody itni chocolaty kyu hai",2);
	    
        productExample pro5=new productExample(505,"Ghadi","pehle istemal karo fir vishwas karo",60);
	    
	    ArrayList< productExample> Products=new ArrayList< productExample>();
	    Products.add(pro1);
	    Products.add(pro2);
	    Products.add(pro3);
	    Products.add(pro4);
	    Products.add(pro5);
	    
	    Collections.sort(Products ,new SortProduct());

        System.out.println("Products Sorted by Price (Low → High):");
        for (productExample p : Products) {
            System.out.println(p.getName() + " - ₹" + p.getPrice());
        }
	}

}
