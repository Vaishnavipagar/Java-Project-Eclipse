package ExceptionHandling;

public class ThrowExample2 {
	public static void display(int age) {
		if(age<18) {
			throw new ArithmeticException("Bacha hai abhi");
		}
		else
		{
			System.out.println("Driving licence issued!");
		}
		}
	public static void main(String[] args)
	{
		int age=12;
		try{
			display(age);
		}
		catch(NullPointerException e)
		{
			e.printStackTrace();
		}
		//finally {
		System.out.println("Ganpatti Bappa morya");
	}
	//}
}
