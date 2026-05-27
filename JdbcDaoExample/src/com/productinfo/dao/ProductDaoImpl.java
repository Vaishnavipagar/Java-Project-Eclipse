package com.productinfo.dao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import com.productinfo.model.product;
public class ProductDaoImpl  implements ProductDao{
	
	private static String driver_name="com.mysql.cj.jdbc.Driver";
	private static String url="jdbc:mysql://127.0.0.1:3306/product";
	private static String username="root";
	private static String password="root@123";
	
	
	private static Connection getConnection() throws SQLException, ClassNotFoundException {
		Class.forName(driver_name);
		return (Connection) DriverManager.getConnection(url,username,password);
	}
	
	public void addProduct(product product) {
		try {
			Connection con=getConnection();
			con.setAutoCommit(false);
			PreparedStatement pstmt=con.prepareStatement("insert into product_details values(?,?,?,?)");
			 pstmt.setInt(1, product.getId());
			pstmt.setString(2,product.getName());
			pstmt.setString(3, product.getTagline());
			pstmt.setInt(4,product.getPrice());
			
			int r=pstmt.executeUpdate();
			con.commit();
			System.out.println(r+"record insert");
			pstmt.close();
			con.close();
		} 
	
		catch (ClassNotFoundException | SQLException e) {
		
			e.printStackTrace();
		}
	}
	public void updateProduct(product product) {
	    try {
	        Connection con = getConnection();
	        PreparedStatement pstmt = con.prepareStatement(
	            "UPDATE product_details SET name=?, tagline=?, price=? WHERE id=?"
	        );

	        pstmt.setString(1, product.getName());
	        pstmt.setString(2, product.getTagline());
	        pstmt.setInt(3, product.getPrice());
	        pstmt.setInt(4, product.getId());

	        int r = pstmt.executeUpdate();
	        System.out.println(r + " record updated");

	        pstmt.close();
	        con.close();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

}
