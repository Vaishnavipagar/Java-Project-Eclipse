package com.lambdaExample;
//multithreading
public class MultiLambda {

	public static void main(String[] args) {
		Runnable r1=new Runnable() {
			public void run() {
				System.out.println("Main hun Chota Don!");
			}
			
		};
		Thread t1=new Thread(r1);
		t1.start();
		
		Runnable r2=()->System.out.println("Main hun Flying jaat!");
		Thread t2=new Thread(r2);
		t2.start();
		
		//short hand notation
		Thread t3=new Thread(()->System.out.println("Main hun Khalnayak!"));
		t3.start();
	}

}
