package String;
//write a code to take name (first name and last name )as in input and abbreviate it 
//input--vaishnavi pagar
//output--v. pagar
import java.util.Scanner;
public class abbreviate {
	public static  void main(String[] args) {
		Scanner sc = new Scanner(System.in);
	      System.out.print("Enter your full name:");
	      String name=sc.nextLine();
	      int i=name.indexOf(' ');
	      String l=name.substring(i+1);
	
	System.out.println(name.charAt(0)+"."+l);
}
}
	    
	      
	    

