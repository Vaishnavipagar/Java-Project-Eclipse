package com.bollytolly;

import java.util.HashSet;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToMany;
import javax.persistence.Table;
@Entity
@Table(name="actor_info")
public class Actor {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int aid;
	@Column(name="Actor_Name")
	private String name;
	@Column(name="Actor_Age")
	private int age;
	@Column(name="Actor_Dialouge")
	private String dialouge;
	
	@ManyToMany(mappedBy="actors")
	
	private Set<Movie> movies=new HashSet<Movie>();

	public Actor() {
		
	}

	public Actor(String name, int age, String dialouge) {
		
		this.name = name;
		this.age = age;
		this.dialouge = dialouge;
	}

	public int getAid() {
		return aid;
	}

	public void setAid(int aid) {
		this.aid = aid;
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

	public String getDialouge() {
		return dialouge;
	}

	public void setDialouge(String dialouge) {
		this.dialouge = dialouge;
	}

	public Set<Movie> getMovies() {
		return movies;
	}

	public void setMovies(Set<Movie> movies) {
		this.movies = movies;
	}
	

}
