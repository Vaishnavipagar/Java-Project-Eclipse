package myproject;

public class pattern3 {
	public static void main(String[] args) {
		for(int i=1;i<=5;i++) {
			for(int k=4;k>=i;k--) {
				System.out.print(" ");
			}
			int a=i;
			for(int j=1;j<=i;j++) {
				System.out.print(a);
				a--;
			}
			for(int j=2;j<=i;j++) {
				System.out.print(j);
			
			}
			System.out.println();
		}
		
		for(int i=4;i>=1;i--) {
			for(int k=5;k>i;k--) {
				System.out.print(" ");
			}
			int a=i;
			for(int j=1;j<=i;j++) {
				System.out.print(a);
				a--;
				
			}
			for(int j=2;j<=i;j++) {
				System.out.print(j);
			}
			System.out.println();
		}
		
	}

}
