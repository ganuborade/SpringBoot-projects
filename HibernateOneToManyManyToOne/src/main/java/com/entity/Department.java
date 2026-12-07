package com.entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "dept_data")
@Data
public class Department {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	@Column(name = "dept_id", length = 6)
	private Long deptId;
	
	@Column(name = "dept_name", length = 30)
	private String deptName;
	
	@Column(name = "location", length = 30)
	private String location;
	
	@Column(name = "e_year", length = 4)
	private Integer establiedYear;
	
	@OneToMany(mappedBy = "department")
	private List<Doctor> doctor;

	
}
