package Com.productInfo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class productMain {

	public static void main(String[] args) {
		
		Product pro1=new Product("Colgate Salt","Kya Aapke toothpase me namak hai?",50);
		Product pro2=new Product();
		pro2.setName("Kukure");
		pro2.setTagline("Tedha hai par mera hai");
		pro2.setPrice(20);
		
		Configuration config=new Configuration().configure("Hibernate.cfg.xml");
		
		SessionFactory sf=config.buildSessionFactory();
		Session ses=sf.openSession();
		
		ses.beginTransaction();
		
		ses.save(pro1);
		ses.save(pro2);
		
		ses.getTransaction().commit();
		
		ses.close();
		sf.close();
		
		
		

	}

}
