package myproject;

public class numberpattern{
	public static void main(String[] args) {
		int n=5;
		for (int i = 1; i <= 5; i++) {
			for(int k=4;k>=i;k--) {
				System.out.print(" ");
			}
			for (int j=1;j<=i;j++) {
				System.out.print(i+"");
			}
			for(int j=2;j<=i;j++) {
				System.out.print(i+"");
			}
			System.out.println();
		}
		for(int i=4;i>=1;i--) {
			for(int k=n-i;k>0;k--) {
				System.out.print(" ");
			}
			for(int j=i;j>=1;j--) {
				System.out.print(i+"");
			}
			for(int j=i-1;j>=1;j--) {
				System.out.print(i+"");
			}
			System.out.println();
		}
	}
}

         