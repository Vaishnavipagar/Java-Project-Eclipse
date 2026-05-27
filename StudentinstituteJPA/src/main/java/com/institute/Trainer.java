package com.institute;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import java.util.ArrayList;
@Entity
@Table(name="trainer_records")

public class Trainer {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	@Column(name="Trainer_Name")
	private String name;
	@Column(name="Trainer_Profile")
	private String profile;
	@Column(name="Trainer_Experience")
	private double experience;
	@Column(name="Trainer_Salary")
	private int salary;
	@OneToMany(mappedBy="trainer")
	
	
	private List<Student> students = new ArrayList<Student>();
	public Trainer() {
		
	}
	public Trainer(String name, String profile, double experience, int salary) {
		
		this.name = name;
		this.profile = profile;
		this.experience = experience;
		this.salary = salary;
		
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
	public String getProfile() {
		return profile;
	}
	public void setProfile(String profile) {
		this.profile = profile;
	}
	public double getExperience() {
		return experience;
	}
	public void setExperience(double experience) {
		this.experience = experience;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	public List<Student> getStudents() {
		return students;
	}
	public void setStudents(List<Student> students) {
		this.students = students;
	}
	

}
