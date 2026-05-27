package Abstrction;

public class StandardRoom extends Room {
	double basePrice = 1500.0;
	public void bookRoom() {
        System.out.println("Standard Room booked successfully");
    }
	public double getPricePerNight(int nights) {
		return basePrice * nights;
	}



public static void main(String[] args) {
    Room deluxe = new DeluxeRoom();
    deluxe.bookRoom();
    System.out.println("Deluxe Room Price(4 nights): " + deluxe.getPricePerNight(4));

    Room suite = new SuiteRoom();
    suite.bookRoom();
    System.out.println("Suite Room Price :" + suite.getPricePerNight(2));

    Room standard = new StandardRoom();
    standard.bookRoom();
    System.out.println("Standard Room Price: " + standard.getPricePerNight(5));
}
}
