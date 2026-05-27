package com.NestedClassExample;

public class TestClass {

	public static void main(String[] args) {
		Restaurant.Chef cf=new Restaurant.Chef();
		cf.ingradients("Mexican Sauce");
//		Restaurant.Chef.ingradients("Maxican Sauce");
		
		
		Dessert d=new Dessert();
		Dessert.Brownie b=d.new Brownie();
		b.bake("Nutty Chocolate Brownie");

	}

}
