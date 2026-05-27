package Array;
import java.util.Scanner;

public class Arrayeven {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int arr[]=new int[10];
		System.out.println("Enter the array:");
		
		for(int i=0;i<10;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.print("Enter a even number:");
		for(int i=0;i<10;i++)
			if(arr[i]%2==0) {
				System.out.print(arr[i]+ " ");
			}
		
		
	}

}
