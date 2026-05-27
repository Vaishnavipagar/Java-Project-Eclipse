package Array;

//write a code to find the duplicate elements in an given array
//input--{1,2,3,1,2,4,5}
//output--1,2

public class duplicateelements {
	public static void main(String[] args) {
		int arr[]= {1,2,3,1,2,4,5};
		
		System.out.print("Duplicate elements:");
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]==arr[j]) {
					System.out.print(arr[i]+" ");
				}
			}
		}
		
	}

}
