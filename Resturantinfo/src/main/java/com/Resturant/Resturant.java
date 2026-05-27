package com.Resturant;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="resto_info")


public class Resturant {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	@Column(name="Resto_Name")
	private String name;
	@Column(name="Resto_Address")
	private String address;
	@Column(name="Resto_Chef")
	private String chef_Best;
	@Column(name="Resto_rating")
	private double rating;
	public Resturant() {
		
	}
	public Resturant(String name, String address, String chef_Best, double rating) {
		
		this.name = name;
		this.address = address;
		this.chef_Best = chef_Best;
		this.rating = rating;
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
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getChef_Best() {
		return chef_Best;
	}
	public void setChef_Best(String chef_Best) {
		chef_Best = chef_Best;
	}
	public double getRating() {
		return rating;
	}
	public void setRating(double rating) {
		this.rating = rating;
	}
	
	

}
