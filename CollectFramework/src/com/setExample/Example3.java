package com.setExample;


import java.util.LinkedHashSet;

public class Example3 {

	public static void main(String[] args) {
		LinkedHashSet<String> str=new LinkedHashSet<String>();

		str.add("vaishnavi");
		str.add("aishwarya");
		str.add("sonal");
		str.add("prerna");
		str.add("milind");
		str.add(null);
		str.add("aishwarya");
		str.addFirst("Guru");
		str.addLast("sagar");

		
		str.remove(null);
		System.out.println(str);
	}

}
