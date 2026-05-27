package com.methodReferExample;

import java.util.ArrayList;

//collection framework
public class collectMethod {
	public static void main(String[] args) {
		ArrayList<String> sports=new ArrayList<String>();
		sports.add("Cricket");
		sports.add("VolleyBall");
		sports.add("BadMinton");
		sports.add("FootBall");
		sports.add("Chess");
		sports.add("Carrom");
		sports.add("Ludo");
		sports.add("Snake and Ladder");
		
		//sports.forEach((s)->System.out.println(s));
	    sports.forEach(System.out::println);//Consumer Interface
	}

}
