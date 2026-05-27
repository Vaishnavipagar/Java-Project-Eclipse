package com.transactionmangage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Songs {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		  String url="jdbc:mysql://127.0.0.1:3306/songsdata";
	  	  String uname="root";
	  	  String pass="root@123";
	  	  
	   	 Class.forName("com.mysql.cj.jdbc.Driver");
	     Connection con=DriverManager.getConnection(url,uname,pass);
	 	
	 	 try {
	 		 con.setAutoCommit(false);
	 		 
	 		 Statement stmt=con.createStatement();
	 	 
	 	 int r1=
	 	 stmt.executeUpdate("insert into song_info values(101,'Mere Naseeb me','Lata Mangeshkar','Naseeb')");
	 	 
	 	 int r2=
	    stmt.executeUpdate("insert into song_info values(202,'Raata Lambiyan','Jubin Nautiyal','Shershah')");
	 	 
	 	 int r3=
	 	stmt.executeUpdate("insert into song_info values(303,'Apna Bana Le','Arijit Singh','Bidiya')");
	 	 
	 	 int r4=
	   stmt.executeUpdate("insert into song_info values(404,'Pehla Nasha','Udit Narayan','Jo Jeeta Vhi sikhander')");
	 	  
	 	 con.commit();
	 	 
	 	 
	 	 System.out.println((r1+r2+r3+r4)+"Records inserted!");
	 	 stmt.close();
	}
	 	 catch(Exception exp) {
	 		 exp.printStackTrace();
	 		 con.rollback();
	 		 System.out.println("Rolling back the transaction");
	 		 
	 	 }
	 	 	finally {
	 	 		con.close();
	 	 	}
	 		 
	 	
	 		  
	  	  
	  	  
	}

}
