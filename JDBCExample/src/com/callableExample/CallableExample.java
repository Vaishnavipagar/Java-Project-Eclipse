package com.callableExample;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Types;

public class CallableExample {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		String url="jdbc:mysql://127.0.0.1:3306/employee53_54_ccsp";
		String uname="root";
		String pass ="root@123";
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection(url,uname,pass);
		
//		CallableStatement cstmt=con.prepareCall("{call getEmployeeNameById(?,?)}");
//		cstmt.setInt(1, 1);
//		cstmt.registerOutParameter(2,Types.VARCHAR);
//		cstmt.execute();
//		
//		String name=cstmt.getString(2);
//		System.out.println("Good Morning - "+ name);
		
		CallableStatement cstmt = con.prepareCall("{call getEmployeeNameByAddress(?,?)}");
		cstmt.setString(1, "pune");
		cstmt.registerOutParameter(2, Types.VARCHAR);

		cstmt.execute();

		String name = cstmt.getString(2);
		System.out.println("Address - " + name);

	     
		
     cstmt.close();
     con.close();
	}

}
