package com.carshowroom;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class App 
{
    public static void main( String[] args )
    {
        EntityManagerFactory emf=
        		Persistence.createEntityManagerFactory("CAR_INFO_JPA");
        
        EntityManager em=emf.createEntityManager();
        
        em.getTransaction().begin();
        
//        Car c1=new Car("Nano","Pink","Tata",100000);
//        Car c2=new Car("Xuv 700","White","Mahindra",2500000);
//        Car c3=new Car("Safari","Red","Tata",2000000);
//        Car c4=new Car("Scorpio-N","Blue","Mahindra",2300000);
//        Car c5=new Car("Creta","Green","Hyundai",1600000);
//        Car c6=new Car("Santro","Grey","Hyundai",500000);
//        Car c7=new Car("Omni","Red","Maruti Suzuki",200000);
        
//        em.persist(c1);
//        em.persist(c2);
//        em.persist(c3);
//        em.persist(c4);
//        em.persist(c5);
//        em.persist(c6);
//        em.persist(c7);
        
        //finding a record
//        Car c=em.find(Car.class,4);
//        System.out.println(c.getName());
        
        
        //Updating a record
//        Car cu=em.find(Car.class,3);
//        cu.setColour("Black");
        
        
        
        //deleting a record
        Car cd=em.find(Car.class,5);
        em.remove(cd);
        
        
        
        
        
       em.getTransaction().commit();
        
        em.close();
        emf.close();
        
        
    }
}
