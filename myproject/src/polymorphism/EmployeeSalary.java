package polymorphism;

public class EmployeeSalary {
	public static void calculateSalary(double basic)
	{
		double total=basic;
		System.out.println("Total salary basic only:"+total);
		
	}
	public static void calculateSalary(double basic,double bonus)
	{
		 double total = basic + bonus;
	        System.out.println("Total Salary (Basic + Bonus): " + total);
	}
	   public static void calculateSalary(double basic, double bonus, double allowance) {
	        double total = basic + bonus + allowance;
	        System.out.println("Total Salary (Basic + Bonus + Allowance): " + total);
	    }
	   
	 public static void main(String[] args)
	 {
		 EmployeeSalary.calculateSalary(30000);  
		 EmployeeSalary.calculateSalary(30000, 5000);
		 EmployeeSalary.calculateSalary(30000, 5000, 2000);
	 }

}
