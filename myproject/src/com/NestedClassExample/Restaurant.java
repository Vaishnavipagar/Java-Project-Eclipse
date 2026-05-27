package com.NestedClassExample;

public class Restaurant {
	static String order="Veg Mexican Sizzler";
	static class Chef{
//		static void ingradients(String ingred)/
		void ingradients(String ingred)
		{
			System.out.println("This is chef khurana and i " + " am preparing "+ order +" today ");
			System.out.println("The main Ingredient for it is "+ ingred);
			}
	}

}
