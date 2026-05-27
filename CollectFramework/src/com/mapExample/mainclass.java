package com.mapExample;

import java.util.HashMap;
import java.util.Map;

public class mainclass {

	public static void main(String[] args) {
	customer cus1= new customer(101,"Vaishnavi",22,"Kalwan");
	customer cus2= new customer(202,"Aishwarya",23,"Nashik");
	customer cus3= new customer(303,"Sonal",21,"Pune");
	customer cus4= new customer(404,"Milind",22,"Mumbai");
	
	Flight fly1=new Flight(1111,"Emrites","Mumbai","Dubai",25000);
	Flight fly2=new Flight(2222,"Indigo","Pune","Kannur",6000);
	
	HashMap<customer,Flight> udaan = new HashMap<customer,Flight>();
	udaan.put(cus1, fly2);
	udaan.put(cus2, fly1);
	udaan.put(cus3, fly1);
	udaan.put(cus4, fly2);
	
	for(Map.Entry<customer,Flight> fly: udaan.entrySet())
	{
		customer cus= fly.getKey();
		Flight f= fly.getValue();
		
		System.out.println("Customer Details:");
		System.out.println(cus);
		System.out.println("Flight Info:");
		System.out.println(f);
		System.out.println("-----------------------------------------------------");
		
	}
	
	

	}

}
