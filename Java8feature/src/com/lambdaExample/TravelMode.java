package com.lambdaExample;
@FunctionalInterface
public interface TravelMode {
	public int booking(String from,String to);
	public static void billing() {
		System.out.println("Your Bill amount is 5000");
	}
	

}
