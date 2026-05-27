package OOP;
//Car Showroom System
//Scenario: A car showroom sells different car models. Each car has details like 
//model name, brand, price, and mileage.
//Tasks:Create a Car class with:Parameterized constructor to initialize all fields.
//A method displayDetails() to print car information.
//A method calculateOnRoadPrice(double taxPercent) to calculate price after tax.

public class car {
	String modelname;
	String brand;
	double price;
	double mileage;
	
	public car(String modelname,String brand,double price,double mileage) {
		this.modelname=modelname;
		this.brand=brand;
		this.price=price;
		this.mileage=mileage;
	}
	public void display() {
	System.out.println("Car Details:");
	System.out.println("Model: " + modelname);
    System.out.println("Brand: " + brand);
    System.out.println("Price: ₹" + price);
    System.out.println("Mileage: " + mileage + " km/l");
}
	 public double calculateOnRoadPrice(double taxPercent) {
	        return price + (price * taxPercent / 100);
	
	}
	 public static void main(String[] args) {
	        car c1 = new car("Swift", "Maruti", 800000, 22.0);
	        car c2=new car("city","Honda",12000000,18.0);
	        car c3=new car("fortuner","Toyota",35000000,12.0);
	        car c4=new car("XUV700","Mahindra",2500000,15.0);
	        
	        c1.display();
	        c2.display();
	        c3.display();
	        c4.display();
	        
	        double onRoadPrice = c1.calculateOnRoadPrice(12); 
	        System.out.println("On-road Price: ₹" + onRoadPrice);
	    }
	}
	


