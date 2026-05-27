package pratice;
public class secondlargestnumber {
 public static void main(String[] args) {
	        int[] arr = {12, 35, 1, 10, 33, 1};
	        int largest = arr[0];
	        int secondLargest = arr[0];
	        for (int i = 1; i < arr.length; i++) {
	            if (arr[i] > largest) {
	                largest = arr[i];
	            }
	        }
	        for (int i = 0; i < arr.length; i++) {
	            if (arr[i] < largest && arr[i] > secondLargest) {
	                secondLargest = arr[i];
	            }
	        }

	        System.out.println("Second largest: " + secondLargest);
	    }
	}



