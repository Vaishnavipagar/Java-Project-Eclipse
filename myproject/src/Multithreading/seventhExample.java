package Multithreading;

public class seventhExample extends Thread{
	public static void main(String[] args) throws InterruptedException
	{
		Runnable r1=new Runnable() {
			public void run()
					{
				for(int i=5;i>=1;i--)
				{
					for(int k=1;k<i;k++) {
						System.out.print(" ");	
						}				
				
					for( int j=5;j>=i;j--)
					{ 
						System.out.print("*");
						try {
							Thread.sleep(500);
						} catch (InterruptedException e) {
							
							e.printStackTrace();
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
					for(int i=1;i<=5;i++)
					{
						for(int k=2;k<=i;k++)
						{
							System.out.print(" ");
						}
					
						for( int j=5;j>=i;j--)
						{ 
							System.out.print("*");
							try {
								Thread.sleep(500);
							} catch (InterruptedException e) {
								
								e.printStackTrace();
							}
					}
				
		System.out.println();
					}
						}
			
				};
	 Thread t2=new Thread(r2);
	 t2.start();
	 t2.join();
						
				Runnable r3=new Runnable() {
					public void run()
					{
						for(int i=1;i<=5;i++) {
							for(int k=2;k<=i;k++)
							{
								System.out.print(" ");
							}
						
							for(int j=5;j>=i;j--) {
								System.out.print("*");
							try {
								Thread.sleep(500);
							}catch(InterruptedException e)
							{
								e.printStackTrace();
							}
							}
							System.out.println();
						}
					}
						};
					Thread t3=new Thread(r3);
					t3.start();
					t3.join();
					
					
					Runnable r4=new Runnable() {
						public void run()
						{
							for(int i=5;i>=1;i--)
							{
								for(int k=1;k<i;k++) {
									System.out.print(" ");
								}
								for(int j=5;j>=i;j--) {
									System.out.print("*");
									try {
										Thread.sleep(500);
									}catch(InterruptedException e)
									{
										e.printStackTrace();
									}
								}
								System.out.println();
							}
						}
					};
					Thread t4=new Thread(r4);
					t4.start();
					t4.join();
					}
					}		
					
					
						
		


       
