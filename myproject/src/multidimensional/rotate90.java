package multidimensional;
import java.util.Scanner;
public class rotate90 {
	public static void main(String[] args) {
		//1 2 3---->7 4 1
		//4 5 6---->8 5 2
		//7 8 9---->9 6 3
		
		Scanner sc=new Scanner(System.in);
		int arr[][]=new int[3][3];
		

		//taking input for matrix
		System.out.println("Enter element matrix:");
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				arr[i][j]=sc.nextInt();
			}
	}
		//printing original  matrix
		System.out.println("Original matrix:");
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		//Rotating by 90 degree
		System.out.println("Rotated matrix:");
		for(int i=0;i<3;i++) {
			for(int j=2;j>=0;j--) {
				System.out.print(arr[j][i]+" ");
			}
			System.out.println();
			
		
		}
		
		
	}
	}

