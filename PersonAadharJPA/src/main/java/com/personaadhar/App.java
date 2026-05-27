package com.personaadhar;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class App 
{
    public static void main( String[] args )
    {
    	EntityManagerFactory emf=
     		   Persistence.createEntityManagerFactory("PER_IDEN_JPA");
        
     EntityManager em=emf.createEntityManager();
        
        em.getTransaction().begin();
        
//        Aadhar add1=new Aadhar(597452523890l);
//        
//        Aadhar add2=new Aadhar(642179667248l);
//        
//        Aadhar add3=new Aadhar(233523968602l);
//        
//        
//        Pancard p1=new Pancard(1234566878l);
//        Pancard p2=new Pancard(4533556778l);
//        Pancard p3=new Pancard(6778333445l);
        
//        Person per1=new Person("Vedant","Satara",22,add3,p1);
//        
//        Person per2=new Person("Kanhaiya","Parbani",22,add1,p2);
//        
//        Person per3=new Person("Sahil","Kolhapur",22,add2,p3);
        
      
        
        
//        em.persist(add1);
//        em.persist(add2);
//        em.persist(add3);
        
//        em.persist(per1);
//        em.persist(per2);
//        em.persist(per3);
        
        Person p =em.find(Person.class ,1);
        System.out.println(p.getName());
        
        
        Aadhar add=p.getAadhar();
        System.out.println(add.getA_number());
        
        
        
        
      em.getTransaction().commit();
      
      
      em.close();
      emf.close();
        
        
        
        
        
        
   }
}
