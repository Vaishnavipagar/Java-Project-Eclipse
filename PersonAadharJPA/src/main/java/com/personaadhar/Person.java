package com.personaadhar;

import javax.persistence.CascadeType;

//One To One Mapping



import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;


@Entity
@Table(name="person_info")
public class Person {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	@Column(name="Person_Name",nullable=false)
	private String name;
	@Column(name="Person_Address")
	private String address;
	@Column(name="Person_Age")
	private int age;
	
	@OneToOne(cascade= {CascadeType.PERSIST},fetch=FetchType.LAZY)//EAGAR AND LAZY
	@JoinColumn(name="Aadhar_Id")
//	@MapsId
	private Aadhar aadhar;
	
	@OneToOne(cascade= CascadeType.PERSIST)
	@JoinColumn(name="Pan_ID")
	private Pancard pan;

	public Person() {
		
	}

	public Person(String name, String address, int age, Aadhar aadhar,Pancard pan) {
		
		this.name = name;
		this.address = address;
		this.age = age;
		this.aadhar = aadhar;
		this.pan=pan;
		
	}

	public Pancard getpan() {
		return pan;
	}

	public void setPancard(Pancard pan) {
		this.pan = pan;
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

	public Aadhar getAadhar() {
		return aadhar;
	}

	public void setAadhar(Aadhar aadhar) {
		this.aadhar = aadhar;
	}
	
	
	
	

}
