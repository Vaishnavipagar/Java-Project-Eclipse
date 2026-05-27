package ExceptionHandling;

public class ThrowExample {

	public static void main(String[] args) {
		int age=12;
		//int age=22;
		try {
		if(age<18) {
			throw new ArithmeticException("Bacha hai abhi");
		}
		else
		{
			System.out.println("Driving licence issued!");
		}
		}
		catch(NullPointerException e)
		{
			e.printStackTrace();
		}
		finally {
			System.out.println("Ganpatii bappa morya");
		}
	}

}
