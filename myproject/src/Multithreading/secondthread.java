package Multithreading;

public class secondthread implements Runnable {
public void run() {
	System.out.println(Thread.currentThread().getName());
}
public static void main(String[] args) {
	Runnable r1=new secondthread();
	Thread t1=new Thread(r1,"vaishnavi");
	Thread t2=new Thread(r1,"Aishu");
	Thread t3=new Thread(r1,"sonal");
	
	t1.start();
	t2.start();
	t3.start();
	
//	Runnable r2=new secondthread();
//	Thread t2=new Thread(r2);
//	t2.start();
	
//	Runnable r3=new secondthread();
//	Thread t3=new Thread(r3);
//	t3.start();
	
	
	
	
	
	
}
}
