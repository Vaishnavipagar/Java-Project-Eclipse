package com.syncExample;

public class SyncExample2 {
	public synchronized  void display()//instance synchronized method
	{ 
		System.out.println("Before");
		System.out.println(Thread.currentThread().getName());
		for(int i=0;i<=5;i++) {
			System.out.println(i);
			
		}
		System.out.println("After");
	}

	public static void main(String[] args) {
		SyncExample2 sy=new SyncExample2();
		
		
	Runnable r1=new Runnable()
	{
		public void run()
		{
			sy.display();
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


