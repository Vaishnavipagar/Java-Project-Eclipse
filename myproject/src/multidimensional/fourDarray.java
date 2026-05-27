package multidimensional;
import java.util.Scanner;
public class fourDarray {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int arr[][][][]= new int [3][3][3][3];
		System.out.println("Enter a element of array:");
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				for(int k=0;k<3;k++) {
					for(int a=0;a<3;a++) {
						arr[i][j][k][a]=sc.nextInt();
					}
				}
			}
	}
	    System.out.println("Elements are:");
	    for(int i=0;i<3;i++) {
	    	for(int j=0;j<3;j++) {
	    		for(int k=0;k<3;k++) {
	    			for(int a=0;a<3;a++) {
	    				System.out.print(arr[i][j][k][a]+" ");
	    				
	    			}
	    			System.out.println();
	    		}
	    	}
	    }

		}
	}

