package hasArealtionship;

public class MainClass {
	public static void main(String[] args) {
		Address add1=new Address("FC Road","pune","Maharashtra",411004);
		Address add2=new Address("M.G.Marg","Gangtok","Sikkim",737101);
		Address add3=new Address("kalwan khurd","kalwan","Maharashtra",423501);
		Address add4=new Address("M.G.road","Nashik","Maharashtra",422001);
	
		Employee emp1=new Employee(101,"Nitin","Operation",501,add1);
		Employee emp2=new Employee(201,"Sidharth","Training",101,add2);
		Employee emp3=new Employee(301,"vaishnavi","IT",10000,add3);
		Employee emp4=new Employee(401,"sagar","Marketing",500,add4);
		
		emp1.emp_details();
		emp2.emp_details();
		emp3.emp_details();
		emp4.emp_details();
	}

}


