package polymorphism;

public class child extends parent {
	String name="Betaji";
	int age =29;
	String address="pune";
	
	public child()
	{
		super();
		System.out.println("I AM CHILD CONSTRUCTOR");
	}
	
	
	public void display()
	{
		
		
//		System.out.println("I am Parent");
//		System.out.println(super.address);
//		System.out.println(super.age);
//		System.out.println(super.name);
		super.display();
		
		System.out.println("I am Child");
		System.out.println(address);
		System.out.println(age);
		System.out.println(name);
	
		
	}


	public static void main(String[] args) {
		child ch=new child();
		ch.display();
	

	}

}
