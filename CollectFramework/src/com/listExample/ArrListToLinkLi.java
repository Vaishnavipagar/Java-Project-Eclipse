package com.listExample;

import java.util.ArrayList;
import java.util.LinkedList;

public class ArrListToLinkLi {

	public static void main(String[] args) {
		ArrayList<String> arrli=new ArrayList<String>();
		arrli.add("Golden Retriever");
		arrli.add("Beagul");
		arrli.add("Husky");
		arrli.add("German Shepherd");
		arrli.add("Apso");
		arrli.add("French Bull");
		arrli.add("Dobberman");
		arrli.add("Great Den");
		
		LinkedList<String> dogs =new LinkedList<String>(arrli);
		
		//array list cha object linkedlist constructor madhe takych conversion
//		for(int i=0;i<arrli.size();i++)
//		{
//			dogs.add(arrli.get(i));
//		}
		System.out.println(dogs);
		
		
		
		
	}

}
