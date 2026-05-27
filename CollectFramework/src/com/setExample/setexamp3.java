package com.setExample;

import java.util.TreeSet;

public class setexamp3 {

	public static void main(String[] args) {
		TreeSet<String> ipl=new TreeSet<String>();
		ipl.add("RCB");
		ipl.add("PBKS");
		ipl.add("GT");
		ipl.add("MI");
		ipl.add("KKR");
		ipl.add("LSG");
		ipl.add("DC");
		ipl.add("SRH");
		ipl.add("RR");
		ipl.add("CSK");
		
		System.out.println(ipl);
		//System.out.println(ipl.descendingSet());
		
		System.out.println(ipl.headSet("MI"));
		System.out.println(ipl.headSet("MI",true));
		System.out.println(ipl.tailSet("MI"));
		System.out.println(ipl.tailSet("MI",false));
		
		System.out.println(ipl.subSet("GT","RCB"));
		System.out.println(ipl.subSet("GT",true,"RCB",true));
		
		//System.out.println(ipl.subSet("GT",false,"RCB",false));
		System.out.println(ipl.higher("LSG"));//aage ka number
		
		System.out.println(ipl.lower("LSG"));//piche ka number
		
		
		
		
		
		
	}

}
