package com.listExample;

public class DiwaliCracker {
	private int id;
	private String name;
    private String descrip;
	private int price;
	 public DiwaliCracker() {
		 
	 }
	public DiwaliCracker(int id, String name, String descrip, int price) {
		super();
		this.id = id;
		this.name = name;
		this.descrip = descrip;
		this.price = price;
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

public String getDescrip() {
		return descrip;
	}
public void setDescrip(String descrip) {
		this.descrip = descrip;
	}

public int getPrice() {
		return price;
	}

public void setPrice(int price) {
		this.price = price;
	}
	
}
