package polymorphism;

public class Manager extends Employee {
	public void calculateSalary(double baseSalary)
	{
		double totalSalary = baseSalary + 5000;
		  System.out.println("Manager salary: " + totalSalary);
	}

}
