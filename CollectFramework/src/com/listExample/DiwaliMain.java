package com.listExample;

import java.util.ArrayList;
import java.util.Collections;

public class DiwaliMain {

	public static void main(String[] args) {
		 DiwaliCracker dc1=new DiwaliCracker(1,"PhulJhari","Bada Agarbatti with Barood",180);
		 DiwaliCracker dc2=new DiwaliCracker(2,"Big Anar","clonical Shaped with Barood",100);
		 DiwaliCracker dc3=new DiwaliCracker(3,"Big Chakri","Circlular Strips with Barood",120);
		 DiwaliCracker dc4=new DiwaliCracker(4,"Shaktiman Bomb","That goes anywhere",350);
		 DiwaliCracker dc5=new DiwaliCracker(5,"Laari","cylindrical small bomb",800);
		 
		 ArrayList<DiwaliCracker> phataka=new ArrayList<DiwaliCracker>();
		 phataka.add(dc1);
		 phataka.add(dc2);
		 phataka.add(dc3);
		 phataka.add(dc4);
		 phataka.add(dc5); 
		   
		 
		 Collections.sort(phataka,new SortByName());
		 
		 
		 for(DiwaliCracker d: phataka)
		 {
			 System.out.println("X------------------------------X");
			 System.out.println(d.getName()+"------"+d.getDescrip());
			 System.out.println("Price: "+d.getPrice());
			 System.out.println("X-------------------------------X");
		 }
		 

	}

}
