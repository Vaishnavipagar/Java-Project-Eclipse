package com.institute;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class App 
{
    public static void main( String[] args )
   
    {
    	
     	EntityManagerFactory emf=
      		   Persistence.createEntityManagerFactory("STU_TRA_JPA");
         
      EntityManager em=emf.createEntityManager();
         
         em.getTransaction().begin();
         
         Trainer tr1=new Trainer("Sidharth","FSD With Cloud",8.5,1100);
         Trainer tr2=new Trainer("Zulfikar","Aptitude",5.6,11000);
         Trainer tr3=new Trainer("Swapnil","RDBMS",12.9,123456);
         
         Student stu1=new Student("Vaishnavi","Pune",22,tr1);
         Student stu2=new Student("Samruddhi","Kolapur",21,tr3);
         Student stu3=new Student("Tanmay","Pune",22,tr1);
         Student stu4=new Student("Aishwarya","Nashik",21,tr2);
         Student stu5=new Student("Bhagyashree","Nagpur",22,tr2);
         Student stu6=new Student("Aditi","Kohlapur",21,tr3);
         Student stu7=new Student("Apurva","Pusad",22,tr3);
         Student stu8=new Student("Harshada","Jalgaon",22,tr1);
         Student stu9=new Student("Abhay","Pune",23,tr2);
         Student stu10=new Student("Sahil","Satra",22,tr2);
        		 
        	em.persist(stu1);
         em.persist(stu2);
         em.persist(stu3);
         em.persist(stu4);
         em.persist(stu5);
         em.persist(stu6);
         em.persist(stu7);
         em.persist(stu8);
         em.persist(stu9);
         em.persist(stu10);
         
         
         
         em.getTransaction().commit();
         emf.close();
         em.close();
        
    }
}
