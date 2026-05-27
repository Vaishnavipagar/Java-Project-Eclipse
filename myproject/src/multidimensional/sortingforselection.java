package multidimensional;

import java.util.Scanner;

// sort the matrix using selection sort

public class sortingforselection {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int arr[][]=new int[3][3];
		
		//taking input in  matrix
		System.out.println("Enter the  element for matrix:");
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				arr[i][j]=sc.nextInt();
				}
	}
		//printing the unsorted matrix
		System.out.println("Original matrix");
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		//converting matrix to 1D array
		int one[]=new int [9];
		int index=0;
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				one[index]=arr[i][j];
				index++;
			}
		}
		//sorting 1D array
		int temp=0;
		for(int i=0;i<9;i++) {
			for(int j=i+1;j<9;j++) {
				if(one[i]>one[j])
				{
					temp=one[i];
					one[i]=one[j];
					one[j]=temp;
				}
			}
		}
		//coverting !D array sorted array back to matrix
		index=0;
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				arr[i][j]=one[index];
				index++;
			}
		
	}
		//printing matrix in sorted format
		System.out.println("Sorted matrix:");
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		
}
}

