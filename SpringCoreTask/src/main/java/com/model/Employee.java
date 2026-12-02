package com.model;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import lombok.Data;

//@Component("employee")
@Data
public class Employee {

	@Value("${employee.Id}")
	private int employeeId;
	
	@Value("${emplyee.Name}")
	private String emplyeeName;
	
	@Value("${emplyee.department}")
	private String department;
}
