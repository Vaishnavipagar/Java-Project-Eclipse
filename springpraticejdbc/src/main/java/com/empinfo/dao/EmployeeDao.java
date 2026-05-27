package com.empinfo.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class EmployeeDao {
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	 public void insertEmployee(String firstName, String lastName,
             String department, int salary) 
	{
		String sql="insert into Employee_records(first_name,last_name,department,salary) values(?,?,?,?)";
		
		jdbcTemplate.update(sql, firstName, lastName, department, salary);
		
		System.out.println("Record Inserted!");
	}
	
	

}