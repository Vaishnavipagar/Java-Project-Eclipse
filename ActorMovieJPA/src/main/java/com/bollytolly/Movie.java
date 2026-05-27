package com.bollytolly;

import java.util.HashSet;
import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.Table;
@Entity
@Table(name="movie_info")
public class Movie {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	@Column(name="Movie_Name")
	private String name;
	@Column(name="Movie_Director")
	private String director;
	@Column(name="Movie_Rating")
	private double imdb;
	@ManyToMany(cascade={CascadeType.PERSIST})
	@JoinTable(
			name="movie_actor",
			joinColumns= {@JoinColumn(name="Movie_Id")},
			inverseJoinColumns= {@JoinColumn(name="Actor_Id")}
			
			)
	
	
	
	private Set<Actor> actors=new HashSet<Actor>();
	public Movie() {
		
	}
	public Movie(String name, String director, double imdb) {
		
		this.name = name;
		this.director = director;
		this.imdb = imdb;
	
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
	public String getDirector() {
		return director;
	}
	public void setDirector(String director) {
		this.director = director;
	}
	public double getImdb() {
		return imdb;
	}
	public void setImdb(double imdb) {
		this.imdb = imdb;
	}
	public Set<Actor> getActors() {
		return actors;
	}
	public void setActors(Set<Actor> actors) {
		this.actors = actors;
	}
	

}
