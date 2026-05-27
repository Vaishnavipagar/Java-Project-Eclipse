package com.setExample;

import java.util.TreeSet;

public class fruitsMain {

	public static void main(String[] args) {
	Fruits fr1=new Fruits(1,"Hapus","Ratnagiri",550);
	Fruits fr2=new Fruits(2,"Apple","kashmiri",250);
	Fruits fr3=new Fruits(3,"Custard Apple","Beed",120);
	Fruits fr4=new Fruits(4,"Orange","Nagpur",150);
	Fruits fr5=new Fruits(5,"Dragon Fruit","Kutch",300);
	
	TreeSet<Fruits> fruits=new TreeSet<Fruits>();
	fruits.add(fr1);
	fruits.add(fr2);
	fruits.add(fr3);
	fruits.add(fr4);
	fruits.add(fr5);
	for (Fruits f : fruits ) {
       System.out.println(f.getName()+".........."+f.getPrice());
       System.out.println("Origin: "+f.getLocation());

	}

   }
}
