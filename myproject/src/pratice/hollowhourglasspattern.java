package pratice;

public class hollowhourglasspattern {
	public static void main(String[] args) {
	        int n = 5; 
	      for (int i = 0; i < n; i++) {
	           for (int j = 0; j < i; j++) {
	                System.out.print(" ");
	            }
          for (int j = 0; j < 2 * (n - i); j++) {
	                if (j == 0 || j == 2 * (n - i) - 1 || i == 0) {
	                    System.out.print("*");
	                } else {
	                    System.out.print(" ");
	                }
	            }

	            System.out.println();
	        }
           for (int i = n - 1; i >= 0; i--) {
	            for (int j = 0; j < i; j++) {
	                System.out.print(" ");
	            }

	            for (int j = 0; j < 2 * (n - i); j++) {
	                if (j == 0 || j == 2 * (n - i) - 1 || i == 0) {
	                    System.out.print("*");
	                } else {
	                    System.out.print(" ");
	                }
	            }

	            System.out.println();
	        }
	    }
	}



