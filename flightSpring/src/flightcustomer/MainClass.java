package flightcustomer;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainClass {
	 public static void main(String[] args) {

	        ApplicationContext context =
	            new ClassPathXmlApplicationContext("applicationContext.xml");

	        Airport airport1 = (Airport) context.getBean("airport1");
	        airport1.display();

	        Airport airport2 = (Airport) context.getBean("airport2");
	        airport2.display();
	    }
	}

