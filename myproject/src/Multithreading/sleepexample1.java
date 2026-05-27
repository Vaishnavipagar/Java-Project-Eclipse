package Multithreading;

public class sleepexample1 extends Thread{
	public void run()
	{
		for(int i=1;i<=5;i++) {
			for(int k=4;k>=i;k--)
			{
				System.out.print(" ");
			}
			for(int j=1;j<=i;j++) {
				System.out.print("*");
			}
          	System.out.println();
			try {
				Thread.sleep(500);
			}catch(InterruptedException e) 
			{
				e.printStackTrace();
			}
		}
	}

	public static void main(String[] args) {
		sleepexample1 t1=new sleepexample1();
//		sleepexample1 t2=new sleepexample1();
//		sleepexample1 t3=new sleepexample1();
		
		t1.start();
//	    t2.start();
//		t3.start();
		
	}

}



