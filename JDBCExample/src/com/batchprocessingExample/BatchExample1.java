package com.batchprocessingExample;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class BatchExample1 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		 String url="jdbc:mysql://127.0.0.1:3306/bank_batchprocess";
	  	  String uname="root";
	  	  String pass="root@123";
	  	  
	  	 Class.forName("com.mysql.cj.jdbc.Driver");
	  	  Connection con=DriverManager.getConnection(url,uname,pass);
	  	  con.setAutoCommit(false);
	  	  Statement stmt=con.createStatement();
	  	  try {
	
	  	  
	  	  stmt.addBatch("insert into bank_info values(1,'HDFC','karvenagar','HDFC0001115')");
	  	  stmt.addBatch(" insert into bank_info values(2,'SBI','FC Road','SBIN0040959')");
	  	  stmt.addBatch("insert into bank_info values(3,'Bank of maharashtra','JM Road','MAHB0000003')");
	  	  
	  	  int result[]=stmt.executeBatch();
	  	  System.out.println(result.length + "records inserted!");
	  	  con.commit();
	  	  }
	  	  catch(Exception e) {
	  		  e.printStackTrace();
	  	  }
	  	  finally {
	  		  stmt.close();
	  		  con.close();
	  	  }
	  	  
	}

}
