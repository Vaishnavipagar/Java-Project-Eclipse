package com.fileHandlingbasic;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.FileReader;

public class pehlaKaam {

	public static void main(String[] args) throws IOException {
		
		File file=new File("C:\\Users\\vaish\\OneDrive\\Desktop\\CCSP11\\Aakhri.txt");
		
		//creating a file
		
//		if(file.createNewFile())
//		{
//			System.out.println("File Created Sucessfully");
//		}
//		else
//		{
//			System.out.println("File already exists");
//		}
//		
		
		
		// Writing in a file 
		
//		FileWriter likho=new FileWriter(file);
//		likho.write("Finally the end to core is near , one more day to go " 
//		+ "ab padhai suru kar do next week ko mock hai! "
//		+ "aur ye baat confirm hai.");
//		
//		likho.close();
		
		
		//reading a file
		
//		FileReader padho=new FileReader(file);//char by char check
//		
//		int ch;
//		while((ch=padho.read())!=-1)//unicode value check karto ,-1 is end of file
//		{
//			System.out.print((char)ch);
//		}
//	   padho.close();
		
		
		//BufferedReader
		
				BufferedReader br=new BufferedReader(new FileReader(file));
				
				String line;
				
				while((line=br.readLine())!=null)
				{
					System.out.println(line);
				}
		   br.close();
		
		
		//deleting a file
		
//		if(file.delete()) 
//		{
//			System.out.println("File Deleted Scucessfully");
//			
//		}
//		else
//		{
//			System.out.println("File does not exist or is already deleted");
//		}
		
		
		
		
		
		
		}

}
