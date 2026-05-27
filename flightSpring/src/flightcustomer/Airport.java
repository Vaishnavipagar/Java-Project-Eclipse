package flightcustomer;

import java.util.Map;

public class Airport {
	private int airportId;
    private String airportName;
    private String location;
    private Map<Flight, Customer> flightCustomerMap;

   
    public Airport() {

    }


	public Airport(int airportId, String airportName, String location, Map<Flight, Customer> flightCustomerMap) {

		this.airportId = airportId;
		this.airportName = airportName;
		this.location = location;
		this.flightCustomerMap = flightCustomerMap;
	}


	public int getAirportId() {
		return airportId;
	}


	public void setAirportId(int airportId) {
		this.airportId = airportId;
	}


	public String getAirportName() {
		return airportName;
	}


	public void setAirportName(String airportName) {
		this.airportName = airportName;
	}


	public String getLocation() {
		return location;
	}


	public void setLocation(String location) {
		this.location = location;
	}


	public Map<Flight, Customer> getFlightCustomerMap() {
		return flightCustomerMap;
	}


	public void setFlightCustomerMap(Map<Flight, Customer> flightCustomerMap) {
		this.flightCustomerMap = flightCustomerMap;
	}
	 public void display() {
	        System.out.println("Airport ID: " + airportId);
	        System.out.println("Airport Name: " + airportName);
	        System.out.println("Location: " + location);

	        for (Map.Entry<Flight, Customer> entry : flightCustomerMap.entrySet()) {
	            System.out.println("Flight Details: " + entry.getKey());
	            System.out.println("Customer Details: " + entry.getValue());
	            System.out.println("--------------------------------");
	        }
	
	 }

}
