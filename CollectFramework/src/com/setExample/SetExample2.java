package com.setExample;

import java.util.HashSet;

public class SetExample2 {

	public static void main(String[] args) {
		HashSet<String> str=new HashSet<String>();
		//str.add("hi");
		//str.add("Car");
		str.add("vaishnavi");
		str.add("aishwarya");
		str.add("sonal");
		str.add("prerna");
		str.add("milind");
		
//		System.out.println(str.hashCode());
		
		str.remove("sonal");
		System.out.println(str);
	}

}
