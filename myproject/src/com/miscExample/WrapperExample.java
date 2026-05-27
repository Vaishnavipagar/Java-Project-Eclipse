package com.miscExample;

public class WrapperExample {

	public static void main(String[] args) {
		int a=123;
		System.out.println(a);
		
		Integer b=a;//Auto-Boxing
		System.out.println(b);
		
		Integer  c=123;
		System.out.println(b==c);//1233--false
		System.out.println(b.equals(c));
		
		
		
		Integer q=456;
		int r=q;//Auto-Unboxing
		System.out.println(r);

	}

}
