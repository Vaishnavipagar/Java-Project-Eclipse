package praticehibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class studentMain {

	public static void main(String[] args) {
		 Student stud1=new Student("Guru Pagar",6);
			Student stud2=new Student();
			stud2.setName("Vaishnavi");
			stud2.setAge(22);
			Configuration config=new Configuration().configure("hibernate.cfg.xml");
			
			SessionFactory sf=config.buildSessionFactory();
			Session ses=sf.openSession();
			
			ses.beginTransaction();
			
			ses.save(stud1);
			ses.save(stud2);
			
			ses.getTransaction().commit();
			
			ses.close();
			sf.close();
			System.out.println("Data inserted Successfully");
		}

	}

			

