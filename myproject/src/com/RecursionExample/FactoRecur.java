package com.RecursionExample;

public class FactoRecur {
	static int  i=1;
	static int  fact=1;
	public static int  factorial(int num)
	{
		if(i<=num)
		{
			fact=fact*i;
			i++;
			factorial(num);
		}
		return fact;
	}

	public static void main(String[] args) {
	int fact=factorial(5);
	System.out.println(fact);
	}

}
