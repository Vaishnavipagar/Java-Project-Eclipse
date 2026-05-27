package com.companyinfo.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class CompanyDao {
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	public void insertCompany(String name,String ceo,String headquarter)
	{
		String sql="insert into company_records(name,ceo,headquarter) values(?,?,?)";
		
		jdbcTemplate.update(sql, name,ceo,headquarter);
		
		System.out.println("Record Inserted!");
	}
	
	

}
