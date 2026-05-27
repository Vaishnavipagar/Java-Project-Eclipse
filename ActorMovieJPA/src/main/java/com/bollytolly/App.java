package com.bollytolly;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class App 
{
    public static void main( String[] args )
    {
    	EntityManagerFactory emf=
       		   Persistence.createEntityManagerFactory("MOV_ACT_JPA");
          
       EntityManager em=emf.createEntityManager();
          
          em.getTransaction().begin();
          
          Actor act1=new Actor("Sanjay Dutt",66,"Jadoo Ki Jhappi");
          Actor act2=new Actor("Aamir Khan",60,"Virus ka Machine");
          Actor act3=new Actor("Shah Rukh Khan", 60, "Don ko pakadna mushkil hi nahi");
          Actor act4=new Actor("Sidharth Malhotra", 41, "Yeh Dil Maange More!");
          Actor act5=new Actor("Ranbir Kapoor", 41, "Behra Nahi Hoon main");
          Actor act6=new Actor("Tiger Shroff", 34, "Choti bachchi ho kya?");
          Actor act7=new Actor("Shraddha Kapoor", 38, "Woh stree hai kuch bhi kar shakti hai");
          Actor act8=new Actor("Alia Bhatt Kapoor",32,"Shiva...Shiva..Shiva");
          Actor act9=new Actor("Anuskha Sharma",37,"PK Hai Kya!");
          Actor act10=new Actor("Akshay Kumar",58,"25 din me paisa double");
          Actor act11=new Actor("Ajay Devgn",56,"Aata Majji Satakli");
          Actor act12=new Actor("Katrina Kaif Kushal",42,"Khamoshi bhi Ajeeb hai");
          Actor act13=new Actor("Deepika Padukone",40,"Kahase kharide aise bakwas dictionary");
          
          Movie mov1=new Movie("Bramhastra","Ayan Mukherjee",7.2);
          Movie mov2=new Movie("Sooryavanshi","Rohit Shetty",7.4);
          Movie mov3=new Movie("Pk","Raj Kumar Thirani",9.2);
          Movie mov4=new Movie("Baaghi","Sabir Khan",6.4);
          Movie mov5=new Movie("SOTY","Karan Johar",8.9);
          Movie mov6=new Movie("Singham Returns","Rohit Shetty",6.7);
          
          
          mov1.getActors().add(act3);
          mov1.getActors().add(act5);
          mov1.getActors().add(act8);
          mov1.getActors().add(act13);
          
          mov2.getActors().add(act10);
          mov2.getActors().add(act11);
          mov2.getActors().add(act12);
          
          mov3.getActors().add(act1);
          mov3.getActors().add(act2);
          mov3.getActors().add(act9);
          
          mov4.getActors().add(act4);
          mov4.getActors().add(act7);
          
          mov5.getActors().add(act6);
          mov5.getActors().add(act8);
          
          mov6.getActors().add(act4);
          mov6.getActors().add(act10);
          mov6.getActors().add(act11);
          mov6.getActors().add(act13);
         
          em.persist(mov1);
          em.persist(mov2);
          em.persist(mov3);
          em.persist(mov4);
          em.persist(mov5);
          em.persist(mov6);
          
          
         em.getTransaction().commit();

          em.close();
          emf.close();
    }
}
