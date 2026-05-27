package Array;
import java.util.Scanner;

//binary searching
public class binarysearching {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Array element in sorted order");
		
		int arr[]=new int[10];
	
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.print("Enter the search number:");
		int s_num= sc.nextInt();
		
		int s=0;
		int l=arr.length-1;
		int mid=0;
		int temp=0;
		while(s<=l) {
			mid=(s+l)/2;
			if(arr[mid]<s_num)
			{
				s=mid+1;
			}
			else if(arr[mid]>s_num) {
				l=mid-1;
			}
			else {
				temp=1;
				break;
			}
		}
		if(temp==1) {
			System.out.println("Search number found in index:" +mid);
			
		}
		else
		{
			System.out.println("Search number not found");
		}
		}

}
