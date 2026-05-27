package com.mapExample;
import java.util.Hashtable;
public class HashtableExample {

	public static void main(String[] args) {
		Hashtable<Integer,String> veg = new Hashtable<Integer,String>();
        veg.put(10, "Potato");
		veg.put(20, "Tomato");
		veg.put(30, "Brinjal");
		veg.put(40, "Onion");
		veg.put(50, "Cucumber");
		veg.put(60, "Bottle Guord");
		
		System.out.println(veg);
		
//it is combination of hashing iterate decending  and ascending (black tree)
	}

}
