package polymorphism;
//Create a parent class Vehicle with a final method engineType(), and a method display()
//that is overridden by the child class Car.
//Use super.display() inside the redefined display() method.
public class Vehicle {
	public final void engineType()
	{
		System.out.println("Engine type:petrol and diesel");
		
	}
	public void display()
	{
		System.out.println("This is a vehicle");
	}

}
