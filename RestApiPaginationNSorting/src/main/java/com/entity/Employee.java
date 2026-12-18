package com.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name="emp_info")
public class Employee {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	@Column(name="emp_id",length = 4)
	private int employeeId;
	@Column(name="emp_name",length = 20)
	private String employeeName;
	@Column(name="emp_dept",length = 20)
	private String department;
	@Column(name="salary",length = 8)
	private double salary;
	@Column(name="email",length = 20)
	private String email;
	
}
