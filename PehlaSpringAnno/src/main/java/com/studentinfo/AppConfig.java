package com.studentinfo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@ComponentScan(basePackages="com.studentinfo")
public class AppConfig {
	@Bean(name="trainer1")
	@Primary
	public Trainer trainerOne()
	{
		Trainer trainer1=new Trainer(121,"Sidharth","JAVA FSD",1100);
		return trainer1;
		
	}
	
	@Bean(name="trainer2")
	public Trainer trainerTwo()
	{
		Trainer trainer2=new Trainer(131,"Zulfikar","Aptitude",11000);
		return trainer2;
		
		
	}
		
	//this is constructor injection
	@Bean(name="student1")
	public Student studentOne()
	{
		 Student stu1=new Student(101,"Samruddhi",22,"Pune");
		 return stu1;
    }
	
	
	@Bean(name="student3")
	public Student studentThree()
	{
		 Student stu1=new Student(102,"Gargi",15,"Mumbai");
		 return stu1;
    }
	

	@Bean(name="student5")
	public Student studentFive()
	{
		 Student stu1=new Student(105,"Sagar",25,"Kalwan Nashik");
		 return stu1;
    }
	
	@Bean(name="student6")
	public Student studentSix()
	{
		 Student stu1=new Student(106,"Guru",10,"Nashik");
		 return stu1;
    }
	
	
	
	
	
	
//	//this is setter injection
	@Bean("student2")
	public Student studentTwo()
	
	{
		Student stu2=new Student();
		stu2.setId(202);
		stu2.setName("Aishwarya");
		stu2.setAge(21);
		stu2.setAddress("Nashik");
	
		
		return stu2;
	}
	
	
	@Bean("student4")
	public Student studentFour()
	{
		Student stu2=new Student();
		stu2.setId(203);
		stu2.setName("Vaishnavi");
		stu2.setAge(22);
		stu2.setAddress("Kalwan");
		
		
		return stu2;
	}


	}
