package com.empinfo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.empinfo.config.AppConfig;
import com.empinfo.dao.EmployeeDao;


public class MainClass {

	public static void main(String[] args) {
		ApplicationContext context= new
				AnnotationConfigApplicationContext(AppConfig.class);
		
		EmployeeDao cdao=context.getBean(EmployeeDao.class);
		
		cdao.insertEmployee("Vaishnavi", "Pagar","Full Stack Java",30000);
		
		

	}

}
