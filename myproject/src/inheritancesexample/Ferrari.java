package inheritancesexample;

public class Ferrari extends CarDetails{
	String color="pale Green";
	public static void main(String[] args) {
		Ferrari f1=new Ferrari();
		f1.info();
		System.out.println("Chosen color:"+f1.color);
		f1.display();
	}

}
