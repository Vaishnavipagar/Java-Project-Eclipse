package com.companyinfo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.companyinfo.config.AppConfig;
import com.companyinfo.dao.CompanyDao;

public class MainClass {

	public static void main(String[] args) {
		
		ApplicationContext context= new
				AnnotationConfigApplicationContext(AppConfig.class);
		
		CompanyDao cdao=context.getBean(CompanyDao.class);
		
		cdao.insertCompany("HCL", "Vijay Kumar","Noida");
		
		cdao.insertCompany("Eternal", "Albinder Dhindsa","Gurugram");
		
		cdao.insertCompany("OpenAI", "Sam Altman", "California");
		
		
		

	}

	

}
