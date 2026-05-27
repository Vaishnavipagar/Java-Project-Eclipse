package Array;
// write a code to take an array as input and rotate it clockwise by k times

public class clockwiserotatearray {
	public static void main(String[] args) {
		
		//take these variable as input
		int arr[]= {11,22,33,44,55};
		int k=2;
		
		for(int i=0;i<k;i++) {
			int last=arr[arr.length-1];
			for(int j=arr.length-1;j>0;j--) {
				arr[j]=arr[j-1];
			}
			arr[0]=last;
		}

		//printing the rotated array
		System.out.println("Rotated array: ");
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]+" ");
		}
	}
}