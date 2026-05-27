package com.RecursionExample;

public class Sooryvansham {
	static int repeat=1;
	public static void dialogue(String msg)
    {
		if(repeat<=10) {
		System.out.println("This movie is being " + "telecasted in sony set max "+repeat+" times");
		System.out.println("The best dialogue of " + "Sooryvansham is :"+msg);
		repeat++;
	dialogue(msg);//stackoverflow Error
				
	}
		System.out.println("END");
    }
	
	
	public static void main(String[] args)
	{
		dialogue("Kheer Khaoge?");
	}

}
