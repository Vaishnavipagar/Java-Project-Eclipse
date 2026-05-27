package com.IntelThread.Example;

public class TestAtm {
	public static void main(String[] args) throws InterruptedException {
	Atm atm=new Atm();
		Runnable r1=new Runnable() {
			public void run()
			{
				for(int i=1;i<=5;i++) {
					atm.withdraw(300);
				}
			}
		};
		Thread t1=new Thread(r1);
		
		Runnable r2=new Runnable() {
			public void run()
			{
				for(int i=1;i<=5;i++) {
					atm.deposit(200);
				}
			}
		};
		Thread t2=new Thread(r2);
		
		t1.start();
//		t1.join();//deadlock occur
		t2.start();
		t1.join();
		t2.join();
		
		System.out.println("Remaining balance= "+atm.balance);
		
		
	}

}
