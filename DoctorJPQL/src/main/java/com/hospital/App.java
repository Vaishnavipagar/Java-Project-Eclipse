package com.hospital;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class App 
{
    public static void main( String[] args )
    {

     	EntityManagerFactory emf=
      		   Persistence.createEntityManagerFactory("DOCTOR_JPA");
         
      EntityManager em=emf.createEntityManager();
         
         em.getTransaction().begin();
         
         
//         Doctor doc1=new Doctor("Dr. Tarika","Forensic",5.7,"CID");
//         Doctor doc2=new Doctor("Dr. Hathi","General",18.3,"TMKOC");
//         Doctor doc3=new Doctor("Dr. Munna Bhai","General",2,"Munna Bhai MBBS");
//         Doctor doc4=new Doctor("Dr. Salunke","Forensic",29,"CID");
//         Doctor doc5=new Doctor("Dr. Strange","Neuro",4.9,"Marvel");
//         Doctor doc6=new Doctor("Dr. Gulati","General",6.3,"TGIKSS");
//         Doctor doc7=new Doctor("Dr. Do Little","VET",8.9,"England");
//         
//         em.persist(doc1);
//         em.persist(doc2);
//         em.persist(doc3);
//         em.persist(doc4);
//         em.persist(doc5);
//         em.persist(doc6);
//         em.persist(doc7);
         
         
         //This is first level cache
         Doctor d= em.find(Doctor.class, 3);
         System.out.println(d.getName());
         
         
         Doctor d1=em.find(Doctor.class, 3);
         System.out.println(d1.getName());
         
         
         
         
         
         
         em.getTransaction().commit();
         
         
         //Working with select query using JPQL
         
//        Query query= em.createQuery("select d from Doctor d");//this is same as select * from doctor_records.
////         Query query= em.createQuery("select d from Doctor d where d.spec='General'");
////         Query query= em.createQuery("select d from Doctor d where d.exp>5");
//        
//        List<Doctor> doctors=query.getResultList();
//        
//        for(Doctor doc:doctors)
//        {
//        	System.out.println("Doctor Info: ");
//        	System.out.println("ID: "+doc.getId());
//        	System.out.println("Name: "+doc.getName());
//        	System.out.println("Spec: "+doc.getSpec());
//        	System.out.println("Exp: "+doc.getExp());
//        	System.out.println("Address: "+doc.getAddress());
//        	System.out.println("----------------------------------");
//        	
//        }
         
          em.close();
         emf.close();
    }
}
