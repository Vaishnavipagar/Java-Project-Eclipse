package com.setExample;

import java.util.TreeSet;

public class SetExamp2 {

	public static void main(String[] args) {
		TreeSet<Integer> num =new TreeSet<Integer>();
		//sorted order tree set
		num.add(22);
		num.add(45);
		num.add(11);
		num.add(333);
		//num.add(333); duplicates not allow
		//num.add(null); null value not allow
		num.add(181);
		num.add(999);
		num.add(81);
		num.add(969);
		num.add(575);
		num.add(18);
		
		System.out.println(num);
		System.out.println(num.descendingSet());
		
	}

}
