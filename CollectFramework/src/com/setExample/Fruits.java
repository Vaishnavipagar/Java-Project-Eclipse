package com.setExample;

public class Fruits implements Comparable<Fruits> {
	private int id;
	private String name;
	private String location;
	private int price;
	
	//constructor without fields
	public Fruits() {
		
	}
	//constructor using fields
    public Fruits(int id, String name, String location, int price) {
		super();
		this.id = id;
		this.name = name;
		this.location = location;
		this.price = price;
	}
    
    //using compareTo method of comparable interface
    public int compareTo(Fruits f){//by default int rahto 
//    	if(price>f.price) {//numerical sati
//    		return 1;
//    	}
//    	else if(price<f.price)
//    	{
//    		return -1;
//    	}
//    	else {
//    		return 0;
//    	}
    	
    	return name.compareTo(f.name);//String sati
    	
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
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	
    
	//object la sort nhi karu shakta mhu apn comparaable inteface use karto

}
