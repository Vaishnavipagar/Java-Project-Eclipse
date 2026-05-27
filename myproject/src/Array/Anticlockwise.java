package Array;

public class Anticlockwise {
public static void main(String[] args) {
		
		//take these variable as input
		int arr[]= {11,22,33,44,55,66,77,88,99};
		int k=3;
		
		for(int i=0;i<k;i++) {
			int first=arr[0];
			
			for(int j=0;j<arr.length-1;j++) {
				arr[j]=arr[j+1];
			}
			arr[arr.length-1]=first;
		}

		//printing the rotated array
		System.out.println("Rotated array: ");
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]+" ");
		}
	}
}


