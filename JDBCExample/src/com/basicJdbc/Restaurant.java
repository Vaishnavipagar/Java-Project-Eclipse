package com.basicJdbc;

public class Restaurant {
	
	private int id;
	private String name;
	private String address;
	private String bestfood;
	private double rating;
	public Restaurant(int id, String name, String address, String bestfood, double rating) {
		super();
		this.id = id;
		this.name = name;
		this.address = address;
		this.bestfood = bestfood;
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
	public String getBestfood() {
		return bestfood;
	}
	public void setBestfood(String bestfood) {
		this.bestfood = bestfood;
	}
	public double getRating() {
		return rating;
	}
	public void setRating(double rating) {
		this.rating = rating;
	}
	
	
	

}
