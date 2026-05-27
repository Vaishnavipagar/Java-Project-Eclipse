package ExceptionHandling;

public class Theatre {
	int seats;
	   public Theatre(int seats)
	   {
		   this.seats=seats;
	   }
	   public void check(int vacancy) throws SeatNotAvailable
	   {
		   if(vacancy>seats)
		   {
			   throw new SeatNotAvailable("HouseFull Hai!");
		   }
		   else
		   {
			   vacancy=seats-vacancy;
			   System.out.println("The remaning seats after booking is "+vacancy);
		 
			   
		   }
	   }

}
