package multidimensional;
import java.util.Scanner;
//1 2 3
//4 5 6--->It is in 3 row and 1 columns
//7 8 9
public class searchingmatrix {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int arr[][]=new int[3][3];

		System.out.println("Enter Seraching matrix:");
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
				//taking search number
		System.out.println("Enter a  search number:");
		int n=sc.nextInt();
		
		int i=0,j=0;
		int temp=0;
		for( i=0;i<3;i++) {
			
		for( j=0;j<3;j++) {
			if(arr[i][j]==n) {
				temp=1;
				break;
			
			}
		}
		if(temp==1) {
			break;
		}
	 }
		if(temp==1) {
			System.out.println("Search number found in row="+(i+1)+" and columns="+(j+1));
		}
		else
		{
			System.out.println("Search number not found!");
		}
  }
}
