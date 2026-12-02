package com.configration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

import com.model.Employee;
import com.service.EmployeeService;

@Configuration
//@ComponentScan(basePackages = {"com.model", "com.service"})
//@ComponentScan(basePackages = {"com.model"})
@PropertySource(value = { "classpath:resources/employee.properties" })
public class EmployeeConfigration {

	
	@Bean
	public Employee employee()
	{
		return new Employee();
	}
	@Bean
	public EmployeeService employeeService()
	{
		return new EmployeeService();
	}
	
}
