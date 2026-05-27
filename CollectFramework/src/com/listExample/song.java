package com.listExample;

public class song {
	private int id;
	private String name;
	private String singer;
	private String movie;
	public song()
	{
		
	}
	public song(int id,String name,String singer,String movie ) {
		this.id=id;
		this.name=name;
		this.singer=singer;
		this.movie=movie;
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
	public String toString() {
       return id + ". " + name + " - " + singer + " (" + movie + ")";
		//return id+"."+ name;
    }
	

}
