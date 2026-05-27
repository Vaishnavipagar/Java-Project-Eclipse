package com.serialExample;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class TestDeserial {

	public static void main(String[] args) throws IOException,ClassNotFoundException {
		FileInputStream fis=
				new FileInputStream("C:\\Users\\vaish\\OneDrive\\Desktop\\CCSP11\\vaishnavi.txt");
       
		ObjectInputStream obj=new ObjectInputStream(fis);
		
		Employee emp=(Employee)obj.readObject();
		emp.display();
		
		obj.close();
		
		
		
	}

}
