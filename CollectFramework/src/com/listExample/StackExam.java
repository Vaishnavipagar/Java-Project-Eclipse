package com.listExample;

import java.util.Stack;

public class StackExam {

	public static void main(String[] args) {
		Stack<String> paw=new Stack<String> ();
		paw.add("vada Paw");
		paw.add("Misal Paw");
		paw.add("Paw Bhaji");
		paw.add("Debeli");
		paw.add("Bhurji paw");
		paw.add("Samosa paw");
		paw.add("Pakora Paw");
		paw.addFirst("bun Maska");
		paw.addLast("Camp Burger");
		
		System.out.println(paw.pop());//LIFO
		paw.push("Paw patties");

		System.out.println(paw);
		System.out.println(paw.peek());
		System.out.println(paw);
	}

}
