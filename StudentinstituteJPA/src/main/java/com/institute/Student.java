package com.institute;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;



@Entity
@Table(name="student_record")
public class Student {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	@Column(name="Student_Name")
	private String name;
	@Column(name="Student_Address")
	private String address;
	@Column(name="Student_Age")
	private int age;
	@ManyToOne(cascade={CascadeType.PERSIST})
	@JoinColumn(name="Trainer_Id")
	
	private Trainer trainer;
	
	
	public Student() {
		
	}


	public Student(String name, String address, int age, Trainer trainer) {
	
		this.name = name;
		this.address = address;
		this.age = age;
		this.trainer = trainer;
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


	public String getAddress() {
		return address;
	}


	public void setAddress(String address) {
		this.address = address;
	}


	public int getAge() {
		return age;
	}


	public void setAge(int age) {
		this.age = age;
	}


	public Trainer getTrainer() {
		return trainer;
	}


	public void setTrainer(Trainer trainer) {
		this.trainer = trainer;
	}
	
	
	

}
