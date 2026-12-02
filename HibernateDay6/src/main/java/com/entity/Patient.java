package com.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.Data;

@Entity
@Table(name="patient_data")
@Data
public class Patient {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	@Column(name = "patient_id")
	private int patientId;
	
	@Column(name = "patient_name")
	private String fullName;
	
	@Transient
	private long phone;
	
	@Transient
	private String email;
	
	@Embedded
	private Address address;

}
