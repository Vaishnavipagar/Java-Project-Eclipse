package myproject;

public class AZdiamondpattern {
	public static void main(String[] args) {
		char ch='a';
		int n=5;
		//upper part of diamond
		for(int i=1;i<=n;i++) {
			//print space
			for(int s=1;s<=n-i;s++) {
				System.out.print(" ");
			}
			
			for(int j=1;j<=i;j++) {
				System.out.print(ch+" ");
				ch++;
				if(ch>'z')
					break;
				
			}
			System.out.println();
		}
		for(int i=n-1;i>=1;i--) {
			for(int s=1;s<=n-i;s++) {
				System.out.print(" ");
			}
			
			
			for(int j=1;j<=i;j++) {
				if(ch<='z') {
					System.out.print(ch+" ");
					ch++;
				}
			}
			System.out.println();
			
		}
	}

}
