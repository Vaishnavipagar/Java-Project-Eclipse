package Multithreading;

public class DaemonExample extends Thread {
	public  void run() {
		if(Thread.currentThread().isDaemon())//it will check the daemon or not (isDeamon)
		{
//			try {
//				Thread.sleep(2000);
//			} catch (InterruptedException e) {
//				
//				e.printStackTrace();
//			}
			System.out.println("Daemon Thread");
			System.out.println(Thread.currentThread().getPriority());
			
		}
		else
		{
			System.out.println("User Thread");
		}
		
	}
	public static void main(String[] args) {
		DaemonExample t1=new DaemonExample();//User Thread
		DaemonExample t2=new DaemonExample();//User Thread
		DaemonExample t3=new DaemonExample();//User Thread
		
		t1.start();
		t2.start();
		t3.start();
		
		//Creating Daemon Thread
		DaemonExample d1=new DaemonExample();
		d1.setDaemon(true);//It is Daemon Thread we create a daemon thread(setDaemon)
		d1.start();
		
		
		
	}

}
