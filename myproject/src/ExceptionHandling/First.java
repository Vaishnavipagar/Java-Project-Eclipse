package ExceptionHandling;

public class First {
	public static void main(String[] args) {
//		main(args);  //if we execute this stack over flow error will occour

		System.out.println("Welcome to Exceptional Handling!");
		System.out.println("Ganpatti Bappa Morya!");
		System.out.println("Lets meet on Saturday morning 5 am for lecture!");
		int a =20, b = 31;
		System.out.println("Shagun ka "+(a+b)+"de dijiyega, Bappa bahla karega ");
		System.out.println("Before exception");
		//int div = a/0;  //  if we run this line of code exception will occour 
		
		int div =0;
		try {
		     div = a/2;
		}
		catch(ArithmeticException e)
		{
			System.out.println(e.getMessage());
		}
		
		System.out.println(div);
		System.out.println("After Exception");
		System.out.println("Khatam Tata Byeee Byee");     
		System.out.println("End of the chapter");    
		System.out.println("We will continue in the next!"); 
		
	}
}



