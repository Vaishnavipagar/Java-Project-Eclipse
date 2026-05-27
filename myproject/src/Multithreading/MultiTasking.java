package Multithreading;

public class MultiTasking {
	public static void singing()
	{
		System.out.println("I love singing soft bollywood songs!");
	}
	public static void reading()
	{
		System.out.println("I love reading books!");
	}
	public static void bgmi()
	{
		System.out.println("I love BGMI!");
	}
	
	public static void main(String[] args) {
		Runnable r1=new Runnable() {
			public void run()
			{
				singing();
			}
		};
		Thread t1=new Thread(r1);
		
		
		Runnable r2=new Runnable() {
			public void run()
			{
				reading();
			}
		};
		Thread t2=new Thread(r2);
		
		Runnable r3=new Runnable() {
			public void run()
			{
				bgmi();
			}
		};
		Thread t3=new Thread(r3);
		
		t1.start();
		t2.start();
		t3.start();
		

	}

}
