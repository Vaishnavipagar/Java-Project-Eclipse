package com.syncExample;

public class SyncExample1 {
	public synchronized static void display()
	{ 
		System.out.println("Before");
		System.out.println(Thread.currentThread().getName());
		for(int i=0;i<=5;i++) {
			System.out.println(i);
			
		}
		System.out.println("After");
	}

	public static void main(String[] args) {
		Runnable r1=new Runnable()
	{
		public void run()
		{
			display();
		}
	};
	Thread t1=new Thread(r1,"Apple");
	Thread t2=new Thread(r1,"Banana");
	Thread t3=new Thread(r1,"Mango");
     
	t1.start();
	t2.start();
	t3.start();
	}

}
