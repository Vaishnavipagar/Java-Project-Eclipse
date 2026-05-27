package com.mapExample;

public class customer1 implements Comparable<customer1>{
	private int c_id;
	private String c_name;
	private int age;
	private String address;
	
	public customer1() {
		
		}

	public customer1(int c_id, String c_name, int age, String address) {
		super();
		this.c_id = c_id;
		this.c_name = c_name;
		this.age = age;
		this.address = address;
	}
	
	public int compareTo(customer1 c) {
		if (this.age > c.age) {
			return 1; 
		} else if (this.age < c.age) {
			return -1; 
		} else {
			return 0; 
		}
	}	
		
	public int getC_id() {
		return c_id;
	}

	public void setC_id(int c_id) {
		this.c_id = c_id;
	}

	public String getC_name() {
		return c_name;
	}

	public void setC_name(String c_name) {
		this.c_name = c_name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	
	public String toString() {
		return "customer [c_id=" + c_id + ", c_name=" + c_name + ", age=" + age + ", address=" + address + "]";
	}
	
}


