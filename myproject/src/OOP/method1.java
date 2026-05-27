package OOP;

public class method1 {
	public void display(int age)//parameter
	{
		if(age>=18) {
			System.out.println("can drive 4 wheeler");
		}
		else {
			System.out.println("cannot drive 4 wheeler");
		}
		
	}
	public static void main(String[] args) {
		System.out.println("Time to create object!");
		method1 pm =new method1();
		
		pm.display(14);//arguments
		System.out.println("End of main method");
	
	}

}
