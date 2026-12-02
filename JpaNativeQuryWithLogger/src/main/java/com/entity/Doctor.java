package com.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "doctor_data")
public class Doctor {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	private long doctorId;

	private String doctorName;

	private String specialization;

	private int experience;

	private double consultationFee;

	private String hospitalName;

	private String city;

	public Doctor(String doctorName, String specialization, int experience, double consultationFee, String hospitalName,
			String city) {

		this.doctorName = doctorName;
		this.specialization = specialization;
		this.experience = experience;
		this.consultationFee = consultationFee;
		this.hospitalName = hospitalName;
		this.city = city;
	}

	public Doctor() {
		
	}

}
