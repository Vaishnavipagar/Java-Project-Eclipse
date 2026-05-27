package Array;
import java.util.Scanner;


//linear searching 
public class searching {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Array element:");
		
		int arr[]=new int[10];
	
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.print("Enter the search number:");
		int searching=sc.nextInt();
		//searching technique
		int temp=0,i=0;
		
		for( i=0;i<arr.length;i++){
			if(arr[i]==searching) {
				temp=1;
				break;
}
		}
		if(temp==1) {
			System.out.println("Search number found in index="+i);
			
		}
		else
		{
			System.out.println("Search number not found");
		}
			
	}

}
