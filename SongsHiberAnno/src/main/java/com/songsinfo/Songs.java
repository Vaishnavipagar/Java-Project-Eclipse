package com.songsinfo;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

//if your class is related to database it is also called as Entity class

@Entity
@Table(name="song_details")//It is not mandatory


public class Songs {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	@Column(name="Song_Name")
	private String name;
	@Column(name="Song_Singer")
	private String singer;  
	@Column(name="Movie_Album")
	private String movie;
	public Songs() {
		
	}
	public Songs(String name, String singer, String movie) {
	
		this.name = name;
		this.singer = singer;
		this.movie = movie;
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
	public String getSinger() {
		return singer;
	}
	public void setSinger(String singer) {
		this.singer = singer;
	}
	public String getMovie() {
		return movie;
	}
	public void setMovie(String movie) {
		this.movie = movie;
	}
	
}
