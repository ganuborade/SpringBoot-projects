package com.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "space_mission_data")
public class SpaceMission {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	private long missionId;

	private String missionName;

	private String agencyName;

	private String destination;

	private double budget;

	private int launchYear;

	private String missionStatus;

	public SpaceMission(String missionName, String agencyName, String destination, double budget, int launchYear,
			String missionStatus) {

		this.missionName = missionName;
		this.agencyName = agencyName;
		this.destination = destination;
		this.budget = budget;
		this.launchYear = launchYear;
		this.missionStatus = missionStatus;
	}

	public SpaceMission() {
		
	}

}
