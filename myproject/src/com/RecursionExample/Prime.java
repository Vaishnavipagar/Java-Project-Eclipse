package com.RecursionExample;
//Write a code to check if a number is prime or not using recursion
public class Prime {
	public static boolean Prime(int n,int i) {
		
		if(n<=2)
			return(n==2);
		if(n%i==0)
			return false;
		if(i*i>n)
			return true;
		
		return Prime(n,i+1);
		
		
	}
	public static void main(String[] args)
	{
		int num=29;
		if(Prime(num,2))
			System.out.println(num+" is prime");
		else
			System.out.println(num+"is not prime ");
	}

}
