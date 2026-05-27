package com.carengines;

public class Car {
//	Petrolengine engine;
//	public Car()
//	{
//		
//		engine= new  Petrolengine();//tight coupling
//		
//	}
	
//	DieselEngine engine;
//	public Car()
//	{
//		engine=new DieselEngine();
//	}
//	
	
	Engine engine;
	public Car(Engine engine) {
		this.engine=engine;
	}
	
	
	public void display()
	{
		System.out.println("Car with");
		engine.start();
	}

}
