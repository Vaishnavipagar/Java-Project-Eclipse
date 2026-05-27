package Multithreading;

public class sleep extends Thread {
	public void run()
	{
		for(int i=1;i<=5;i++) {
			System.out.println(i);
			try {
				Thread.sleep(2000);
			}catch(InterruptedException e) 
			{
				e.printStackTrace();
			}
		}
	}
	
	public static void main(String[] args) {
		sleep t1=new sleep();
		sleep t2=new sleep();
		sleep t3=new sleep();
		
		t1.start();
		t2.start();
		t3.start();
		
	}

}


