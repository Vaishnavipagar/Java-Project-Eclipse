package com.setExample;

import java.util.TreeSet;

public class FlightMain {

	public static void main(String[] args) {
		Flights fly1=new Flights(1,"Emirates","Mumbai","Dubai",25000);
		Flights fly2=new Flights(2,"Luftansa","London","New York",23000);
		Flights fly3=new Flights(3,"Akasa Air","Pune","Goa",2900);
		Flights fly4=new Flights(4,"Indigo","Bagdogra","Pune",11000);
		Flights fly5=new Flights(5,"Spice Jet","bangalore","Delhi",7000);
		
		//SortByFare sf=new SortByFare();
		
		TreeSet<Flights> flight=new TreeSet<Flights>(new SortByName());
		flight.add(fly1);
		flight.add(fly2);
		flight.add(fly3);
		flight.add(fly4);
		flight.add(fly5);
		
		for(Flights fly : flight) {
			System.out.println("Flights Details:");
			System.out.println(fly.getName());
			System.out.println(fly.getF_from()+"--"+fly.getF_to());
			System.out.println(fly.getFare());
			System.out.println("-----------------------");
			
			
		}

	}

}
