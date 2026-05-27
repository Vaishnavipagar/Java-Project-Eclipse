package pratice;
import java.util.Scanner;

//An Armstrong number is a number that is equal to the sum of its own digits raised to 
//the power of the number of digits.
public class ArmstrongNo {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		int num=sc.nextInt();
		
		int sum=0;
		int copy=num;
		while(num>0) {
			int rem=num%10;
			 //sum=sum+(rem*rem*rem*rem);-->9474
			sum=sum+(rem*rem*rem);
			 num=num/10;
		}
		if(copy==sum)
		{
			System.out.println("Armstrong Number");
		}
		else
		{
			System.out.println("Not a Armstrong Number");
		}
				
	}

}












