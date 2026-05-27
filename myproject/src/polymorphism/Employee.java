package polymorphism;
//2. Create a base class Employee with a method calculateSalary(). 
//Override this method in Manager and Developer classes with different implementations.
public class Employee {
	public void calculateSalary() {
		System.out.println("calculating salary for an employee");
	}
	 public void calculateSalary(double baseSalary) {
	        System.out.println("Base salary: " + baseSalary);
	    }

}
