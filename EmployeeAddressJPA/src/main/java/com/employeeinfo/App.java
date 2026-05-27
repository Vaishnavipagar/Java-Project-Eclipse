package com.employeeinfo;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class App 
{
    public static void main( String[] args )
    {
       EntityManagerFactory emf=
    		   Persistence.createEntityManagerFactory("EMP_ADD_JPA");
       
       
       EntityManager em=emf.createEntityManager();
       
       em.getTransaction().begin();
       Address add1=new Address("Chalis Gaon Road","Dhule",424001);
       
       Address add2=new Address("Lane No. 8,KN","Pune",411052);
       
       Address add3=new Address("Lane No.7,KN","Pune",411052);
       
       
       Employee emp1=new Employee("Vaishnavi",22,"HR",70000,add1);
       
       Employee emp2=new Employee("Samruddhi",21,"Finance",40000,add2);
       
       Employee emp3=new Employee("Aishwarya",23,"IT",35000,add3);
       
       em.persist(emp1);
       em.persist(emp2);
       em.persist(emp3);
       
       em.getTransaction().commit();
       
       em.close();
       emf.close();
       
       
    		   
    }

	
}
