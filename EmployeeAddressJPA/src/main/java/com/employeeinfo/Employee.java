package com.employeeinfo;



import javax.persistence.Column;
import javax.persistence.Embedded;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name="emp_records")
public class Employee {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	@Column(name="Name",nullable=false)
	private String name;
	@Column(name="Age")
	private int age;
	@Column(name="Department")
	private String department;
//	@Column(name="Salary")
	@Transient
	private int salary;
	
	@Embedded
	private Address address;
	//@ElementCollection
	//private list<Address>addresses  //multiple asl ka tewa

	public Employee() {
		
	}
	public Employee(String name, int age, String department, int salary, Address address) {
	
		this.name = name;
		this.age = age;
		this.department = department;
		this.salary = salary;
		this.address = address;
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
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	public Address getAddress() {
		return address;
	}
	public void setAddress(Address address) {
		this.address = address;
	}
	
	
}
