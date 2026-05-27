package ExceptionHandling;

public class pehla {

	public static void main(String[] args) {
		//main(args);
		System.out.println("Welcome to Exceptional Handling!");
		System.out.println("Ganpati Bappa Morya!");
		System.out.println("Lets meet on Saturdy morning 5 am for lecture!");
		int a=20,b=31;
		System.out.println("Shagun ka"+(a+b)+" de dijiyega,Bappa bhale karenge!");
		System.out.println("Before Exception");
		int div=0;
		try {
		 div=a/2;
		}
		catch(ArithmeticException e)
		{
	 System.out.println(e.getMessage());
	//e.getMessage
		}
		System.out.println(div);
		System.out.println("After Exception");
		System.out.println("Khatam Tata Bye Bye");
	}

}
