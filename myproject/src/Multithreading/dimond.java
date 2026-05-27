package Multithreading;

public class dimond extends Thread{
	public void run()
	{
		for(int i=1;i<=5;i++) {
			for(int k=4;k>=i;k--)
			{
				System.out.print(" ");
			}
		for(int j=1;j<=i;j++) {
				System.out.print("* ");
			
			try {
				Thread.sleep(500);
			}catch(InterruptedException e) 
			{
				e.printStackTrace();
			}
		}
		System.out.println(" ");
		}
	
	for(int i=2;i<=5;i++)
	{
		for(int k=1;k<i;k++)
		{
			System.out.print(" ");
		}
		for(int j=5;j>=i;j--) {
			System.out.print("* ");
		try {
				Thread.sleep(500);
			}catch(InterruptedException e)
			{
				e.printStackTrace();
			}
		}
	System.out.println(" ");
	}
}

	
public static void main(String[] args) {
	dimond t1=new dimond();
//	dimond t2=new dimond();
//	dimond t3=new dimond();
	t1.start();
//	t2.start();
//	t3.start();
	
 }
}

