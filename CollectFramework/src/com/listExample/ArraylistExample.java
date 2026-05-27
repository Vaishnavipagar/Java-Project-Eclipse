package com.listExample;

import java.util.ArrayList;

public class ArraylistExample {

	public static void main(String[] args) {
		ArrayList<String> khana =new ArrayList<String>();
		khana.add("Biryani");
		khana.add("Waffles");
		khana.add("Pizza");
		khana.add("Misal paw");
		khana.add("paw bhaji");
		khana.add(null);
		khana.add("Puri bhaji");
		khana.add("Biryani");
		khana.add("Burger");
		khana.add("momo");
		khana.add(null);
		khana.add("Paw bhaji");
		khana.add("Biryani");
		
		System.out.println(khana);
		//removing 
       khana.remove("Pizza");
//		khana.remove(2);
		
		System.out.println(khana);
		
		//fetching using index
		System.out.println(khana.get(6));
		
		//adding element in between
		khana.add(6,"puran poli");
		System.out.println(khana);
		
		//updating an index value
		khana.set(7, "Paneer Biryani");
		System.out.println(khana);

	}

}
