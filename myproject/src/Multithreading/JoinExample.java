package Multithreading;

public class JoinExample extends Thread {
	public void run()
	{
		System.out.println("Welcome "+Thread.currentThread().getName());
		for(int i=1;i<=5;i++)
		{
			System.out.println(i);
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			}
		}
	}

	public static void main(String[] args) throws InterruptedException {
	 JoinExample t1=new JoinExample();
	 t1.setName("pehla");
	 JoinExample t2=new JoinExample();
	 t2.setName("Dusra");
	 JoinExample t3=new JoinExample();
	 t3.setName("Tisra");
	 
	 t1.start();
	 t1.join();
	 t2.start();
	 t2.join();
	 t3.start();
	 t3.join();
		System.out.println("Sampla visay");

	}

}
