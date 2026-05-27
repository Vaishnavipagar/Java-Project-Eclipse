package com.transactionmangage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class moviemain {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		Movie m1=new Movie(1,"Leo","Lokesh Kanagaraj","Vijay",8.5);
		Movie m2=new Movie(2,"KGF","Parshanth Neel","Yash",8.3);
		Movie m3=new Movie(3,"Jawan","Atlee ","Shah Rukh Khan",7.9);
		Movie m4=new Movie(4,"RRR","S.S.Rajamouli","Vijay",8.0);
		Movie m5=new Movie(5,"Pushapa","Sukumar","Allu Arjun",8.1);
		Movie m6=new Movie(6,"Pathaan","Siddharth Anand","Shah Khan",7.5);
		Movie m7=new Movie(7,"Dangal","Nitesh Tiwari","AAmir Khan",7.9);
		Movie m8=new Movie(8,"Vikram","Lokesh kanagara","Kamal Haasan",8.4);
		Movie m9=new Movie(9,"Gadar2","Anil Sharma","Sunny Deol",6.5);
		Movie m10=new Movie(10,"3 Idiots","Rajkumar Hirani","Aamir Khan",7.4);
		
		
	      String url="jdbc:mysql://127.0.0.1:3306/moviedb";
	  	  String uname="root";
	  	  String pass="root@123";
	  	  
	   	 Class.forName("com.mysql.cj.jdbc.Driver");
	     Connection con=DriverManager.getConnection(url,uname,pass);
	     
	     try {
           con.setAutoCommit(false);
//           PreparedStatement pstmt=
//			  con.prepareStatement("insert into movie_info values(?,?,?,?,?)");
//           
//           pstmt.setInt(1 ,m1.getId());
//         pstmt.setString(2,m1.getName());
//         pstmt.setString(3,m1.getDirector());
//         pstmt.setString(4,m1.getLeadroll());
//         pstmt.setDouble(5,m1.getRating());
//          int a1=pstmt.executeUpdate();
//		  
// 		  pstmt.setInt(1 ,m2.getId());
// 		  pstmt.setString(2,m2.getName());
// 		  pstmt.setString(3,m2.getDirector());
// 		  pstmt.setString(4,m2.getLeadroll());
// 		  pstmt.setDouble(5,m2.getRating());
// 		   int a2=pstmt.executeUpdate();
// 		   
// 		  pstmt.setInt(1 ,m3.getId());
// 		  pstmt.setString(2,m3.getName());
// 		  pstmt.setString(3,m3.getDirector());
// 		  pstmt.setString(4,m3.getLeadroll());
// 		  pstmt.setDouble(5,m3.getRating());
// 		  int a3=pstmt.executeUpdate();
// 		  
// 		  pstmt.setInt(1 ,m4.getId());
// 		  pstmt.setString(2,m4.getName());
// 		  pstmt.setString(3,m4.getDirector());
// 		  pstmt.setString(4,m4.getLeadroll());
// 		  pstmt.setDouble(5,m4.getRating());
// 		  int a4=pstmt.executeUpdate();
// 		  
// 		  pstmt.setInt(1 ,m5.getId());
// 		  pstmt.setString(2,m5.getName());
// 		  pstmt.setString(3,m5.getDirector());
// 		  pstmt.setString(4,m5.getLeadroll());
// 		  pstmt.setDouble(5,m5.getRating());
// 		  int a5=pstmt.executeUpdate();
//		  
// 		  pstmt.setInt(1 ,m6.getId());
// 		  pstmt.setString(2,m6.getName());
// 		  pstmt.setString(3,m6.getDirector());
// 		  pstmt.setString(4,m6.getLeadroll());
// 		  pstmt.setDouble(5,m6.getRating());
// 		  int a6=pstmt.executeUpdate();
//		  
// 		  pstmt.setInt(1 ,m7.getId());
// 		  pstmt.setString(2,m7.getName());
// 		  pstmt.setString(3,m7.getDirector());
// 		  pstmt.setString(4,m7.getLeadroll());
// 		  pstmt.setDouble(5,m7.getRating());
// 		  int a7=pstmt.executeUpdate();
// 		  
// 		   pstmt.setInt(1 ,m8.getId());
// 		  pstmt.setString(2,m8.getName());
// 		  pstmt.setString(3,m8.getDirector());
// 		  pstmt.setString(4,m8.getLeadroll());
// 		  pstmt.setDouble(5,m8.getRating());
// 		  int a8=pstmt.executeUpdate();
//	  
// 		  pstmt.setInt(1 ,m9.getId());
// 		  pstmt.setString(2,m9.getName());
// 		  pstmt.setString(3,m9.getDirector());
// 		  pstmt.setString(4,m9.getLeadroll());
// 		  pstmt.setDouble(5,m9.getRating());
// 		  int a9=pstmt.executeUpdate();
// 		  
// 		  pstmt.setInt(1 ,m10.getId());
// 		  pstmt.setString(2,m10.getName());
// 		  pstmt.setString(3,m10.getDirector());
// 		  pstmt.setString(4,m10.getLeadroll());
// 		  pstmt.setDouble(5,m10.getRating());
// 		  int a10=pstmt.executeUpdate();
// 		   
// 		   
// 		  System.out.println((a1+a2+a3+a4+a5+a6+a7+a8+a9+a10)+"record insert");
//           PreparedStatement pstmt =
//             con.prepareStatement("UPDATE movie_info SET name=?, director=?, leadroll=?, rating=? WHERE id=?");
//           pstmt.setString(1, m3.getName());
//           pstmt.setString(2, m3.getDirector());
//           pstmt.setString(3, m3.getLeadroll());
//           pstmt.setDouble(4, m3.getRating());
//           pstmt.setInt(5, m3.getId());
//           
//           int updated = pstmt.executeUpdate();
           
//           
//           PreparedStatement pstmt =
//          con.prepareStatement("DELETE FROM movie_info WHERE id=?");
//           pstmt.setInt(1, 5);
//           int deleted = pstmt.executeUpdate();
//           
//           con.commit();
//           System.out.println(deleted +"record successfully");
           
           PreparedStatement pstmt =
        		    con.prepareStatement("SELECT * FROM movie_info");

        		ResultSet rs = pstmt.executeQuery();

        		while (rs.next()) {
        		    int id = rs.getInt(1);
        		    String name = rs.getString(2);
        		    String director = rs.getString(3);
        		    String leadrole = rs.getString(4);
        		    double rating = rs.getDouble(5);

        		    System.out.println(id + " | " + name + " | " + director + " | " + leadrole + " | " + rating);
        		}
        		con.commit();
		pstmt.close();
	     }
	     catch (Exception e) {
	    	  
	    	    e.printStackTrace();
	    	    con.rollback();
             System.out.println("Transaction failed! Rolled back.");
	    	}
	     finally {
	    	 con.close();
	     }
	}
}
	 	  
	     
	
	 		
	 		
	 	
	
	 		 
	 		 
	     
