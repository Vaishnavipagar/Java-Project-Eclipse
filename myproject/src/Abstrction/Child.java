package Abstrction;

public class Child implements parentA, parentB {//parentA
	public void display(String msg) {
		System.out.println(msg);
	}

	public static void main(String[] args)
	{
		parentA ch=new Child();
		ch.display("Hello i am called from reference of parent A");
		
		parentB chi=new Child();
		chi.display("Hello i am called from refrence of parent B");
	}
}
