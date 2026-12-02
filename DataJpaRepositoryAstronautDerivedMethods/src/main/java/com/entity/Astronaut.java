package com.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="astronaut_data")
@Data
public class Astronaut {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	private long astronautid;
	private String astronautName;
	private int age;
	private String nationality;
	private String spaceAgency;
	private int experienceYears;
	private int missionCount;
	private boolean currentlyActive;
	

	public Astronaut() {
		
	}
	
	public Astronaut(String astronautName, int age, String nationality, String spaceAgency, int experienceYears,
			int missionCount) {
		
		this.astronautName = astronautName;
		this.age = age;
		this.nationality = nationality;
		this.spaceAgency = spaceAgency;
		this.experienceYears = experienceYears;
		this.missionCount = missionCount;
	
	}


	
	
}
