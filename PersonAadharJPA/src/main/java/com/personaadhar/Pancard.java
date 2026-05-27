package com.personaadhar;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name="pan_info")
public class Pancard {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int pid;
	@Column(name="PAN_Number")
	private long P_number;
	
	@OneToOne(mappedBy="pan")
	private Person person;

	public Pancard() {
		
	}
	

	public Pancard(long p_number) {
		
		 this.P_number = p_number;
	}

	public int getPid() {
		return pid;
	}

	public void setPid(int pid) {
		this.pid = pid;
	}

	public long getP_number() {
		return P_number;
	}

	public void setP_number(long p_number) {
		P_number = p_number;
	}

	public Person getPerson() {
		return person;
	}

	public void setPerson(Person person) {
		this.person = person;
	}
	
	
	
	

}
