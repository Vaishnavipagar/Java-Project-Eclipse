package com.basicJdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class BookMain {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		  Book b1 = new Book(1, "Java Programming", "James Gosling", 450);
	        Book b2 = new Book(2, "Python Crash Course", "Guido van Rossum", 550);
	        Book b3 = new Book(3, "C++ Basics", "Bjarne Stroustrup", 400);
	        Book b4 = new Book(4, "JavaScript Guide", "Brendan Eich", 300);
	        Book b5 = new Book(5, "Operating Systems", "Galvin", 650);
	        Book b6 = new Book(6, "Database Systems", "Elmasri", 700);
	        Book b7 = new Book(7, "Machine Learning", "Tom Mitchell", 900);
	        Book b8 = new Book(8, "Data Structures", "Weiss", 500);
	        Book b9 = new Book(9, "Networks", "Tanenbaum", 620);
	        Book b10 = new Book(10, "HTML & CSS", "Jon Duckett", 250);
       Book b11=new Book(11,"Wings of fire","abc",200);
	        
	      String url="jdbc:mysql://127.0.0.1:3306/Bookdb";
	  	  String uname="root";
	  	  String pass="root@123";
	  	  
	  	 Class.forName("com.mysql.cj.jdbc.Driver");
		  Connection con=DriverManager.getConnection(url,uname,pass);
	      Statement stmt=con.createStatement();
	      
//	      stmt.executeUpdate("TRUNCATE TABLE book_info");
	      
//	      int  r1=stmt.executeUpdate("insert into book_info values('"+b1.getId()+"','"+b1.getName()+"','"+b1.getAuthor()+"','"+b1.getPrice()+"')");
	    		  
	    		  
	      //prepared statement 
	      
	      
//	      PreparedStatement pstmt=con.prepareStatement("insert into book_info values(?,?,?,?)");
//	      pstmt.setInt(1, 701);
//	      pstmt.setString(2, "One Point Someone");
//	      pstmt.setString(3, "Chetan Bhagat");
//	      pstmt.setInt(4, 199);
//	      int r5=pstmt.executeUpdate();
//      System.out.println(r5+ " record insert ");
//	     
//	      pstmt.setInt(1,b11.getId());
//	      pstmt.setString(2, b11.getName());
//	      pstmt.setString(3,b11.getAuthor());
//	      pstmt.setInt(4,b11.getPrice());
//	      int r6=pstmt.executeUpdate();
//	      System.out.println(r6+ " record insert");
//	      
	      
	    		  //sql injection
//	      stmt.executeUpdate("insert into book_info values ("+b1.getId()+", '"+b1.getName()+"', '"+b1.getAuthor()+"', "+b1.getPrice()+")");
//	      stmt.executeUpdate("insert into book_info values ("+b2.getId()+", '"+b2.getName()+"', '"+b2.getAuthor()+"', "+b2.getPrice()+")");
//	      stmt.executeUpdate("insert into book_info values ("+b3.getId()+", '"+b3.getName()+"', '"+b3.getAuthor()+"', "+b3.getPrice()+")");
//	      stmt.executeUpdate("insert into book_info values ("+b4.getId()+", '"+b4.getName()+"', '"+b4.getAuthor()+"', "+b4.getPrice()+")");
//	      stmt.executeUpdate("insert into book_info values ("+b5.getId()+", '"+b5.getName()+"', '"+b5.getAuthor()+"', "+b5.getPrice()+")");
//	      stmt.executeUpdate("insert into book_info values ("+b6.getId()+", '"+b6.getName()+"', '"+b6.getAuthor()+"', "+b6.getPrice()+")");
//	      stmt.executeUpdate("insert into book_info values ("+b7.getId()+", '"+b7.getName()+"', '"+b7.getAuthor()+"', "+b7.getPrice()+")");
//	      stmt.executeUpdate("insert into book_info values ("+b8.getId()+", '"+b8.getName()+"', '"+b8.getAuthor()+"', "+b8.getPrice()+")");
//	      stmt.executeUpdate("insert into book_info values ("+b9.getId()+", '"+b9.getName()+"', '"+b9.getAuthor()+"', "+b9.getPrice()+")");
//	      stmt.executeUpdate("insert into book_info values ("+b10.getId()+", '"+b10.getName()+"', '"+b10.getAuthor()+"', "+b10.getPrice()+")");
//
//	      System.out.println("10 Books Inserted Successfully!");
	      
	      
	      
//	      int updated = stmt.executeUpdate("UPDATE book_info SET price = 999 WHERE id = 5");
//	      System.out.println(updated + " record updated!");
//
//
//	      int d1 = stmt.executeUpdate("DELETE FROM book_info WHERE id = 10");
//	        System.out.println(d1 + " record deleted!");
//	        
//	      System.out.println("Book Records:");
//
//	      ResultSet rs = stmt.executeQuery("SELECT * FROM book_info");
//
//	      while (rs.next()) {
//	          System.out.println(rs.getInt(1));        
//	          System.out.println(rs.getString(2));     
//	          System.out.println(rs.getString(3));     
//	          System.out.println(rs.getDouble(4));     
//	          
//	          System.out.println("-----------------------------");
//	      }
	      
	      PreparedStatement pstmt=
	    		  con.prepareStatement("select * from book_info where price>=?");
	      pstmt.setInt(1, 440);
	      
	      ResultSet rs=pstmt.executeQuery();
	      while(rs.next())
	      {
	    	  System.out.println(rs.getInt(1));
	    	  System.out.println(rs.getString(2));
	    	  System.out.println(rs.getString(3));
	    	  System.out.println(rs.getInt(4));
	    	  System.out.println("-------------------------------");
	    	  
	      }
	      pstmt.close();
//	       stmt.close();
	       con.close();
	}


}
