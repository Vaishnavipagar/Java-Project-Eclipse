package com.syncExample;

public class TestDeadlockClass {

	public static void main(String[] args) throws InterruptedException {
		Runnable r1=new Runnable() {
			public void run() {
				khana.tiranga();
			}
		};
		Thread t1=new Thread(r1);
		
		Runnable r2=new Runnable() {
				public void run() {
					khana.pk_biryani();
				}
			};
			Thread t2=new Thread(r2);
			
			t1.start();
			t1.join();
			t2.start();
			
}

}
