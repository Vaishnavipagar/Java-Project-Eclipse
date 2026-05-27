package com.doctorinfo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;


public class App 
{
    public static void main( String[] args )
    {
    	Doctors d1=new Doctors("Dr.Rahul Patil","Cardiologist","10 Years");
       Doctors d2=new Doctors("Dr.Sneha Deshmukh","Dermatologist","7 Years");
        Doctors d3=new Doctors("Dr.Salunke","Physician","8 Years");
        
        
        Configuration config=new Configuration().configure("Hibernate.cfg.xml");
        SessionFactory sf=config.buildSessionFactory();
        Session ses=sf.openSession();
        
        ses.beginTransaction();
        
        ses.save(d1);
        ses.save(d2);
        ses.save(d3);
     	
        ses.getTransaction().commit();
        
        ses.close();
        sf.close();
     	
    }
}
