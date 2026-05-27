package com.ProductInfo;

public class Product {
	
	private int pid;
	private String pname;
	private String ptagline;
	private int pprice;
	public Product() {
		
	}
	
	
	public Product(int pid, String pname, String ptagline, int pprice) {
		
		this.pid = pid;
		this.pname = pname;
		this.ptagline = ptagline;
		this.pprice = pprice;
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


	public String getPtagline() {
		return ptagline;
	}


	public void setPtagline(String ptagline) {
		this.ptagline = ptagline;
	}


	public int getPprice() {
		return pprice;
	}


	public void setPprice(int pprice) {
		this.pprice = pprice;
	}

}