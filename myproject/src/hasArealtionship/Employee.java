package hasArealtionship;

public class Employee {
	int id;
	String name;
	String department;
	int salary;
	Address address;//has-a relationship
	
	public Employee(int id,String name,String department,int salary,Address address)
	{
		this.id=id;
		this.name=name;
		this.department=department;
		this.salary=salary;
		//address=new Address()//composition
		this.address=address;//aggregation
	}
	public void emp_details() {
		System.out.println("Employee information:");
		System.out.println("ID:"+id+" ,Name:"+name);
		System.out.println("Department:"+department+" , Salary:"+salary);
		address.display();
	}

}
