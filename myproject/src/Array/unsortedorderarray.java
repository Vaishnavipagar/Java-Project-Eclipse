package Array;
import java.util.Scanner;
public class unsortedorderarray {
	public static void main(String args[]) {
		Scanner sc =new Scanner(System.in);
		System.out.print("Enter a array element in unsorted order:");
		int arr[]=new int[10];
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		int largest=arr[0];
		int smallest=arr[0];
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>largest) {
				largest =arr[i];
			}
				
			if(arr[i]<smallest) {
			smallest =arr[i];
			}
	}
	
	System.out.println("largest number:" + largest);
	System.out.println("smallest number:"+ smallest);
}
	
}
		
