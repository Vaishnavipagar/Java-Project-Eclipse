package pratice;
import java.util.Scanner;

public class evenoddarray {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int arr[]=new int[10];
		System.out.println("Enter a number:");
		
		for(int i=0;i<10;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.println("Number is even:");
		for(int i=0;i<10;i++) {
			if(arr[i]%2==0) {
				System.out.println(arr[i]+" ");
			}
			}
			System.out.println("Number is odd:");
			for(int i=0;i<10;i++) {
				if(arr[i]%2!=0) {
					System.out.println(arr[i]+" ");
				}
			}
		}
	}


