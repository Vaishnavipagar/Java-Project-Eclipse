package com.listExample;

import java.util.Vector;

public class VectoExam {

	public static void main(String[] args) {
		Vector<String> vec=new Vector<String>();
		vec.add("Irish Coffee");
		vec.add("Filter Coffee");
		vec.add("Cuppachino");
		vec.add("Mochachino");
		vec.add("Mochachino");
		vec.add(null);
		vec.addFirst("Latte");
		vec.addLast("Dalgona Coffee");
		vec.addElement("Black Coffee");
		
		System.out.println(vec);
		vec.remove("Latte");
		System.out.println(vec);

	}

}
