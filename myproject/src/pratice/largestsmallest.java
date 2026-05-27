package pratice;
import java.util.Scanner;
public class largestsmallest {
	
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        int arr[] = new int[10];
	        System.out.println("Enter 10 numbers:");
	        for (int i = 0; i < arr.length; i++) {
	            arr[i] = sc.nextInt();
	        }

	        int max = arr[0];
	        int min = arr[0];

	        for (int j = 1; j < arr.length; j++) {
	            if (arr[j] > max) {
	                max = arr[j];
	            }
	            if (arr[j] < min) {
	                min = arr[j];
	            }
	        }

	        System.out.println("Largest number: " + max);
	        System.out.println("Smallest number: " + min);

	       
	    }
	}
