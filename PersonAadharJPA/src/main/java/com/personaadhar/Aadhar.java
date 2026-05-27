package com.personaadhar;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name="aadhar_info")
public class Aadhar {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int aid;
	@Column(name="Aadhar_Number")
	private long a_number;
	
	@OneToOne(mappedBy="aadhar")
	private Person person;

	public Aadhar() {
		
	}

	public Aadhar(long a_number) {
		
		this.a_number = a_number;
		
	}

	public int getAid() {
		return aid;
	}

	public void setAid(int aid) {
		this.aid = aid;
	}

	public long getA_number() {
		return a_number;
	}

	public void setA_number(long a_number) {
		this.a_number = a_number;
	}

	public Person getPerson() {
		return person;
	}

	public void setPerson(Person person) {
		this.person = person;
	}
	
	
	

}
