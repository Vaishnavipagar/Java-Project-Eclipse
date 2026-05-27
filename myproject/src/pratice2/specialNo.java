package pratice2;
import java.util.Scanner;
public class specialNo {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		int num=sc.nextInt();
		int copy=num;
		int sum=0;
		while(num>0) {
			int rem=num%10;
			int fact=1;
			for(int i=1;i<=rem;i++) {
				fact=fact*i;
			}
			sum=sum+fact;
			num=num/10;
		}
		if(sum==copy) {
			System.out.println("Special number");
			
		}
		else {
			System.out.println("Not  special number");
		}
	}

}
