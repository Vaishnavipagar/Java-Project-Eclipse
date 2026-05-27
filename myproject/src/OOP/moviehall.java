package OOP;
//create a class moviehall and have a method named booking(int totalticket,int requiredticket),
//pass these two to booking method from main method taking as an input and return total 
//number of tickets left in a hall if the requredticket in more than totalticket return -1
import java.util.Scanner;
public class moviehall {
	public int booking(int totalticket,int requiredticket)
	{if (requiredticket > totalticket) {
        return -1; 
    } else {
        return totalticket - requiredticket; 
    }
}
	public static void main(String[] args) {
		//Scanner sc=new Scanner(System.in);
		  //System.out.print("Enter total tickets available: ");
	       // int total = sc.nextInt();
	        
	        //System.out.print("Enter tickets required: ");
	       // int required = sc.nextInt();

	        //moviehall hall = new moviehall();
	        //int result = hall.booking(total, required);
		moviehall hall=new moviehall();
        int result=hall.booking(100,70);
	        if (result == -1) {
	            System.out.println("Not enough tickets available.");
	        } else {
	            System.out.println("Tickets left: " + result);
	        }
	    }
	}

		
	