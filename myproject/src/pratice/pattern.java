package pratice;

public class pattern {

	    public static void main(String[] args) {
	        int n = 5;

	        // Top half
	        for (int i = n; i >= 1; i--) {
	            for (int k = 1; k <= n - i; k++) {
	                System.out.print(" ");
	            }
	            System.out.print(i);
	            if (i != n) {
	                for (int k = 1; k <= 2 * (i - 1) - 1; k++) {
	                    System.out.print(" ");
	                }
	                System.out.print(i);
	            }
	            System.out.println();
	        }

	        // Bottom half
	        for (int i = 2; i <= n; i++) {
	            for (int k = 1; k <= n - i; k++) {
	                System.out.print(" ");
	            }
	            System.out.print(i);
	            if (i != n) {
	                for (int k = 1; k <= 2 * (i - 1) - 1; k++) {
	                    System.out.print(" ");
	                }
	                System.out.print(i);
	            }
	            System.out.println();
	        }
	    }
	}


