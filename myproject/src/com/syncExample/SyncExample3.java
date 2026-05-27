package com.syncExample;

public class SyncExample3 {
	String chabi="tala_chabi";
	
	public void dakhava()
	{
		System.out.println("Good morning");
		System.out.println("Savera hogaya utho");
		synchronized(chabi) //synchronized block
		{
			System.out.println("Aaj ka kya plan hai!");
			for(int i=1;i<=5;i++) {
				System.out.println(i);
			}
			System.out.println("plan sampla!");
		}
		System.out.println("Raat hogaya sojao");
		System.out.println("Good Night");
	}

	public static void main(String[] args) throws InterruptedException {
		SyncExample3 syn=new SyncExample3();
		Runnable r1=new Runnable() {
			public void run()
			{
				
				syn.dakhava();
			}
		
		};
		Thread t1=new Thread(r1);
		Thread t2=new Thread(r1);
		Thread t3=new Thread(r1);
		
		t1.start();
//		t1.join();
		t2.start();
//		t2.join();
		t3.start();
		
		
		}

}
