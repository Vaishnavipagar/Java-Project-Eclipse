package com.encapsulationExample;

public class MainClassstudent {
	public static void main(String[] args)
	{
		Student stu1=new Student();
		stu1.setId(101);
		stu1.setName("vaishnavi");
		stu1.setAge(22);
		stu1.setAddress("Kalwan Nashik");
		System.out.println(stu1.getName());
		System.out.println(stu1.getAddress());
		
		Student stu2=new Student();
		stu2.setId(202);
		stu2.setName("Gargi");
		stu2.setAge(19);
		stu2.setAddress("Nashik");
		System.out.println(stu2.getName());
		System.out.println(stu2.getAddress());
		
	}

}
