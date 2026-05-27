package inheritancesexample;

public class Owner  extends CarDetails{
	String name="Vaishnavi pagar";
	long number=8767433196L;
	public static void main(String[] args) {
		Owner own=new Owner();
		System.out.println("Owner Name:"+own.name);
		own.display();
		System.out.println("Contact Info:"+own.number);
		
	}
	

}
