package com.mapExample;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
public class TreeMapExample {
	public static void main(String[] args) {
		TreeMap<Integer,String> fruits=new TreeMap<Integer,String>();
		fruits.put(100, "Mango");
		fruits.put(125, "Apple");
		fruits.put(40, "Banana");
	    fruits.put(90, "Custard Apple");
		fruits.put(50, "Water Melon");
		fruits.put(200, "Orange");
		fruits.put(150, "Dragon Fruits");
	
		fruits.putIfAbsent(70,"Grapes");
		System.out.println(fruits);
		
		
//		for (Map.Entry<Integer, String> fru : fruits.entrySet()) {
//            System.out.println(fru.getKey() +"--------"+fru.getValue());
//    }
		Set<Map.Entry<Integer,String>> mapset = fruits.entrySet();
		Iterator<Map.Entry<Integer,String>> itr = mapset.iterator();
		while(itr.hasNext()) {
			Map.Entry<Integer,String> f = itr.next();
			System.out.println(f.getKey()+"---------"+f.getValue());
	}
	

	}
}
