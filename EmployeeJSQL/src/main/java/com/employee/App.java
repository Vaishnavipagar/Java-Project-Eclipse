package com.employee;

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
       		   Persistence.createEntityManagerFactory("EMP_JPA");
          
       EntityManager em=emf.createEntityManager();
          
          em.getTransaction().begin();
          
          
          Employee emp1 = new Employee("Vaishnavi", "IT", 45000, "Pune");
          Employee emp2 = new Employee("Rohit", "HR", 35000, "Mumbai");
          Employee emp3 = new Employee("Amit", "Finance", 55000, "Delhi");
          Employee emp4 = new Employee("Sneha", "IT", 60000, "Bangalore");
          Employee emp5 = new Employee("Neha", "Admin", 30000, "Nagpur");
          
          em.persist(emp1);
          em.persist(emp2);
          em.persist(emp3);
          em.persist(emp4);
          em.persist(emp5);
          
          em.getTransaction().commit();
          
//          Query query=em.createQuery("select e from Employee e");
          Query query = em.createQuery("select e from Employee e where e.salary > 40000");
          
          List<Employee> employees=query.getResultList();
          
          for(Employee emp : employees) {
        	  System.out.println("ID: "+emp.getId());
        	  System.out.println("Name: "+emp.getName());
        	  System.out.println("Department: "+emp.getDepartment());
        	  System.out.println("Salary: "+emp.getSalary());
        	  System.out.println("Address: "+emp.getAddress());
        	  
        	  System.out.println("-------------------------------------");
          }
          
          em.close();
          emf.close();
          
          
          
    }
}
