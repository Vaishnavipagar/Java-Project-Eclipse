package com.bankinfo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;


public class MainBank {

	public static void main(String[] args) {
		ApplicationContext context =new  ClassPathXmlApplicationContext("applicationContext.xml");
		

		//constructor injection
		Bank b1=(Bank)context.getBean("bank1");
		System.out.println(b1);
		
		Bank b2=(Bank)context.getBean("bank2");
		System.out.println(b2);
		
		Bank b3=(Bank)context.getBean("bank3");
		System.out.println(b3);
		
		Bank b4=(Bank)context.getBean("bank4");
		System.out.println(b4);
		
		Bank b5=(Bank)context.getBean("bank5");
		System.out.println(b5);
		
		
		

	}

}
