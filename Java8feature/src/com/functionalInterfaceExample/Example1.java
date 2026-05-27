package com.functionalInterfaceExample;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Example1 {

	public static void main(String[] args) {
	   //Supplier Example
//		Supplier<String> sup=()->{return "I am Supplier";};
		Supplier<String> sup=()->"I am Supplier";//single line la return chi garaj nhii
		String str=sup.get();
		System.out.println(str);
		
		//Consumer Example
		Consumer<Integer> con=(y)->System.out.println("The current year is "+y);
		con.accept(2025);
		
		//Predicate Example
		Predicate<Integer> pre=(age)->{
			if(age>=18) {
				return true;
			}
			else
			{
				return false;
			}
		};
		boolean bool=pre.test(24);//itya change karych age
		System.out.println(bool);//return type boolean
		
		
		//Function Example
		Function<Integer,String> fun=(n)->{
	    //Integer is a parameter and String is a return type
		if(n%2==0) {
			return "EVEN";
		}
		else
		{
			return "ODD";
		}
  
	};
	String result=fun.apply(23);
	System.out.println(result);

   }
}
