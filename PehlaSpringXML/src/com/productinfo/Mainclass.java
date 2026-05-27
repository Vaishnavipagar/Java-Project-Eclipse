package com.productinfo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Mainclass {

	public static void main(String[] args) {
		
		ApplicationContext context =new  ClassPathXmlApplicationContext("applicationContext.xml");
		
		//setter Injection
		Product pro1=(Product)context.getBean("product1");
		System.out.println(pro1);
		
		
		Product pro2=(Product)context.getBean("product2");
		System.out.println(pro2);
		
		Product pro3=(Product)context.getBean("product3");
		System.out.println(pro3);
		
		Product pro4=(Product)context.getBean("product4");
		System.out.println(pro4);
		
		Product pro5=(Product)context.getBean("product5");
		System.out.println(pro5);
		
		Product pro6=(Product)context.getBean("product6");
		System.out.println(pro6);
		
		Product pro7=(Product)context.getBean("product7");
		System.out.println(pro7);
		
		Product pro8=(Product)context.getBean("product8");
		System.out.println(pro8);
		
		Product pro9=(Product)context.getBean("product9");
		System.out.println(pro9);
		
		Product pro10=(Product)context.getBean("product10");
		System.out.println(pro10);
		
		
		
		
		//constructor injection
		Product pro11=(Product)context.getBean("product11");
		System.out.println(pro11);
		
		
		
		
		

	}

}
