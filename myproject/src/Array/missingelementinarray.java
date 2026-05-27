package Array;

public class missingelementinarray {
	public static void main(String[] args) {
		int arr[]= {1,2,3,5,7,9};//1,2,3,5,6,7
		for(int i=0;i<arr.length-1;i++) {
			int a=arr[i];
			int next=arr[i+1];
			for(int j=a+1;j<next;j++) {
				System.out.print(j+" ");
			}
		}
	}
	

}


