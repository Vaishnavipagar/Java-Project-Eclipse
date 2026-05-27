package com.mapExample;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class MapExample1 {

	public static void main(String[] args) {
		HashMap<Integer,String> fruits=new HashMap<Integer,String>();
		fruits.put(10, "Mango");
		fruits.put(20, "Apple");
		//fruits.put(null, "Banana");
		fruits.put(30, null);
		fruits.put(40, "Custard Apple");
		fruits.put(50, null);
		fruits.put(60, "Orange");
		fruits.put(20, "Dragon Fruits");//this will update the value of key 20
		//it can only accept one null key
		//it can have many null value 
		
		//fruits.remove(30);
		fruits.remove(30,null);
		fruits.putIfAbsent(70,"Grapes");
		
		System.out.println(fruits);
		//System.out.println(fruits.get(40));
		
		//you cannot iterate map directly
	    //conversion of  map to set
		Set<Map.Entry<Integer,String>> mapset = fruits.entrySet();
		
		//iterating set using Iterator
		Iterator<Map.Entry<Integer,String>> itr = mapset.iterator();
		
		while(itr.hasNext()) {
			Map.Entry<Integer,String> f = itr.next();
			System.out.println(f.getKey()+"---------"+f.getValue());
			
			
			
			//Iterating using for each loop
//			for (Map.Entry<Integer, String> fru : fruits.entrySet()) {
//	            System.out.println(fru.getKey() +"--------"+fru.getValue());
//        }
		}
		
		
	}

}
