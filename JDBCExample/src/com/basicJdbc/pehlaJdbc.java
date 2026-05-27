package com.basicJdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.protocol.Resultset;

public class pehlaJdbc {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		String url="jdbc:mysql://127.0.0.1:3306/university";
		String uname="root";
		String pass ="root@123";
		
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection(url,uname,pass);
        Statement stmt=con.createStatement();
        
//   int result=
//    		  stmt.executeUpdate("insert into uni_info values(101,'NM University','Jalgaon',59)");
//        System.out.println(result+"record inserted!");
  
        
//       int r1=
//    		 stmt.executeUpdate("insert into uni_info values(102,'SPPU','Pune',60)");
//       System.out.println(r1+" Record inserted!");
    		   
//      int r2=
//     stmt.executeUpdate("insert into uni_info values(103,'Sandip University','Nashik',55)");
//        
//       int r3=
//    	stmt.executeUpdate("insert into uni_info values(104,'Mumbai University','Mumbai',45)");
//       System.out.println(r2 + r3 +" inserted record!");
//        
//        int r4=
//        stmt.executeUpdate("insert into uni_info values(105,'IIT Madrasy','Chennai',8)");
//        System.out.println(r4 +"Inserted record!");
        
        
//        int u1=stmt.executeUpdate("update uni_info set ranking=7 where id=103 ");       
//        System.out.println(u1+"updated");
        
//        int u2=stmt.executeUpdate("update uni_info set  address='Kanpur' where id =105");
//        System.out.println(u2);
        
//        int a1=stmt.executeUpdate("delete  from uni_info where id =105");
//        System.out.println(a1);
        
//           System.out.println("University Records are: ");
//           ResultSet rs=stmt.executeQuery("select name,ranking from uni_info");
//           // ResultSet rs=stmt.executeQuery("select * from uni_info");
//           while(rs.next())//loop for rows
//           {
//        	   
//        	   System.out.println(rs.getString(1));
//        	   System.out.println(rs.getInt(2));
        	  
//        	   System.out.println(rs.getInt(1));
//        	   System.out.println(rs.getString(2));
//        	   System.out.println(rs.getString(3));
//        	   System.out.println(rs.getInt(4));
//        	   System.out.println("----------------------");
//        	   
//           }
        //fetch those university names only whose ranking is below 10
        ResultSet ab = stmt.executeQuery("SELECT name FROM uni_info WHERE ranking < 10");

        while (ab.next()) {
            System.out.println(ab.getString("name"));
        	   
           }
           
         stmt.close();
        con.close();
	}

}
