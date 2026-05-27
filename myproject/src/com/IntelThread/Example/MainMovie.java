package com.IntelThread.Example;

public class MainMovie {

	public static void main(String[] args)throws InterruptedException
	{
		Movieclass mv=new Movieclass();
		Runnable r1=new Runnable() {
			public void run()
			{
				for(int i=1;i<=5;i++) {
					mv.movieTicket(30);
				}
			}
		};
		Thread t1=new Thread(r1);
		
		Runnable r2=new Runnable() {
			public void run()
			{
				for(int i=1;i<=5;i++) {
					mv.addshow(20);
				}
			}
		};
		Thread t2=new Thread(r2);
		t1.start();
		t2.start();
		t1.join();
		t2.join();
		System.out.println("Remaining Ticket= "+mv.availableTicket);
		
		
	}

}
