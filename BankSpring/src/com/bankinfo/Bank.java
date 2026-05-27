package com.bankinfo;

public class Bank {
	private int id;
	private String name;
	private String Branch;
	private int ifsc;
	public Bank() {
	}
	public Bank(int id, String name, String branch, int ifsc) {
		
		this.id = id;
		this.name = name;
		Branch = branch;
		this.ifsc = ifsc;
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
	public String getBranch() {
		return Branch;
	}
	public void setBranch(String branch) {
		Branch = branch;
	}
	public int getIfsc() {
		return ifsc;
	}
	public void setIfsc(int ifsc) {
		this.ifsc = ifsc;
	}
	@Override
	public String toString() {
		return "Bank [id=" + id + ", name=" + name + ", Branch=" + Branch + ", ifsc=" + ifsc + "]";
	}
	
	
	

	
	
}
