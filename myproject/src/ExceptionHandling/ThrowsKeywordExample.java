package ExceptionHandling;

public class ThrowsKeywordExample {
	public static void display(int num,String str)throws ArithmeticException,NullPointerException,NumberFormatException
	{
		int sum=num/1;
		System.out.println(sum);
		System.out.println(str.length());
		
	}
	public static void main(String[] args) {
		System.out.println("Before calling display");
		try{
			display(123,"hello");
		}
		catch(ArithmeticException | NullPointerException | NumberFormatException e) {
			e.printStackTrace();
		}
		System.out.println("After calling display");
   
	}

}
