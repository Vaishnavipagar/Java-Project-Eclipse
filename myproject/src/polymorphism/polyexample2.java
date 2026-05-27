package polymorphism;

public class polyexample2 {
	public static void main(int number)
	{
		System.out.println("says its number is: "+number);
	}
	public static void main(String txt)
	{
		System.out.println("says : "+txt);
	}
	
	public static void main(String[] args) {
		System.out.println("This is main method called by JVM");
		main(7777777);
		main("Good morning");
	}

}
