package OOP;
//create a class named Employee with an instance method in it namely salary(double pay,double bonus)
//with 2 arguments pass these values and calculate the total pay of the employee
public class example2 {
	public void salary(double pay,double bonus)
	{
		double total=pay+bonus;
		System.out.println("Total salary of the employee:"+total);
		
	}
	public static void main(String[] args) {
		example2 emp=new example2();
		emp.salary(30000, 5000);
	}

}
