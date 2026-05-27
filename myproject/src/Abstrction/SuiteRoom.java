package Abstrction;

public class SuiteRoom extends Room {
	double baseprice=5000.0;
	 public void bookRoom() {
	        System.out.println("Suite Room booked successfully");
	    }
	 public double getPricePerNight(int nights) {
		 double serviceCharge = 1000.0;
	        return (baseprice * nights) + serviceCharge;
	     
	 }

}
