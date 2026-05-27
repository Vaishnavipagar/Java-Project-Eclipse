package Array;
import java.util.Scanner;
//1 2 3--->3 2 1
//4 5 6--->6 5 4 
//7 8 9--->9 8 7
public class Mirrormatrix {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int arr[][]=new int[3][3];
		
		System.out.println("Enter element matrix:");
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				arr[i][j]=sc.nextInt();
			}
	}
		
				System.out.println("Original matrix:");
				for(int i=0;i<3;i++) {
					for(int j=0;j<3;j++) {
						System.out.print(arr[i][j]+" ");
					}
					System.out.println();
				}
				
				//Mirror matrix
				System.out.println("Mirror matrix:");
				for(int i=0;i<3;i++) {
					for(int j=2;j>=0;j--) {
						System.out.print(arr[i][j]+" ");
					}
					System.out.println();
				}		
		
	}

}
