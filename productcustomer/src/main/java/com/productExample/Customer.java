package com.productExample;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import java.util.HashSet;
import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;

@Entity
@Table(name="customer_info")
public class Customer {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	@Column(name="Customer_Name")
	private String name;
	@Column(name="Customer_Email")
	private String email;
	

	@ManyToMany(cascade = CascadeType.PERSIST)
    @JoinTable(
        name = "customer_product",
        joinColumns = {@JoinColumn(name="Customer_Id")},
        inverseJoinColumns = {@JoinColumn(name="Product_Id")}
    )
	
	private Set<Product> products=new HashSet<Product>();


	public Customer() {
	
	}


	public Customer(String name, String email) {
		
		this.name = name;
		this.email = email;
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public Set<Product> getProducts() {
		return products;
	}


	public void setProducts(Set<Product> products) {
		this.products = products;
	}
	
	
	

}
