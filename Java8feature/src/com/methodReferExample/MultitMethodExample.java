package com.methodReferExample;

//MultiThread Example
public class MultitMethodExample {
	public static void bollywood()
	{
		System.out.println("Main hun Flying Jaat");
	}
	public static void dc()
	{
		System.out.println("Main hun Batman");
	}
	public static void Marvel()
	{
		System.out.println("Main hun Ironman");
	}

	public static void main(String[] args) {
		Runnable r1=MultitMethodExample ::bollywood;
		Thread t1=new Thread(r1);
		
		Thread t2= new Thread(MultitMethodExample :: dc);
		
		Thread t3=new Thread(MultitMethodExample ::Marvel);
		
		t1.start();
		t2.start();
		t3.start();
		
		

	}

}
