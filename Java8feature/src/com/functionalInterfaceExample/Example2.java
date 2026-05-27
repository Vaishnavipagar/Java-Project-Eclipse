package com.functionalInterfaceExample;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;

public class Example2 {
	public static List<Integer> display(int a,int b)
	{
		List<Integer> li=new ArrayList<Integer>();
		for(int i=a;i<=b;i++) {
			int num=i;
			int count=0;
			for(int j=1;j<=num;j++) {
				if(num%j==0) {
					count++;
				}
			}
			if(count==2) {
				li.add(num);
				
			}
		}
		return li;
		
	}
	
	
	public static void main(String[] args) {
		
		BiFunction <Integer,Integer,List<Integer>> bifu=Example2 :: display;
		List<Integer> prime=bifu.apply(10, 100);
		System.out.println(prime);
		
		
		
	}

}
