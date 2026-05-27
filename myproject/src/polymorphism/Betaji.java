package polymorphism;

public class Betaji extends pitaji {
	String name="Putra";
	//int age =29;
	final int age=29;
	public void synonym()
	{
	//	age=60;
		System.out.println(age);
	}
	public static void main(String[] args) {
		Betaji bt=new Betaji();
		bt.synonym();
		
	}

}
