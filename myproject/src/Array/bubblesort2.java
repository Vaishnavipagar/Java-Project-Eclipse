package Array;

import java.util.Scanner;

public class bubblesort2 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of  Array element:");
		
		int n =sc.nextInt();
		int arr[]=new int[n];
		// taking array element as an input
				System.out.println("Enter array element: ");
				for(int i=0;i<n;i++) {
					arr[i]=sc.nextInt();
				}
				//Bubble sort logic
				int temp=0;
				for(int i=(n-2);i>=0;i--) {
					for(int j=0;j<=i;j++) {
						if(arr[j]>arr[j+1]) {
							temp=arr[j];
							arr[j]=arr[j+1];
							arr[j+1]=temp;
							
						}
					}
				}
				//printing the sorted array
				System.out.println("Sorted array: ");
				for(int i=0;i<n;i++) {
					System.out.println(arr[i]+" ");
				}
	}
}
