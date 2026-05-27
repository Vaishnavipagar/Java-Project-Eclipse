package Multithreading;

public class SixthExample extends Thread{
	public static void main(String[] args) throws InterruptedException {
		Runnable r1=new Runnable() {
		public void run()
				{
			for(int i=1;i<=5;i++)
			{
				for( int j=5;j>=i;j--)
				{ if(j==5 || j==i) {
					System.out.print("*");
					try {
						Thread.sleep(500);
					} catch (InterruptedException e) {
						
						e.printStackTrace();
					}
			}
				else
				{
					System.out.print(" ");
				}
				}
				System.out.println();
			}
				}
		};
		Thread t1=new Thread(r1);
		t1.start();
		t1.join();
		

		Runnable r2=new Runnable() {
			public void run()
					{
				for(int i=2;i<=5;i++)
				{
					for( int j=1;j<=i;j++)
						
					{
						if(j==1 || j==i) {
					
						System.out.print("*");
						try {
							Thread.sleep(500);
						} catch (InterruptedException e) {
							
							e.printStackTrace();
						}
				}
					
						else {
							System.out.print(" ");
						}
					}
					System.out.println();
				}
					}
			};
			Thread t2=new Thread(r2);
			t2.start();
			t2.join();
	}
}


