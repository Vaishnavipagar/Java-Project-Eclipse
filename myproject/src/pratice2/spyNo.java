package pratice2;
import java.util.Scanner;
public class spyNo {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		int num=sc.nextInt();
		int sum=0;
		int prod=1;
				while(num>0) {
			int rem=num%10;
			sum=sum+rem;
			 prod=prod*rem;
			 num=num/10;
			
		}
     if(sum==prod) {
    	 System.out.println("spy No");
     }
     else {
    	 System.out.println("Not a spy NO");
     }
	}

}
