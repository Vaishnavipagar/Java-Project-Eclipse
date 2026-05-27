package com.basicJdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Mainrest {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Restaurant r1 = new Restaurant(1,"The spice hub","Mumbai","Panner Tikka",4.5);
		Restaurant r2 = new Restaurant(2,"Grape Ambassy","Nashik","Misal",5.0);
		Restaurant r3 = new Restaurant(3,"Panchayat","College Road Nashik","ColdCoffee",4.3);
		Restaurant r4 = new Restaurant(4,"MohanThali","Nashik","Aamras",5.5);
		Restaurant r5 = new Restaurant(5,"Irani Cafe","Pune","Veg Sandwich",4.5);
		Restaurant r6 = new Restaurant(6,"Mirch Masala","Pune","Kaju Curry",4.5);
		Restaurant r7 = new Restaurant(7,"Taj Hotel","Mumbai","Chai",2.5);
		Restaurant r8 = new Restaurant(8,"Royal Tadka","Mumbai","Dal Tadka",4.0);
		Restaurant r9 = new Restaurant(9,"Sweet Craving","Mumbai","Gulab Jamun",4.4);
		Restaurant r10 = new Restaurant(10,"Aai","Pune","Aaloo Paratha",4.5);
		
		 String url="jdbc:mysql://127.0.0.1:3306/RestaurantDB";
	  	  String uname="root";
	  	  String pass="root@123";
		
	  	 Class.forName("com.mysql.cj.jdbc.Driver");
		  Connection con=DriverManager.getConnection(url,uname,pass);
	      
		  
//		  PreparedStatement pstmt=
//				  con.prepareStatement("insert into Restaurant values(?,?,?,?,?)");
//        pstmt.setInt(1 ,r1.getId());
//        pstmt.setString(2,r1.getName());
//        pstmt.setString(3,r1.getAddress());
//        pstmt.setString(4,r1.getBestfood());
//        pstmt.setDouble(5,r1.getRating());
//         int a1=pstmt.executeUpdate();
////        
//		  
//		  
//		  pstmt.setInt(1 ,r2.getId());
//		  pstmt.setString(2,r2.getName());
//		  pstmt.setString(3,r2.getAddress());
//		  pstmt.setString(4,r2.getBestfood());
//		  pstmt.setDouble(5,r2.getRating());
//		  int a2=pstmt.executeUpdate();
////		  
////		  
//		  pstmt.setInt(1 ,r3.getId());
//		  pstmt.setString(2,r3.getName());
//		  pstmt.setString(3,r3.getAddress());
//		  pstmt.setString(4,r3.getBestfood());
//		  pstmt.setDouble(5,r3.getRating());
//		  int a3=pstmt.executeUpdate();
////		  
////		  
//		  pstmt.setInt(1 ,r4.getId());
//		  pstmt.setString(2,r4.getName());
//		  pstmt.setString(3,r4.getAddress());
//		  pstmt.setString(4,r4.getBestfood());
//		  pstmt.setDouble(5,r4.getRating());
//		  int a4=pstmt.executeUpdate();
////		  
//		  pstmt.setInt(1 ,r5.getId());
//		  pstmt.setString(2,r5.getName());
//		  pstmt.setString(3,r5.getAddress());
//		  pstmt.setString(4,r5.getBestfood());
//		  pstmt.setDouble(5,r5.getRating());
//		  int a5=pstmt.executeUpdate();
////		  
//		  pstmt.setInt(1 ,r6.getId());
//		  pstmt.setString(2,r6.getName());
//		  pstmt.setString(3,r6.getAddress());
//		  pstmt.setString(4,r6.getBestfood());
//		  pstmt.setDouble(5,r6.getRating());
//		  int a6=pstmt.executeUpdate();
////		  
//		  pstmt.setInt(1 ,r7.getId());
//		  pstmt.setString(2,r7.getName());
//		  pstmt.setString(3,r7.getAddress());
//		  pstmt.setString(4,r7.getBestfood());
//		  pstmt.setDouble(5,r7.getRating());
//		  int a7=pstmt.executeUpdate();
//		  
//		   pstmt.setInt(1 ,r8.getId());
//		  pstmt.setString(2,r8.getName());
//		  pstmt.setString(3,r8.getAddress());
//		  pstmt.setString(4,r8.getBestfood());
//		  pstmt.setDouble(5,r8.getRating());
//		  int a8=pstmt.executeUpdate();
//	  
//		  pstmt.setInt(1 ,r9.getId());
//		  pstmt.setString(2,r9.getName());
//		  pstmt.setString(3,r9.getAddress());
//		  pstmt.setString(4,r9.getBestfood());
//		  pstmt.setDouble(5,r9.getRating());
//		  int a9=pstmt.executeUpdate();
//		  
//		  pstmt.setInt(1 ,r10.getId());
//		  pstmt.setString(2,r10.getName());
//		  pstmt.setString(3,r10.getAddress());
//		  pstmt.setString(4,r10.getBestfood());
//		  pstmt.setDouble(5,r10.getRating());
//		  int a10=pstmt.executeUpdate();
//		  
//		  System.out.println((a1+a2+a3+a4+a5+a6+a7+a8+a9+a10)+"record insert");
	  
		  
//          PreparedStatement pstmt = con.prepareStatement(
//				    "UPDATE Restaurant SET name=?, address=?, bestfood=?, rating=? WHERE id=?"
//				);
//
//				pstmt.setString(1, "Misal");
//				pstmt.setString(2, "Nashik peru chi vadi");
//				pstmt.setString(3, "Misal pav");
//				pstmt.setDouble(4, 4.3);
//				pstmt.setInt(5, 10);
//                int updated = pstmt.executeUpdate();
//				System.out.println(updated + " record updated");
				
//				pstmt.setString(1, "Panchayat Cafe");
//				pstmt.setString(2, "College Road Nashik");
//				pstmt.setString(3, "Cold Coffee Premium");
//				pstmt.setDouble(4, 4.7);
//				pstmt.setInt(5, 3); 
//				int r12=pstmt.executeUpdate();
//				System.out.println( r12+ " record updated");
//
//          PreparedStatement pstmt = con.prepareStatement(
//        	        "DELETE FROM Restaurant WHERE id=?"
//        	);
//
//          pstmt.setInt(1, 3);
//          System.out.println(pstmt.executeUpdate() + " record deleted");
		
		 
//          pstmt.setInt(1, 7);
//          System.out.println(pstmt.executeUpdate() + " record deleted");
		  
		  PreparedStatement pstmt =
			        con.prepareStatement("SELECT * FROM Restaurant");

			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {
			    System.out.println("ID: " + rs.getInt("id"));
			    System.out.println("Name: " + rs.getString("name"));
			    System.out.println("Address: " + rs.getString("address"));
			    System.out.println("Best Food: " + rs.getString("bestfood"));
			    System.out.println("Rating: " + rs.getDouble("rating"));
			    System.out.println("-----------------------------------");
			}
 pstmt.close();
        con.close();
	}
        
		  
}
