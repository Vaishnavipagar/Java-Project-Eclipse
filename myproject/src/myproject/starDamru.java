package myproject;

public class starDamru {
	public static void main(String[] args) {
		for(int i=1;i<=5;i++) {
			for(int k=1;k<i;k++) {
				System.out.print(" ");
			}
			//second loop
			for(int j=5;j>=i;j--) {
				System.out.print("*");
			}
			//third loop
			for(int j=5;j>=i;j--) {
				System.out.print("*");
			}
			System.out.println();
		}
		for(int i=1;i<=5;i++) {
			for(int k=4;k>=i;k--) {
				System.out.print(" ");
			}
			//second loop
			for(int j=1;j<=i;j++) {
				System.out.print("*");
			}
			//third loop
			for(int j=1;j<=i;j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}

}
