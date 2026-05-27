package com.setExample;

public class Flights {
	private int id;
	private String name;
	private String f_from;
	private String f_to;
	private int fare;
	
	public Flights() {
		
	}
	public Flights(int id,String name,String f_from,String f_to,int fare)
	{
		super();
		this.id=id;
		this.name=name;
		this.f_from=f_from;
		this .f_to=f_to;
		this.fare=fare;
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

	public String getF_from() {
		return f_from;
	}

	public void setF_from(String f_from) {
		this.f_from = f_from;
	}

	public String getF_to() {
		return f_to;
	}

	public void setF_to(String f_to) {
		this.f_to = f_to;
	}

	public int getFare() {
		return fare;
	}

	public void setFare(int fare) {
		this.fare = fare;
	}
	
	

}
