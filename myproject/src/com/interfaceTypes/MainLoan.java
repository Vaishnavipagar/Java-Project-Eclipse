package com.interfaceTypes;

public class MainLoan {

	public static void main(String[] args) {
	LoanApplication loan=new LoanApplication("Vaishnavi");
	if(loan instanceof Verification)//instanceof it will be check object same class or not
	{
		System.out.println("Mr."+loan.applicant+" your application is approved");
	}
	else
	{
		System.out.println("Mr."+loan.applicant+" your application is rejected!");
	}

	}

}
