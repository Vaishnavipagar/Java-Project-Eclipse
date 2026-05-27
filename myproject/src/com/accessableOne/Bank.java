package com.accessableOne;

public class Bank {//class cannot have proteted,private in class --> class have only abstract
	//public and final it can not proteted and private
	 protected String admin="vaishnavi";
	public   String pass="vaishu@123";
	
   protected void display()
	{
		System.out.println(admin);
		System.out.println(pass);
	}
	
	
//	public static void main(String[] args) {
//		Bank b=new Bank();
//		System.out.println(b.admin);
//		b.display();
//		
//}

}
