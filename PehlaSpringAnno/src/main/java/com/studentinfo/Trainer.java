package com.studentinfo;

public class Trainer {
	
	private int id;
	private String tname;
	private String tprofile;
	private int tsalary;
	
	public Trainer() {
	
	}
	public Trainer(int id, String tname, String tprofile, int tsalary) {
	
		this.id = id;
		this.tname = tname;
		this.tprofile = tprofile;
		this.tsalary = tsalary;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getTname() {
		return tname;
	}
	public void setTname(String tname) {
		this.tname = tname;
	}
	public String getTprofile() {
		return tprofile;
	}
	public void setTprofile(String tprofile) {
		this.tprofile = tprofile;
	}
	public int getTsalary() {
		return tsalary;
	}
	public void setTsalary(int tsalary) {
		this.tsalary = tsalary;
	}
	@Override
	public String toString() {
		return "Trainer [id=" + id + ", tname=" + tname + ", tprofile=" + tprofile + ", tsalary=" + tsalary + "]";
	}
	
	
	

}
