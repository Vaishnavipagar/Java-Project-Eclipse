package com.studentinfo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainClass {

	public static void main(String[] args) {
		
		ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
		
		
		Student stu1=(Student)context.getBean("student1");
		stu1.display();
		
		Student stu2=(Student)context.getBean("student2");
		stu2.display();
		
		Student stu3=(Student)context.getBean("student3");
		stu3.display();
		
		Student stu4=(Student)context.getBean("student4");
		stu4.display();
		
		Student stu5=(Student)context.getBean("student5");
		stu5.display();
		
		Student stu6=(Student)context.getBean("student6");
		stu6.display();
		
		//qulifier and primary use nhi kel tr one bean karych fkt 
//		quelifier is periority
		
//		qualifier and primary and one bean is autowired
	
		
	}

}
