package multidimensional;
import java.util.Scanner;
public class Transposematrix {
	public static void main(String[] args) {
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
		//printing transpose matrix
		System.out.println("Transpose matrix:");
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				System.out.print(arr[j][i]+" ");
			}
				System.out.println();
			}
		}
	}


