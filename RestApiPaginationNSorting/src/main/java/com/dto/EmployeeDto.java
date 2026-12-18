package com.dto;

import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Component
@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDto {

	private String employeeName;
	private String department;
	private double salary;
	private String email;

	public EmployeeDto(String department, double salary, String email) {

		this.department = department;
		this.salary = salary;
		this.email = email;
	}

	public EmployeeDto(double salary, String email) {

		this.salary = salary;
		this.email = email;
	}

	public EmployeeDto(double salary) {

		this.salary = salary;
	}

	public EmployeeDto(String department) {
		
		this.department = department;
	}

	public EmployeeDto(String department, String email) {
		
		this.department = department;
		this.email = email;
	}

}
