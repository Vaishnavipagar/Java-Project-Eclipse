package Abstrction;

public class DeluxeRoom extends Room{
	double baseprice=3000.0;
	public void bookRoom() {
		System.out.println("Deluxe room booked successfully");
	}
	
	public double  getPricePerNight(int nights) {
		double price=baseprice*nights;
		if(nights>3) {
			price=price*0.9;
		}
		return price;
	}


}
