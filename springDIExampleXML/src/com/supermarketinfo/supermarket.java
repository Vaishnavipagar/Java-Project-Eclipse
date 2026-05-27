package com.supermarketinfo;

import java.util.Map;

public class supermarket {
	private int sid;
	private String sname;
	private String saddress;
	private Map<product,customer> supermap;
	public supermarket() {
		
	}
	public supermarket(int sid, String sname, String saddress, Map<product, customer> supermap) {
	
		this.sid = sid;
		this.sname = sname;
		this.saddress = saddress;
		this.supermap = supermap;
	}
	public int getSid() {
		return sid;
	}
	public void setSid(int sid) {
		this.sid = sid;
	}
	public String getSname() {
		return sname;
	}
	public void setSname(String sname) {
		this.sname = sname;
	}
	public String getSaddress() {
		return saddress;
	}
	public void setSaddress(String saddress) {
		this.saddress = saddress;
	}
	public Map<product, customer> getSupermap() {
		return supermap;
	}
	public void setSupermap(Map<product, customer> supermap) {
		this.supermap = supermap;
	}
	
	public void display()
	{
		System.out.println("Super Market info: ");
		System.out.println("ID: "+sid);
		System.out.println("Name: "+sname+" , Address: "+saddress);
		
		for (Map.Entry<product, customer> pc : supermap.entrySet()) {
		    product p = pc.getKey();
		    customer c = pc.getValue();

		    System.out.println(c);
		    System.out.println(p);
		}

		
	}
	

}
