package com.encapsulationExample;

public class mainclassEmployee {

	public static void main(String[] args) {
	Employee emp1=new Employee(101,"Vaishnavi",1100,"Kalwan Nashik");
	Employee emp2=new Employee(102,"Gargi",2200,"Nashik");
	Employee emp4=new Employee(103,"sonal",3300,"pune");
	Employee emp5=new Employee(104,"Aishu",2400,"Akola");
	
	Employee emp3= new Employee();
	emp3.setId(303);
	emp3.setName("Janhavi");
	emp3.setAge(2001);
	emp3.setAddress("pune");
	
	Employee emp6= new Employee();
	emp6.setId(304);
	emp6.setName("shruti");
	emp6.setAge(4000);
	emp6.setAddress("pune");
	
	Employee emp7= new Employee();
	emp7.setId(305);
	emp7.setName("Sagar");
	emp7.setAge(20003);
	emp7.setAddress("Mumbai");
	
	Employee emp8= new Employee();
	emp8.setId(306);
	emp8.setName("Guru");
	emp8.setAge(3000);
	emp8.setAddress("Kalwan");

	emp1.display();
	emp2.display();
	emp3.display();
	emp4.display();
	emp5.display();
	emp6.display();
	emp7.display();
	emp8.display();
	
	
	//emp1.setSalary(111);
	//emp1.display();
	
	}

}
