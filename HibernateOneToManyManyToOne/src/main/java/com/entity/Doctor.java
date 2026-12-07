package com.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "doctor_data")
@Data
public class Doctor {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	private Long doctorId;

	@Column(name = "doctor_name", length = 30)
	private String doctorName;

	@Column(name = "specialization", length = 30)
	private String specialization;

	@Column(name = "salary", length = 8)
	private Double salary;

	@JoinColumn(name = "dept_id")
	@ManyToOne
	private Department department;

}
