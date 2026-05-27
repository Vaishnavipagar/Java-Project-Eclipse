package polymorphism;

public class Mainemployee {
	public static void main(String[] args)
	{
		Employee e1=new Manager();
		Employee e2=new Develpoer();
		
		e1.calculateSalary(3000);
		e2.calculateSalary();
			
	}

}
