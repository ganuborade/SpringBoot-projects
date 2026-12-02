package com.SpringJdbcTask3;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;


@Configuration
@PropertySource("classpath:com/SpringJdbcTask3/application.properties")
@ComponentScan(basePackages = "com.SpringJdbcTask3")
public class OperationConfig {

	@Autowired
	Environment environment;
	
	@Bean
	public DataSource dataSource() {
		
	DriverManagerDataSource source=new DriverManagerDataSource();
	
	source.setDriverClassName(environment.getProperty("db.driverName"));
	source.setUrl(environment.getProperty("db.url"));
	source.setUsername(environment.getProperty("db.username"));
	source.setPassword(environment.getProperty("db.password"));
	
	return source;
	}
	
	@Bean
	public JdbcTemplate jdbcTemplate()
	{
		JdbcTemplate jdbcTemplate=new JdbcTemplate(dataSource());
		
		return jdbcTemplate;
	}
	
}
