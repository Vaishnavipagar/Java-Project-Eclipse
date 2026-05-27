package com.supermarketinfo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainClass {

	public static void main(String[] args) {
		ApplicationContext context=new ClassPathXmlApplicationContext("applicationContext.xml");
		
//		customer cus1=(customer)context.getBean("customer1");
//		cus1.display();
//		
//		customer cus2=(customer)context.getBean("customer2");
//		cus2.display();
		
		supermarket sup1=(supermarket)context.getBean("super1");
		sup1.display();
		
		supermarket sup2=(supermarket)context.getBean("super2");
		sup2.display();
		
		
		
		
		
		
	

	}

}
