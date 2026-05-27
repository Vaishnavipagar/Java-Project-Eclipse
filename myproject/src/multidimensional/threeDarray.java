package multidimensional;

import java.util.Scanner;

public class threeDarray {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int arr[][][]=new int [3][3][3];
		
		//taking input in array
		System.out.println("Enter a element of array:");
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				for(int k=0;k<3;k++)
				{
					
				
				arr[i][j][k]=sc.nextInt();
			}
				
			}
		}
		
				System.out.println("Element are: ");
				for(int i=0;i<3;i++) {
					for(int j=0;j<3;j++) {
						for(int k=0;k<3;k++) {
						
					System.out.print(arr[i][j][k]+" ");
				}
					System.out.println();
				
				}
				}
			}
		
}
