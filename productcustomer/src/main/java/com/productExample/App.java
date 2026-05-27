package com.productExample;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class App 
{
    public static void main( String[] args )
    {
     	EntityManagerFactory emf=
        		   Persistence.createEntityManagerFactory("PRO_CUS_JPA");
           
        EntityManager em=emf.createEntityManager();
           
           em.getTransaction().begin();
           
           Product p1=new Product("Laptop",75000);
           Product p2=new Product("Moblie",35000);
           Product p3=new Product("Headphones",2500);
           Product p4=new Product("Keyboard",1500);
           Product p5=new Product("Hair straightener",45000);
           Product p6=new Product("Hand Bag",3000000);
           Product p7=new Product("Smart Watch",5000);
           Product p8=new Product("Camera",55000);
           
           Customer c1=new Customer("Vaishnavi","vaishnavi@gmail.com");
           Customer c2=new Customer("Shruti","Shruti@gmail.com");
           Customer c3=new Customer("Milind","Milind@gmail.com");
      
           
          c1.getProducts().add(p1);
          c1.getProducts().add(p3);
          
          c2.getProducts().add(p5);
          c2.getProducts().add(p6);
          c2.getProducts().add(p8);
          
          c3.getProducts().add(p2);
          c3.getProducts().add(p4);
          c3.getProducts().add(p7);
          
          em.persist(c1);
          em.persist(c2);
          em.persist(c3);
           
          em.getTransaction().commit();

            em.close();
            emf.close();
    
    }
}
