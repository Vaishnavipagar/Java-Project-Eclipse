package Abstrction;

public class TrainBooking implements Bookable{
	String passenger;
	public void bookTicket(String passenger) {
	this.passenger=passenger;
	 System.out.println("Train ticked booked for "+passenger);
	}
	public void getbookingDetails() {
        System.out.println("Passenger: " + passenger + " (Train)");
    }
	public static void main(String[] args)
	{
		Bookable flight=new FlightBooking();
		Bookable train=new TrainBooking();
		
		flight.bookTicket("vaishnavi");
		train.bookTicket("Guru");
		
		flight.getbookingDetails();
		train.getbookingDetails();
	}

}
