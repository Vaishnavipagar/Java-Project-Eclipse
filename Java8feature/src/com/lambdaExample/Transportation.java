package com.lambdaExample;

public class Transportation  {
//	public void booking()
//	{
//		System.out.println("Your Cab is Booked!");
//		}

	public static void main(String[] args) {
//		TravelMode tm=new Transportation();
//		tm.booking();
		
//		TravelMode tm=new TravelMode() {
//			public void booking()
//			{
//				System.out.println("Your Railway Ticket is confirmed!");
//			}
//		};
//		tm.booking();
		
		
		
		//lambda Expression
//		TravelMode tm=()->System.out.println("Your Flight is Booked!");
//		tm.booking();
//		TravelMode.billing();
		//public void booking
//		TravelMode tm2=()->{
//			System.out.println("Pune to Banglore train will arive in 5 min");
//        	System.out.println("Pune to Banglore Flight is scheduled for night");
//		};
//		tm2.booking();
		
        TravelMode tm2=(a,b)->{
        	System.out.println("Travelling from:"+a);
        	System.out.println("Travelling to:"+b);
        	return 5000;
        };
      int bill=tm2.booking("Pune","Banglore");
      System.out.println(bill);
      

	}

}
