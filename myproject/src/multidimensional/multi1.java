package multidimensional;
import java.util.Scanner;
public class multi1 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int arr[][]=new int [3][3];
		
		//taking input in array
		System.out.println("Enter a element of array:");
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				arr[i][j]=sc.nextInt();
			}
				
			
		}
		//printing the sorted array
				System.out.println("Element are: ");
				for(int i=0;i<3;i++) {
					for(int j=0;j<3;j++) {
						
					System.out.print(arr[i][j]+" ");
				}
					System.out.println();
				
				}
			}
		
	}
	

