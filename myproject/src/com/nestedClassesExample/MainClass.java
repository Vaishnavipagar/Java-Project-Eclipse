package com.nestedClassesExample;

public class MainClass {

	public static void main(String[] args) {
		
	SuperHero super1=new SuperHero(){
			public void bestHero(String name)
			{
				System.out.println("Vaishnavi likes "+name);
				
			}
			
		};
		super1.bestHero("Iron Man");
		
	SuperHero super2=new SuperHero() {
		public void bestHero(String name)
		{
			System.out.println("Sonal likes "+name);
		}
	};
	super2.bestHero("Doctor Strange");
	
	SuperHero super3=new SuperHero() {
		public void bestHero(String name)
		{
			System.out.println("Aishuu likes "+name);
		}
	};
	super3.bestHero("Krish");
	
	
	SuperVillain villain1=new SuperVillain() {
		public void bestVillain(String name)
		{
			System.out.println("vaishu likes "+name);
		}
	};
	villain1.bestVillain("Mogambo");
	}

}
