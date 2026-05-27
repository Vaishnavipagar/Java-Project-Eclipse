package com.setExample;

import java.util.HashSet;

public class setExample1 {

	public static void main(String[] args) {
		HashSet<Integer> num=new HashSet<Integer>();
		num.add(10);
		num.add(20);
		num.add(30);
		//num.add(30) duplicate number not allow
		//num.add(null);
		num.add(40);
		num.add(50);
		num.add(60);
		
		
		System.out.println(num);
		System.out.println(num.hashCode());
		
	}

}
