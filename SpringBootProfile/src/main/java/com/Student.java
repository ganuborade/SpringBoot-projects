package com;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;

@Component
@Data
@AllArgsConstructor
@ConfigurationProperties(prefix = "student")
public class Student {

	private int id;
	private String name;
	private String branch;
	private boolean admission;
	private List<String> subjects;
	private List<Double> marks;

	@Autowired
	private Univercity univercity;

	public Student() {
	}

	public String calculateGrade() {
		if (!this.admission) {
			return "Student has not taken admission.";
		}

		if (marks == null || marks.isEmpty()) {
			return "Fail: No marks available.";
		}

		
		double totalMarks = 0;
		for (double mark : marks) {
			totalMarks += mark;
		}

		
		if (totalMarks <= 200) {
			return "Fail: Total marks (" + totalMarks + ") must be greater than 200.";
		}

		
		double average = totalMarks / marks.size();

		if (average > 90 && average <= 100) {
			return "Grade A (Total: " + totalMarks + ", Avg: " + average + ")";
		} else if (average > 70 && average <= 90) {
			return "Grade B (Total: " + totalMarks + ", Avg: " + average + ")";
		} else {
			return "Grade C (Total: " + totalMarks + ", Avg: " + average + ")";
		}
	}

}
