package Multithreading;

public class FirstThread extends Thread{
	
	public void run()
	{
		System.out.println(Thread.currentThread().getName());
		System.out.println("Don ko pakarna muskil he nhi namumkin hai!");
	}

	public static void main(String[] args) {
		FirstThread t1=new FirstThread();
		FirstThread t2=new FirstThread();
		FirstThread t3=new FirstThread();
		
		t1.start();
		t2.start();
		t3.start();
		//t1.start();//ek bhar gaya to gaya
		
//t1.run();//by default ek tari thread banto only main
//		t2.run();
//		t3.run();
		

	}

}
