package com.accessableTwo;
import com.accessableOne.Bank;
public class HDFC extends Bank {

	public static void main(String[] args) {
		//Bank b=new Bank();//child chy refrence nii not parent
		HDFC b=new HDFC();
		System.out.println(b.admin);
		
		System.out.println(b.pass);
		b.display();
	}

}
