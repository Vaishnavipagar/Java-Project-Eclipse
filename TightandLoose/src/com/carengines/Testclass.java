package com.carengines;

public class Testclass {

	public static void main(String[] args) {
		
//		Engine eng=new DieselEngine();
		Engine eng=new Electric();
		
		
		
		
		Car c=new Car(eng);
//		Car c=new Car() without interface
		
		c.display();

	}

}
