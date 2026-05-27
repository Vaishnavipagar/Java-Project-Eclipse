package Multithreading;

public class SleepExample extends Thread{
	public void run()
	{
		System.out.println("Before Sleeping");
		try{
			Thread.sleep(2000);
		}catch(InterruptedException e)
		{
			e.printStackTrace();
		}
		System.out.println("After Sleeping");
	}
	
	
	public static void main(String[] args) {
		SleepExample t1=new SleepExample();
		SleepExample t2=new SleepExample();
		SleepExample t3=new SleepExample();
		
		t1.start();
		t2.start();
		t3.start();
		
	}

}
