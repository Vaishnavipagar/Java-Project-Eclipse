package com.lambdaExample;

import java.util.ArrayList;

//collection framewrok use lambda function
public class CollectionLambda {

	public static void main(String[] args) {
		ArrayList<String> cartoon=new ArrayList<String>();
		cartoon.add("Doraemon");
		cartoon.add("Shinchan");
		cartoon.add("Ninja Hatori");
		cartoon.add("Chota Bheem");
		cartoon.add("Oggy");
		cartoon.add("Jerry");
		cartoon.add("Spongebob");
		cartoon.add("Mowgli");
		 
		
//		for each loop
//		for(String c:cartoon) {
//			System.out.println(c);
//		}
		
		
//		for each method
  cartoon.forEach((c)->System.out.println(c));//predefined interface(consumer functional interface)
	
	}

}
