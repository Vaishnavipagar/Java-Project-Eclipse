package com.packageExample.tisra;
import com.packageExample.pehla.FirstClass;

public class ThirdClass {
	public static void main(String[] args) {
		System.out.println("Third class ticket");
		FirstClass.display();
	}

}
//firstclass ka method static he so we directly call it without creating object of class
//also we import firstclass in thirdclass

