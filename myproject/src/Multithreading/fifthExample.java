package Multithreading;

public class fifthExample implements Runnable {
	
	public void run()
	{
		System.out.println(Thread.currentThread().getName());
		System.out.println(Thread.currentThread().getPriority());
		
	}
	public static void main(String[] args) {
		Runnable r1=new fifthExample();
		
		Thread t1=new Thread(r1,"Mogambo");
		t1.setPriority(10);
		
		Thread t2=new Thread(r1,"kanchachina");
		
		Thread t3=new Thread(r1,"shakal");
		t3.setPriority(1);
		
		t1.start();
		t2.start();
		t3.start();
	}

}
