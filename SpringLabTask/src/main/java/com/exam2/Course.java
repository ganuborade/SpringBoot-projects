package com.exam2;

import java.util.Set;

import lombok.AllArgsConstructor;
import lombok.Data;
@Data
@AllArgsConstructor
public class Course {

	private int courseId;
	private String courseName,trainerName;
	private Set<String> topics;
	
}
