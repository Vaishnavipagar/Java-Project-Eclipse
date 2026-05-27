package com.Resturant;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;



public class App 
{
    public static void main( String[] args )
    {
    	 EntityManagerFactory emf=
         		Persistence.createEntityManagerFactory("RESTO_INFO_JPA");
         
         EntityManager em=emf.createEntityManager();
         
         em.getTransaction().begin();
//         Resturant r1 = new Resturant("Spice Hub", "Pune", "Paneer Tikka", 4.5);
//         Resturant r2 = new Resturant("Royal Treat", "Mumbai", "Butter Chicken", 4.8);
//         Resturant r3 = new Resturant("Food Fiesta", "Nagpur", "Biryani", 4.3);
//         Resturant r4 = new Resturant("Taste Town", "Nashik", "Veg Thali", 4.6);
//         Resturant r5 = new Resturant("Urban Grill", "Bangalore", "Grilled Fish", 4.7);
//         
//         em.persist(r1);
//         em.persist(r2);
//         em.persist(r3);
//         em.persist(r4);
//         em.persist(r5);
//         
//         Resturant r6= new Resturant("Green Leaf", "Kolhapur", "Misal Pav", 4.4);
//         Resturant r7 = new Resturant("Ocean Delight", "Goa", "Seafood Thali", 4.6);
//         
//         em.persist(r6);
//         em.persist(r7);
         
       //finding a record
//       Resturant r=em.find(Resturant.class,4);
//       System.out.println(r.getName());
         
//       Updating a record
//       Resturant cu=em.find(Resturant.class,3);
//       cu.setName("Delhi");
         
         //deleting a record
         Resturant cd=em.find(Resturant.class,5);
         em.remove(cd);
         
         
         em.getTransaction().commit();
         
         em.close();
         emf.close();
    }
}
