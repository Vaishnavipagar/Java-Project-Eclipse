package pratice2;
import java.util.Scanner;
public class product {
	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter number:");
		int num=sc.nextInt();
		int prod=1;
		while(num>0) {
			int rem=num%10;
			prod=prod*rem;
			num=num/10;
		}
		System.out.println("prod:"+prod);	
		}
}