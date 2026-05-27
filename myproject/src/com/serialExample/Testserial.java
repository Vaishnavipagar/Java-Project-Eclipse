package com.serialExample;


import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class Testserial {

	public static void main(String[] args) throws IOException {
		Employee emp=new Employee(1,"Vaishnavi pagar","Kalwan",1001);
		
		FileOutputStream out=
	    new FileOutputStream("C:\\Users\\vaish\\OneDrive\\Desktop\\CCSP11\\vaishnavi.txt");
		
		ObjectOutputStream obj=new  ObjectOutputStream(out);
		obj.writeObject(emp);
		obj.flush();
		obj.close();
		
		System.out.println("Employee Object Serialized!");
		
		
	}

}
