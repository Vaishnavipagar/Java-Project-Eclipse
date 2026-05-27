package com.methodReferExample;

public class Stock {
	
	public Stock() {
		
	}
	public Stock(String name) {
		System.out.println(name+" - Isko lia toh life secured!");
	}
	
	public static void display(String name) {//static
		System.out.println(name+" - Isko laga dala toh life jhingalala");
	}
	
	public void dakhava(String name)//instance
	{
		System.out.println(name+" - ye lia toh khatam tata bye bye ");
	}
	public static void main(String[] args) {
		
//		IPO ipo=(n)->display(n);
		
		IPO ipo=Stock :: display;//static method refernce(class Name)
		ipo.listing("LG");
		
		Stock st=new Stock();
		IPO ipo2=st :: dakhava;//instance method refernce(object)
		ipo2.listing("Paytm");
		
		IPO ipo3=Stock :: new;//constructor method
		ipo3.listing("Waree Energies");
	
	}

}
