package com.mapExample;

public class Flight1  {
	private int id;
	private String name;
	private String departure;
	private String arrival;
	private int fare;
	
	public Flight1()
	{
		
	}
	
	public Flight1(int id, String name, String departure, String arrival, int fare) {
		super();
		this.id = id;
		this.name = name;
		this.departure = departure;
		this.arrival = arrival;
		this.fare = fare;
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

	public String getDeparture() {
		return departure;
	}

	public void setDeparture(String departure) {
		this.departure = departure;
	}

	public String getArrival() {
		return arrival;
	}

	public void setArrival(String arrival) {
		this.arrival = arrival;
	}

	public int getFare() {
		return fare;
	}

	public void setFare(int fare) {
		this.fare = fare;
	}

	@Override
	public String toString() {
		return "Flight [id=" + id + ", name=" + name + ", departure=" + departure + ", arrival=" + arrival + ", fare="
				+ fare + "]";
	}
	

}
