package com.mapExample;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
public class linkedHashmap {

	public static void main(String[] args) {
		LinkedHashMap<Integer,String> fruits=new LinkedHashMap<Integer,String>();
		fruits.put(100, "Mango");
		fruits.put(125, "Apple");
		fruits.put(40, "Banana");
	    fruits.put(90, "Custard Apple");
		fruits.put(50, "Water Melon");
		fruits.put(200, "Orange");
		fruits.put(150, "Dragon Fruits");
	
		fruits.putIfAbsent(70,"Grapes");
		System.out.println(fruits);
		
		
//		Set<Map.Entry<Integer,String>> mapset = fruits.entrySet();
//		Iterator<Map.Entry<Integer,String>> itr = mapset.iterator();
//		while(itr.hasNext()) {
//			Map.Entry<Integer,String> f = itr.next();
//			System.out.println(f.getKey()+"---------"+f.getValue());
//	}
		for (Map.Entry<Integer, String> fru : fruits.entrySet()) {
            System.out.println(fru.getKey() +"--------"+fru.getValue());
    }
		
}
}
