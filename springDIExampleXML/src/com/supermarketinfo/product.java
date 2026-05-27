package com.supermarketinfo;


//refrencing the bean
public class product {
	
	private int pid;
	private String pname;
	private String tagline;
	private int price;
	public product() {
	
	}
	public product(int pid, String pname, String tagline, int price) {
		
		this.pid = pid;
		this.pname = pname;
		this.tagline = tagline;
		this.price = price;
	}
	public int getPid() {
		return pid;
	}
	public void setPid(int pid) {
		this.pid = pid;
	}
	public String getPname() {
		return pname;
	}
	public void setPname(String pname) {
		this.pname = pname;
	}
	public String getTagline() {
		return tagline;
	}
	public void setTagline(String tagline) {
		this.tagline = tagline;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	@Override
	public String toString() {
		return "product [pid=" + pid + ", pname=" + pname + ", tagline=" + tagline + ", price=" + price + "]";
	}
	
	

}
