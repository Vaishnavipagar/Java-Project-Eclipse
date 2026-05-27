package com.serialExample;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class inputbuffer {


	public static void main(String[] args) throws IOException {
		
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		
		String name;
		System.out.println("Enter your Name: ");
		name=br.readLine();
		
		
		int age;
		System.out.println("Enter your age: ");
		age=Integer.parseInt(br.readLine());
		
		System.out.println(name+"  "+age);
		
		
		
	}

}
