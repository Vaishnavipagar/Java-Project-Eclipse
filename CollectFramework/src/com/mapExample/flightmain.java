package com.mapExample;

import java.util.Map;
import java.util.TreeMap;
public class flightmain {
public static void main(String[] args) {
			customer1 cus1= new customer1(101,"Vaishnavi",22,"Kalwan");
			customer1 cus2= new customer1(202,"Aishwarya",23,"Nashik");
			customer1 cus3= new customer1(303,"Sonal",21,"Pune");
			customer1 cus4= new customer1(404,"Milind",24,"Mumbai");
			
			Flight1 fly1=new Flight1(1111,"Emrites","Mumbai","Dubai",25000);
			Flight1 fly2=new Flight1(2222,"Indigo","Pune","Kannur",6000);
			
			TreeMap<customer1,Flight1> udaan = new TreeMap<>();
			udaan.put(cus1, fly2);
			udaan.put(cus2, fly1);
			udaan.put(cus3, fly1);
			udaan.put(cus4, fly2);
			
			for(Map.Entry<customer1,Flight1> fly: udaan.entrySet())
			{
				customer1 cus= fly.getKey();
				Flight1 f= fly.getValue();
				
				System.out.println("Customer Details:");
				System.out.println(cus);
				System.out.println("Flight Info:");
				System.out.println(f);
				System.out.println("-----------------------------------------------------");
				
			}
			
			

			}

		}

	
