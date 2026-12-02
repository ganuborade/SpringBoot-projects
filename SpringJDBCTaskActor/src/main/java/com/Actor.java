package com;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Actor {

	private int actorId;
	private String actorName;
	private String emailId;
	private double salary;
	private String movie;
	
	public Actor() {
		
	}
	
	
}
