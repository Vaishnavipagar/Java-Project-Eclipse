package pratice;
import java.util.Scanner;
public class Discount {
	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
		 System.out.println("Enter a words:");
	        int n = sc.nextInt();
	        sc.nextLine(); 
	        String customer = sc.nextLine().toLowerCase();
	        int count = 0;
            System.out.println("Result:");
	        for (int i = 1; i < n ; i++) {
	            String item = sc.nextLine().toLowerCase();
	            if (item.contains(customer)) {
	                count++;
	            }
	        }

	        System.out.println("Result:"+count);
	    }
	}