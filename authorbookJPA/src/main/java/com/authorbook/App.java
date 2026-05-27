package com.authorbook;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class App 
{
    public static void main( String[] args )
    {
    	

     	EntityManagerFactory emf=
      		   Persistence.createEntityManagerFactory("AUT_BK_JPA");
         
      EntityManager em=emf.createEntityManager();
         
         em.getTransaction().begin();
         
         Author au1 = new Author("Rowling", "UK");
         Author au2 = new Author("Chetan Bhagat", "India");
         Author au3 = new Author("R. K. Narayan", "India");

         Book b1 = new Book("Harry Potter 1", 499, au1);
         Book b2 = new Book("Harry Potter 2", 599, au1);
         Book b3 = new Book("2 States", 350, au2);
         Book b4 = new Book("Five Point Someone", 300, au2);
         Book b5 = new Book("Malgudi Days", 450, au3);
         Book b6 = new Book("The Guide", 400, au3);
         Book b7 = new Book("Swami and Friends", 380, au3);
         em.persist(b1);
         em.persist(b2);
         em.persist(b3);
         em.persist(b4);
         em.persist(b5);
         em.persist(b6);
         em.persist(b7);

         em.getTransaction().commit();

         em.close();
         emf.close();
    }
}
         
   
