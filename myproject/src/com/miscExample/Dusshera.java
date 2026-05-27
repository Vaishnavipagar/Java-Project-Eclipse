package com.miscExample;

public class Dusshera {
	public <T> void display(T value) {
		System.out.println(value);
	}
	public static void main(String args[]) {
		Dusshera dus=new Dusshera();
		dus.<String>display("Happy dussheara");
		dus.<Integer>display(501);
		dus.<Double>display(12345.6789);
		
	}

}
