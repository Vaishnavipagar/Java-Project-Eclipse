package com.productExample;

import java.util.HashSet;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToMany;
import javax.persistence.Table;

@Entity
@Table(name="product_info")
public class Product {
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private int pid;
	    @Column(name="Product_Name")
	    private String name;
	    @Column(name="Product_Price")
	    private double price;
	    
	    @ManyToMany(mappedBy="products")
	    private Set<Customer> customers=new HashSet<Customer>();

		public Product() {
			
		}

		public Product(String name, double price) {
			
			this.name = name;
			this.price = price;
		}

		public int getPid() {
			return pid;
		}

		public void setPid(int pid) {
			this.pid = pid;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public double getPrice() {
			return price;
		}

		public void setPrice(double price) {
			this.price = price;
		}

		public Set<Customer> getCustomers() {
			return customers;
		}

		public void setCustomers(Set<Customer> customers) {
			this.customers = customers;
		}
		
		

	    
	    

}
