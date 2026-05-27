package com.optionalclassExample;

import java.util.Optional;

public class OPTExample {

	public static void main(String[] args) {
		String city[]=new String[10];
		
		city[7]="Ranchi";
		
	Optional<String> jagah=Optional.ofNullable(city[4]);
//		Optional<String> jagah=Optional.of(city[4]);
		if(jagah.isPresent())
		{
			System.out.println(jagah.get());
		}
		else
		{
//			System.out.println("JAGAH NAHI MIL RAHA");
//			System.out.println(jagah.orElse("NO LOCATION FOUND!"));
			jagah.orElseThrow();
		}
		
	}
}
