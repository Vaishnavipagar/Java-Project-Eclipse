package pratice;

import java.util.Scanner;

public class palindromeNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		int num=sc.nextInt();
		
		int sum=0;
		int copy=num;
		while(num>0) {
			int rem=num%10;
			 sum=(sum*10)+rem;
			 num=num/10;
		}
		if(copy==sum)
		{
			System.out.println("Palindrome Number");
		}else
		{
			System.out.println("Not a Palindrome Number");
		}

	}

}
