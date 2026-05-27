package com.beanResturant;

public class Resturant {
	private int id;
	private String name;
	private String address;
	private String best;
	private double rating;
	public Resturant() {
		
	}
	public Resturant(int id, String name, String address, String best, double rating) {
		
		this.id = id;
		this.name = name;
		this.address = address;
		this.best = best;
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
	public String getBest() {
		return best;
	}
	public void setBest(String best) {
		this.best = best;
	}
	public double getRating() {
		return rating;
	}
	public void setRating(double rating) {
		this.rating = rating;
	}
	@Override
	public String toString() {
		return "Resturant [id=" + id + ", name=" + name + ", address=" + address + ", best=" + best + ", rating="
				+ rating + "]";
	}
	
	
	

}
