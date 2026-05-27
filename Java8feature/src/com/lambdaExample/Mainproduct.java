package com.lambdaExample;

import java.util.ArrayList;
import java.util.Collections;

public class Mainproduct {

	public static void main(String[] args) {
		Product pro1=new Product(101,"Navratan tel","Thanda Thanda Cool Cool",1);
		Product pro2=new Product(202,"Melody","Melody itni Chocolatey kyu hai?",2);
		Product pro3=new Product(303,"Parker Pen","Timeless Elegance Perfomance",455);
		Product pro4=new Product(404,"Classmate Notebook","Likho Dil se",60);
		Product pro5=new Product(505,"Moti Soap","Utha Utha Diwali Aali Moti Sanan Chi Vel Jhali",80);
		
		ArrayList<Product> products= new ArrayList<Product>();
		products.add(pro1);
		products.add(pro2);
		products.add(pro3);
		products.add(pro4);
		products.add(pro5);
		
		Collections.sort(products,(p1,p2)->{
			return p1.getPrice() - p2.getPrice();//int value
//			if(p1.getPrice()>p2.getPrice())//compare method
//			{
//				return 1;
//				
//			}
//			else if(p1.getPrice()<p2.getPrice())
//			{
//				return -1;
//				
//			}
//			else {
//				return 0;
//			}
			
//			return p1.getName().compareTo(p2.getName()); String sati only
		});
		
		products.forEach((p)->System.out.println(p));
		
  }

}
