package polymorphism;

public class Car extends Vehicle {
	public void display() {
		super.display();
		System.out.println("This is a car");
	}
public static void main(String[] args) {
	Car c=new Car();
	c.display();
	c.engineType();
}
}
