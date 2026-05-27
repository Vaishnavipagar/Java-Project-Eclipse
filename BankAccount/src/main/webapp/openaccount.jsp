<%@ page import="java.sql.*" language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

    <%!
    Connection con;
    PreparedStatement ps;
    
    public void jspInit()
    {
    		try{
    			Class.forName("com.mysql.cj.jdbc.Driver");
    			con = DriverManager.getConnection(
    				    "jdbc:mysql://127.0.0.1:3306/bank_data",
    				    "root",
    				    "root@123"
    				);

    			
    			ps=con.prepareStatement("insert into bank_account values(?,?,?,?)");
    			
    		}
   	 	catch(Exception e){
    		e.printStackTrace();
    		
   	 	}
    	
    }
    
   	 public void destory()
   	 {
  		 try{
   	 	con.close();
		    	ps.close();
		   }
		   catch(Exception e)
		   {
			   e.printStackTrace();
		   }
		    	
	}
    
    
    %>
    
    <% 
    int a_no=Integer.parseInt(request.getParameter("acc_no"));
    String first=request.getParameter("fname");
    String last=request.getParameter("lname");
    int balance=Integer.parseInt(request.getParameter("bal"));

    
    ps.setInt(1,a_no);
    ps.setString(2,first);
    ps.setString(3, last);
    ps.setInt(4,balance);
    
    
    ps.executeUpdate();
   
    
    
    
    
    %>
    
    
    <%= "Recored Inserted" %>
    <%@ include file="addaccount.html" %>