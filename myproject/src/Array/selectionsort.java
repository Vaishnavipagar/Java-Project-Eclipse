package Array;

import java.util.Scanner;
public class selectionsort {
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
        //sorting technique
		int temp=0;
		for(int i=0;i<n-1;i++) {
			for(int j=i+1;j<n;j++) {
				if(arr[i]>arr[j])
				{
					temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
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
