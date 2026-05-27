package com.companyinfo.config;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@Configuration
@ComponentScan(basePackages="com.companyinfo")
public class AppConfig {
	
	@Bean
	public DataSource dataSource()
	{
		DriverManagerDataSource ds=new DriverManagerDataSource();
		ds.setDriverClassName("com.mysql.cj.jdbc.Driver");
		ds.setUrl("jdbc:mysql://127.0.0.1:3306/company");
		ds.setUsername("root");
		ds.setPassword("root@123");
		
		return ds;
		}
	
	@Bean
	public JdbcTemplate jdbctemplate(DataSource datasource)
	{
		return new JdbcTemplate(datasource);
	}

}
