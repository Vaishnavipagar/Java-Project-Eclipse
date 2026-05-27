package com.basicJdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class flight {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
	  String url="jdbc:mysql://127.0.0.1:3306/flight";
	  String uname="root";
	  String pass="root@123";
	  
	  Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection(url,uname,pass);
      Statement stmt=con.createStatement();
      
//      int r1 = stmt.executeUpdate("INSERT INTO flight_record(name, travel_from, arrival_to) VALUES ('Air India', 'Pune', 'Ranchi')");
//      int r2 = stmt.executeUpdate("INSERT INTO flight_record(name, travel_from, arrival_to) VALUES ('IndiGo', 'Mumbai', 'Tamil Nadu')");
//      int r3 = stmt.executeUpdate("INSERT INTO flight_record(name, travel_from, arrival_to) VALUES ('Star Air', 'Delhi', 'Punjab')");
//      int r4 = stmt.executeUpdate("INSERT INTO flight_record(name, travel_from, arrival_to) VALUES ('SpiceJet', 'Chennai', 'America')");
//      int r5 = stmt.executeUpdate("INSERT INTO flight_record(name, travel_from, arrival_to) VALUES ('Alliance Air', 'Singapore', 'Japan')");
//      System.out.println((r1 + r2 + r3 + r4 + r5) + " record inserted successfully!");

//      int u1 = stmt.executeUpdate("UPDATE flight_record SET arrival_to = 'Goa' WHERE id = 3");
//      System.out.println(u1 + " record updated!");
      
//      int d1 = stmt.executeUpdate("DELETE FROM flight_record WHERE id = 5");
//      System.out.println(d1 + " record deleted!");
      
      
      System.out.println("Flight Records:");
      ResultSet rs = stmt.executeQuery("SELECT * FROM flight_record");
      while (rs.next()) {
          System.out.println(rs.getInt(1));
          System.out.println(rs.getString(2));
            System.out.println(rs.getString(3));
                System.out.println(rs.getString(4));
                
                System.out.println("-----------------------------");
      }
      
      
      stmt.close();
      con.close();
	}

}
