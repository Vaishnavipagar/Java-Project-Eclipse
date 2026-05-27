package com.NestedClassExample;

public class Dessert {
	static String type="Sizzler";
	int quantity=2;
	
	class Brownie {
		void bake(String ingred)
		{
			System.out.println("This is Farah khan's Chef");
			System.out.println("I am preparing " + ingred+" "+type);
			System.out.println("total of "+quantity+" "+ " quantity For Vaishnavi!");
			
		}
	}

}
