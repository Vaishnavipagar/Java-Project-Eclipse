package ExceptionHandling;

public class MainClass {
	public static void main(String[] args) throws paiseNahiHaiException
	{
		Atm atm=new Atm(1000);
		atm.withdraw(200);
	}

}
