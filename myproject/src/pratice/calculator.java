package pratice;

public class calculator {
	public static void main(String[] args) {
	int a=25,b=35;
	System.out.println("choose 1 Addition ,2 Substraction ,3 Division ,4 Multiplication");
	int control=1;
	switch(control)
	{
	case 1:
		System.out.println("Addition="+(a+b));
	break;
	case 2:
	System.out.println("Substraction="+(a-b));
	break;
	case 3:
	System.out.println("Division="+(a/b));
	break;
	case 4:
	 System.out.println("Multiplication="+(a-b));
		break;
	
	default:
		System.out.println("Invalid choice");
}
	}
}

