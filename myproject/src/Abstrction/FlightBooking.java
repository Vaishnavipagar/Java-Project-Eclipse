package Abstrction;

public class FlightBooking implements Bookable{
	String passenger;
	public void bookTicket(String passenger) {
	this.passenger=passenger;
	 System.out.println("Flight ticked booked for "+passenger);
	}
	 public void getbookingDetails() {
	        System.out.println("Passenger: " + passenger + " (Flight)");
	    }
	}


