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
@Table(name="emp_data")
public class Employee {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	private Long id;
	@Column(length = 20)
	private String name;
	@Column(length = 20)
	private String address;
	@Column(length = 20)
	private String job;
	private Double salary;
	private Integer experience;
	
	public Employee(String name, String address, String job, Double salary, Integer experience) {
		
		this.name = name;
		this.address = address;
		this.job = job;
		this.salary = salary;
		this.experience = experience;
	}

	public Employee() {
		
	}
	
	
}
