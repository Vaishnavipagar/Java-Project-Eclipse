package Array;

public class missingelement {
	public static void main(String[] args) {
		int arr[]= {1,2,3,4,6,8,9,11,12};//5,7,10
		for(int i=0;i<arr.length-1;i++) {
			if(arr[i+1]-arr[i]!=1) {
				System.out.print((arr[i]+1)+" ");
			}
		}
	}

}


