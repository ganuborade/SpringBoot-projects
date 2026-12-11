package com.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="student_data")
@Data
public class StudentData {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="s_id")
	private long id;
	
	@Column(name="s_name",length = 25)
	private String name;
	
	@Column(name="email",length = 25)
	private String email;
	
	@Column(name="course",length = 25)
	private String course;
}
