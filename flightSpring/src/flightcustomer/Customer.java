package flightcustomer;

public class Customer {
	
	  private int customerId;
	    private String customerName;
	    private String customerEmail;
	    private String flightNumber;
	    private String seatNumber;
		public Customer() {
			
		}
		public Customer(int customerId, String customerName, String customerEmail, String flightNumber,
				String seatNumber) {
		
			this.customerId = customerId;
			this.customerName = customerName;
			this.customerEmail = customerEmail;
			this.flightNumber = flightNumber;
			this.seatNumber = seatNumber;
		}
		public int getCustomerId() {
			return customerId;
		}
		public void setCustomerId(int customerId) {
			this.customerId = customerId;
		}
		public String getCustomerName() {
			return customerName;
		}
		public void setCustomerName(String customerName) {
			this.customerName = customerName;
		}
		public String getCustomerEmail() {
			return customerEmail;
		}
		public void setCustomerEmail(String customerEmail) {
			this.customerEmail = customerEmail;
		}
		public String getFlightNumber() {
			return flightNumber;
		}
		public void setFlightNumber(String flightNumber) {
			this.flightNumber = flightNumber;
		}
		public String getSeatNumber() {
			return seatNumber;
		}
		public void setSeatNumber(String seatNumber) {
			this.seatNumber = seatNumber;
		}
		@Override
		public String toString() {
			return "customer [customerId=" + customerId + ", customerName=" + customerName + ", customerEmail="
					+ customerEmail + ", flightNumber=" + flightNumber + ", seatNumber=" + seatNumber + "]";
		}
		
		
	    

}
