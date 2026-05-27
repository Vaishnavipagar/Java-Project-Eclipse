package com.beanResturant;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;


public class Mainclass {

	public static void main(String[] args) {
		ApplicationContext context =new  ClassPathXmlApplicationContext("applicationContext.xml");
		
		Resturant res1=(Resturant)context.getBean("rest1");
		System.out.println(res1);
		

		Resturant res2=(Resturant)context.getBean("rest2");
		System.out.println(res2);
		

		Resturant res3=(Resturant)context.getBean("rest3");
		System.out.println(res3);
		

		Resturant res4=(Resturant)context.getBean("rest4");
		System.out.println(res4);
		

		Resturant res5=(Resturant)context.getBean("rest5");
		System.out.println(res5);
		
	}

}
